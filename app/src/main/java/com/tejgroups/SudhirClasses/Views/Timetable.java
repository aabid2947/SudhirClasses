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
import com.tejgroups.SudhirClasses.Pojo.Config_timetable;
import com.tejgroups.SudhirClasses.R;

public class Timetable extends AppCompatActivity {
    String i;
    String f_date,t_date,teacher,sub,mon,tues,wed,thur,fri,sat,sun;
    private DatabaseHelper db;
    private ListView listViewNames;
    private List<Name> names;
    public static final int NAME_SYNCED_WITH_SERVER = 1;
    public static final int NAME_NOT_SYNCED_WITH_SERVER = 0;
    public static final String DATA_SAVED_BROADCAST = "net.simplifiedcoding.datasaved";
    private BroadcastReceiver broadcastReceiver;
    TableLayout t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timetable);
        getSupportActionBar().setTitle("   Timetable");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);
        db = new DatabaseHelper(this);

        t1=(TableLayout)findViewById(R.id.table);

        Intent intent=getIntent();
        i=intent.getStringExtra("NO");

        addHeaders();
       // isNetOn();
       // getData();

        ConnectivityManager cm = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {
            getData();
        }else {
            loadNames();
        }

        registerReceiver(broadcastReceiver, new IntentFilter(DATA_SAVED_BROADCAST));
    }

    private void loadNames() {
        Cursor cursor = db.getTimetable();
        if (cursor.moveToFirst()) {
            do {

                TableRow tr=new TableRow(this);
                tr.setLayoutParams(getLayoutParams());
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE1)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE2)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE3)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE4)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE5)) , Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE6)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE7)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE8)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE9)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE10)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIMETABLE11)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));

                t1.addView(tr,getTblLayoutParams());

            } while (cursor.moveToNext());
        }
    }
    private void saveNameToLocalStorage(String f_date, String t_date, String teacher,String sub,String mon,String tues,String wed,String thur,String fri,String sat,String sun ,int status) {
        db.addTimetable(f_date,t_date,teacher,sub,mon,tues,wed,thur,fri,sat,sun, status);
        //refreshList();
    }

    public void addHeaders()
    {
        TableLayout t1=(TableLayout)findViewById(R.id.table);
        TableRow tr=new TableRow(this);
        tr.setLayoutParams(getLayoutParams());
        tr.addView(getTextView(0,"From Date", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"To Date", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Teacher", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Subject", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Monday", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Tuesday", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Wednesday", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Thursday", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Friday", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Saturday", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Sunday", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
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

        String url = Config_timetable.DATA_URL_TIMETABLE+i;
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
        db.DeleteTimetable();
        try
        {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config_timetable.JSON_ARRAY_TESTMARKS);
            TableLayout t1=(TableLayout)findViewById(R.id.table);
            for(int i=0;i<result.length();i++){

                JSONObject collegeData = result.getJSONObject(i);
                f_date = collegeData.getString(Config_timetable.KEY_FROM_DATE);
                t_date = collegeData.getString(Config_timetable.KEY_TO_DATE);
                teacher = collegeData.getString(Config_timetable.KEY_TEACHER);
                sub = collegeData.getString(Config_timetable.KEY_SUBJECT);
                mon = collegeData.getString(Config_timetable.KEY_MONDAY);
                tues = collegeData.getString(Config_timetable.KEY_TUESDAY);
                wed = collegeData.getString(Config_timetable.KEY_WEDN);
                thur = collegeData.getString(Config_timetable.KEY_THUR);
                fri = collegeData.getString(Config_timetable.KEY_FRI);
                sat = collegeData.getString(Config_timetable.KEY_SAT);
                sun = collegeData.getString(Config_timetable.KEY_SUN);

                saveNameToLocalStorage(f_date,t_date,teacher,sub,mon,tues,wed,thur,fri,sat,sun, NAME_SYNCED_WITH_SERVER);

            }

            loadNames();
        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }
    }

}
