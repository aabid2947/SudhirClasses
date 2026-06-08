package com.tejgroups.SudhirClasses.Views;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.tejgroups.SudhirClasses.Adapters.NotificationListAdapter;
import com.tejgroups.SudhirClasses.Pojo.NotificationItem;
import com.tejgroups.SudhirClasses.PushNotification.SharedPrefManager;
import com.tejgroups.SudhirClasses.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class NotificationListActivity extends AppCompatActivity {

    public static final String EXTRA_INQUIRY_ID = "inquiry_id";
    public static final String EXTRA_HIGHLIGHT_BROADCAST_ID = "highlight_broadcast_id";

    private static final String TAG = "NotificationList";
    private static final String BASE_URL =
            "https://sudhirclasses.tejitsolutions.com/webservices/getNotifications.php";

    private RecyclerView recycler;
    private ProgressBar progress;
    private TextView empty;
    private SwipeRefreshLayout swipe;
    private NotificationListAdapter adapter;
    private final List<NotificationItem> items = new ArrayList<>();
    private String inquiryId;
    private String highlightBroadcastId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification_list);

        Toolbar toolbar = findViewById(R.id.notification_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Notifications");
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { finish(); }
        });

        recycler = findViewById(R.id.notification_recycler);
        progress = findViewById(R.id.notification_progress);
        empty = findViewById(R.id.notification_empty);
        swipe = findViewById(R.id.notification_swipe);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NotificationListAdapter(this, items);
        recycler.setAdapter(adapter);

        inquiryId = getIntent().getStringExtra(EXTRA_INQUIRY_ID);
        if (TextUtils.isEmpty(inquiryId)) {
            inquiryId = SharedPrefManager.getInstance(this).getInquiryId();
        }

        highlightBroadcastId = getIntent().getStringExtra(EXTRA_HIGHLIGHT_BROADCAST_ID);
        if (!TextUtils.isEmpty(highlightBroadcastId)) {
            adapter.setHighlightId(highlightBroadcastId);
        }

        swipe.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override public void onRefresh() { fetchNotifications(); }
        });

        if (TextUtils.isEmpty(inquiryId)) {
            Toast.makeText(this, "Please log in to view notifications", Toast.LENGTH_LONG).show();
            showEmpty("Not logged in");
            return;
        }

        fetchNotifications();
    }

    private void fetchNotifications() {
        final String url = Uri.parse(BASE_URL)
                .buildUpon()
                .appendQueryParameter("inquiry_id", inquiryId)
                .build()
                .toString();

        Log.d(TAG, "GET " + url);

        if (!swipe.isRefreshing()) {
            progress.setVisibility(View.VISIBLE);
        }
        empty.setVisibility(View.GONE);

        StringRequest req = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        progress.setVisibility(View.GONE);
                        swipe.setRefreshing(false);
                        handleResponse(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        progress.setVisibility(View.GONE);
                        swipe.setRefreshing(false);
                        Log.w(TAG, "Fetch failed: " + (error == null ? "null" : error.toString()));
                        if (items.isEmpty()) {
                            showEmpty("Couldn't load notifications");
                        } else {
                            Toast.makeText(NotificationListActivity.this,
                                    "Couldn't refresh", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        queue.add(req);
    }

    private void handleResponse(String response) {
        try {
            JSONObject root = new JSONObject(response);
            JSONArray arr = root.optJSONArray("notifications");
            items.clear();
            if (arr != null) {
                for (int i = 0; i < arr.length(); i++) {
                    items.add(NotificationItem.fromJson(arr.getJSONObject(i)));
                }
            }
            adapter.notifyDataSetChanged();
            if (items.isEmpty()) {
                showEmpty("No notifications yet");
            } else {
                empty.setVisibility(View.GONE);
                scrollToHighlight();
            }
        } catch (Exception e) {
            Log.w(TAG, "Parse failed", e);
            showEmpty("Could not parse notifications");
        }
    }

    private void showEmpty(String msg) {
        empty.setText(msg);
        empty.setVisibility(View.VISIBLE);
    }

    private void scrollToHighlight() {
        if (TextUtils.isEmpty(highlightBroadcastId)) return;
        for (int i = 0; i < items.size(); i++) {
            if (highlightBroadcastId.equals(items.get(i).id)) {
                final int target = i;
                recycler.post(new Runnable() {
                    @Override public void run() { recycler.smoothScrollToPosition(target); }
                });
                break;
            }
        }
    }
}
