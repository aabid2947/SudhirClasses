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
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import com.tejgroups.SudhirClasses.Adapters.TestMark;
import com.tejgroups.SudhirClasses.DatabaseHelper;
import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.Name;
import com.tejgroups.SudhirClasses.Pojo.Config_TestMark;
import com.tejgroups.SudhirClasses.R;

public class TestMarks extends AppCompatActivity {

    RecyclerView.Adapter adapter;
    RecyclerView listView;
    List<GetDataAdapter> GetDataAdapter1;
    RecyclerView.LayoutManager recyclerViewlayoutManager;
    String subject_student,number1_date,number2_totalMarks,number3_GainedMarks,number5,chapter,subject,chapter_no,chapter_description;
    String i;
    TextView totaltest,count;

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
        setContentView(R.layout.activity_test_marks);
        totaltest=findViewById(R.id.total_test);
        count=findViewById(R.id.count);
        getSupportActionBar().setTitle("  Test Marks");
        listView=(RecyclerView) findViewById(R.id.grid_view);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        db = new DatabaseHelper(this);
        names = new ArrayList<>();

      //  isNetOn();// checking if internet is on or off

        Intent intent=getIntent();
        i=intent.getStringExtra("NO");

        GetDataAdapter1=new ArrayList<>();
        listView.setHasFixedSize(true);
        recyclerViewlayoutManager = new LinearLayoutManager(this);
        listView.setLayoutManager(recyclerViewlayoutManager);

        ConnectivityManager cm = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {
            getData();
        }else {
            loadNames();
        }

        //registering the broadcast receiver to update sync status
        registerReceiver(broadcastReceiver, new IntentFilter(DATA_SAVED_BROADCAST));
       // getData();
    }

    private void loadNames() {
        names.clear();
        Cursor cursor = db.getTestMarks();

        if (cursor.moveToFirst()) {

            do {
                Name name = new Name(
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TESTMARK1)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TESTMARK2)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TESTMARK3)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TESTMARK4)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TESTMARK5)),
                        cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_STATUS)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TESTMARK6))
                );
                names.add(name);
            } while (cursor.moveToNext());
        }

        adapter = new TestMark(names,TestMarks.this);
        listView.setAdapter(adapter);

        //nameAdapter = new NameAdapter(this, R.layout.names, names);
        //listViewNames.setAdapter(nameAdapter);
    }

    private void saveTestMarksToLocalStorage(String subject_student,String number1_date,String number2_totalMarks,String number3_GainedMarks,String number5, int status, String chapter) {
        db.addTestmarks(subject_student,number1_date,number2_totalMarks,number3_GainedMarks,number5,status,chapter);
        Name n = new Name(subject_student,number1_date,number2_totalMarks,number3_GainedMarks,number5, status, chapter);
        names.add(n);
        //refreshList();
    }

    private boolean isNetOn() {
        ConnectivityManager c =
                (ConnectivityManager)getSystemService(getBaseContext().CONNECTIVITY_SERVICE);

        // Check for network connections
        if (c.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTED ||
                c.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTING ||
                c.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTING ||
                c.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTED) {
            return true;

        } else if (
                c.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.DISCONNECTED ||
                        c.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.DISCONNECTED) {
            Toast.makeText(getApplicationContext(), " Sorry! You are not Connect with Internet", Toast.LENGTH_LONG).show();
            return false;
        }
        return false;
    }

    private void getData() {
        if (i.equals(""))// if activity does not get id
        {
            Toast.makeText(getApplicationContext(), "Please enter an id", Toast.LENGTH_LONG).show();
            return;
        }
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = Config_TestMark.DATA_URL_TESTMARKS+i;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //  loading.dismiss();
                showJSON(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //      Toast.makeText(Subject.this,error.getMessage().toString(), Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON(String response) {
        db.DeleteTestmarks();
        int cnt=0;
        try {
                JSONObject jsonObject = new JSONObject(response);
                JSONArray result = jsonObject.getJSONArray(Config_TestMark.JSON_ARRAY_TESTMARKS);
                cnt = result.length();
                for (int i = 0; i < result.length(); i++) {

                    JSONObject collegeData = result.getJSONObject(i);
                    subject_student = collegeData.getString(Config_TestMark.KEY_STAMT_TESTMARKS);
                    number1_date = collegeData.getString(Config_TestMark.KEY_STAMT1_TESTMARKS);
                    number2_totalMarks = collegeData.getString(Config_TestMark.KEY_STAMT3_TESTMARKS);
                    number3_GainedMarks = collegeData.getString(Config_TestMark.KEY_STAMT4_TESTMARKS);
                    number5 = collegeData.getString(Config_TestMark.KEY_STAMT5_TESTMARKS);
                    chapter = collegeData.getString("chapter_number");
                    saveTestMarksToLocalStorage(subject_student, number1_date,number2_totalMarks,number3_GainedMarks,number5,NAME_SYNCED_WITH_SERVER,chapter);
                }
                loadNames();

        } catch (JSONException e) {
            e.printStackTrace();
        }
        count.setText(String.valueOf(cnt));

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

}
