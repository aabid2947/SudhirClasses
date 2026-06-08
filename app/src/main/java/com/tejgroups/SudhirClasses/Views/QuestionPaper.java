package com.tejgroups.SudhirClasses.Views;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.MenuItem;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.tejgroups.SudhirClasses.Adapters.QPaperAdapter;
import com.tejgroups.SudhirClasses.DatabaseHelper;
import com.tejgroups.SudhirClasses.Name;
import com.tejgroups.SudhirClasses.Pojo.ConfigQPaper;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.model_qPaper;

public class QuestionPaper extends AppCompatActivity {
    private static String value_userid;
    Context context;
    ProgressBar progressBar;
    ArrayList<HashMap<String, String>> agreement_List;
    public String a1;
    public static final int DIALOG_DOWNLOAD_PROGRESS = 0;
    String p_name,agree_no,agree_date,agree_file;
    List<model_qPaper> GetDataAdapter1;
    RecyclerView recyclerView;
    RecyclerView.LayoutManager recyclerViewlayoutManager;
    RecyclerView.Adapter recyclerViewadapter;
    QPaperAdapter agreeAdapter;
    String u_id;
    String id,name;
    int user_id;
    String i;

    private DatabaseHelper db;

    //View objects

    private ListView listViewNames;

    //List to store all the names
    private List<Name> names;

    //1 means data is synced and 0 means data is not synced
    public static final int NAME_SYNCED_WITH_SERVER = 1;
    public static final int NAME_NOT_SYNCED_WITH_SERVER = 0;

    //a broadcast to know weather the data is synced or not
    public static final String DATA_SAVED_BROADCAST = "net.simplifiedcoding.datasaved";

    //Broadcast receiver to know the sync status
    private BroadcastReceiver broadcastReceiver;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question_paper);
        getSupportActionBar().setTitle("Question Papers");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        context=getApplicationContext();

        agreement_List = new ArrayList<HashMap<String, String>>();

        db = new DatabaseHelper(this);
        names = new ArrayList<>();

        GetDataAdapter1=new ArrayList<>();

        recyclerView=(RecyclerView)findViewById(R.id.q_paper);
        recyclerView.setHasFixedSize(true);

        recyclerViewlayoutManager = new LinearLayoutManager(this);

        recyclerView.setLayoutManager(recyclerViewlayoutManager);
        Intent intent=getIntent();
        i=intent.getStringExtra("NO");

        ConnectivityManager cm = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {
            getDrawingData();
        }else {
            loadNames();
        }

        broadcastReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {

            }
        };

        //registering the broadcast receiver to update sync status
        registerReceiver(broadcastReceiver, new IntentFilter(DATA_SAVED_BROADCAST));

    }

    private void loadNames() {
        names.clear();
        Cursor cursor = db.getQuesPaper();
        if (cursor.moveToFirst()) {
            do {
                Name name = new Name(
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_QUES_PAPER1)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_QUES_PAPER2)),
                        cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_STATUS))
                );
                names.add(name);
            } while (cursor.moveToNext());
        }

        recyclerViewadapter = new QPaperAdapter(names, QuestionPaper.this);

        recyclerView.setAdapter(recyclerViewadapter);

        recyclerView.scrollToPosition(GetDataAdapter1.size() - 1);

        recyclerViewadapter.notifyDataSetChanged();

    }

    private void saveNameToLocalStorage(String name,String file, int status) {
        db.addQuesPaper(name,file, status);
        Name n = new Name(name, file,status);
        names.add(n);
        //refreshList();
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case android.R.id.home:
                onBackPressed();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    private boolean isNetOn() {
        // get Connectivity Manager object to check connection
        ConnectivityManager connec =
                (ConnectivityManager) getSystemService(getBaseContext().CONNECTIVITY_SERVICE);

        // Check for network connections
        if (connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTED ||
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTED) {
                getDrawingData();
            return true;

        } else if (
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.DISCONNECTED ||
                        connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.DISCONNECTED) {

            Toast.makeText(this, " Sorry! You are not Connected with Internet", Toast.LENGTH_LONG).show();

            return false;
        }
        return false;
    }

    private void getDrawingData() {

        String url = ConfigQPaper.DATA_URL_QUESTION_PAPER+i;
        Log.e("data_urllllll123",url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //      loading.dismiss();
                showJSON(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                    }
                });

        com.android.volley.RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON(String response) {
        db.DeleteQuesPaper();
        try {

            JSONObject jsonObj = new JSONObject(response);
            JSONArray result = jsonObj.getJSONArray(ConfigQPaper.JSON_ARRAY_RESULT_QPAPER);
            for(int i=0;i<result.length();i++){

                model_qPaper GetDataAdapter2 = new model_qPaper();

                JSONObject collegeData = result.getJSONObject(i);
                id = collegeData.getString(ConfigQPaper.KEY_ID);
                name=collegeData.getString(ConfigQPaper.KEY_QPAPER_NAME);

                /*GetDataAdapter2.setName(name);
                GetDataAdapter2.setId(id);

                GetDataAdapter1.add(GetDataAdapter2);*/

                saveNameToLocalStorage(name,id, NAME_SYNCED_WITH_SERVER);
            }
            loadNames();
          //  progressBar.setVisibility(View.GONE);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


}


