package com.tejgroups.SudhirClasses.Views;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TableLayout;
import android.widget.TableRow;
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

import java.util.List;

import com.tejgroups.SudhirClasses.DatabaseHelper;
import com.tejgroups.SudhirClasses.Name;
import com.tejgroups.SudhirClasses.Pojo.Config_ExamTimetable;
import com.tejgroups.SudhirClasses.R;

public class ExamTimetable extends AppCompatActivity {
    String i;
    String date,subject, max_marks,cut_off;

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
    TableLayout t1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam_timetable);

        getSupportActionBar().setTitle("   Test Schedule");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        db = new DatabaseHelper(this);

        t1=(TableLayout)findViewById(R.id.table);

        Intent intent=getIntent();
        i=intent.getStringExtra("NO");
        addHeaders();
        ConnectivityManager cm = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {
            getData();
        }else {
            loadNames();
        }
      //  addHeaders();
       // isNetOn();
       // getData();
        registerReceiver(broadcastReceiver, new IntentFilter(DATA_SAVED_BROADCAST));
    }

    private void loadNames() {
        Cursor cursor = db.getExamTime();
        if (cursor.moveToFirst()) {
            do {

                TableRow tr=new TableRow(this);
                tr.setLayoutParams(getLayoutParams());
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_EXAM_TEST2)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_red)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_EXAM_TEST1)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_red)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_EXAM_TEST3)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_red)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_EXAM_TEST4)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_red)));

                t1.addView(tr,getTblLayoutParams());

            } while (cursor.moveToNext());
        }
    }
    private void saveNameToLocalStorage(String subject, String date,String max_marks, String cut_off,  int status) {
        db.addExamTime(subject,date,max_marks,cut_off, status);
        //refreshList();
    }

    public void addHeaders()
    {
        TableLayout t1=(TableLayout)findViewById(R.id.table);
        TableRow tr=new TableRow(this);
        tr.setLayoutParams(getLayoutParams());
        tr.addView(getTextView(0,"Date", Color.WHITE, Typeface.BOLD,Color.parseColor("#800000")));
        tr.addView(getTextView(0,"Subject", Color.WHITE, Typeface.BOLD,Color.parseColor("#800000")));
        tr.addView(getTextView(0,"Max Marks", Color.WHITE, Typeface.BOLD,Color.parseColor("#800000")));
        tr.addView(getTextView(0,"Cut Off Marks", Color.WHITE, Typeface.BOLD,Color.parseColor("#800000")));
        t1.addView(tr,getTblLayoutParams());
    }


    private TextView getTextView(int id, String title, int color, int typeface, int bgcolor)
    {
        TextView tv=new TextView(this);
        tv.setId(id);
        tv.setText(title.toUpperCase());
        tv.setTextColor(color);
        tv.setPadding(30,30,30,30);
        tv.setTypeface(Typeface.DEFAULT,typeface);
        tv.setBackgroundColor(bgcolor);
        tv.setLayoutParams(getLayoutParams());
        return tv;
    }

    private TableRow.LayoutParams getLayoutParams()
    {
        TableRow.LayoutParams params=new TableRow.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.setMargins(2,0,0,2);
        return params;
    }

    private TableLayout.LayoutParams getTblLayoutParams()
    {
        return  new TableLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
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


    private void getData() {
        if (i.equals(""))
        {
            Toast.makeText(getApplicationContext(), "Please enter an id", Toast.LENGTH_LONG).show();
            return;
        }
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = Config_ExamTimetable.DATA_URL_TESTMARKS+i;
        Log.e("data",url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //      loading.dismiss();
                // String data=response.substring(3);
                showJSON(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //  Toast.makeText(Fees.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON(String response){
        db.DeleteExamTime();
        try
        {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config_ExamTimetable.JSON_ARRAY_TESTMARKS);
            TableLayout t1=(TableLayout)findViewById(R.id.table);
            for(int i=0;i<result.length();i++){

                JSONObject collegeData = result.getJSONObject(i);
                date = collegeData.getString(Config_ExamTimetable.KEY_TEST_DATE);
                subject = collegeData.getString(Config_ExamTimetable.KEY_SUB_NAME);

                max_marks = collegeData.getString(Config_ExamTimetable.KEY_MAX_MARKS);
                cut_off = collegeData.getString(Config_ExamTimetable.KEY_CUT_OFF);

                saveNameToLocalStorage(subject,date,max_marks,cut_off, NAME_SYNCED_WITH_SERVER);

               /* TableRow tr=new TableRow(this);
                tr.setLayoutParams(getLayoutParams());
                tr.addView(getTextView(i+1,date, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_red)));
                tr.addView(getTextView(i+result.length(),subject, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_red)));
                tr.addView(getTextView(i+result.length(),max_marks, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_red)));
                tr.addView(getTextView(i+result.length(),cut_off, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_red)));

                t1.addView(tr,getTblLayoutParams());*/
            }

            loadNames();
        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }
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

}
