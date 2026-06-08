package com.tejgroups.SudhirClasses.StaffModule;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.ViewGroup;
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

import com.tejgroups.SudhirClasses.StaffModule.pojo.config_staff_timetable;
import com.tejgroups.SudhirClasses.R;

public class StaffTimetable extends AppCompatActivity {
    String i,year;
    String f_date,t_date,teacher,class1,board,medium,sub,mon,tues,wed,thur,fri,sat,sun,monout,tuesout,wedout,thurout,friout,satout,sunout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_timetable);
        getSupportActionBar().setTitle("   Timetable");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        SharedPreferences pref2 = getSharedPreferences("testapp", MODE_PRIVATE);
        year = pref2.getString("year_id", null);

        Intent intent=getIntent();
        i=intent.getStringExtra("NO");

        addHeaders();
        isNetOn();
        getData();
    }

    public void addHeaders()
    {
        TableLayout t1=(TableLayout)findViewById(R.id.table);
        TableRow tr=new TableRow(this);
        tr.setLayoutParams(getLayoutParams());

        tr.addView(getTextView(0,"From Date", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"To Date", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Board", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Medium", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Class", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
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

        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_staff_timetable.DATA_URL_TIMETABLE+"staff_id="+i+"&&year_id="+year;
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

        try
        {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_staff_timetable.JSON_ARRAY_TESTMARKS);
            TableLayout t1=(TableLayout)findViewById(R.id.table);
            for(int i=0;i<result.length();i++){

                JSONObject collegeData = result.getJSONObject(i);
                f_date = collegeData.getString(config_staff_timetable.KEY_FROM_DATE);
                t_date = collegeData.getString(config_staff_timetable.KEY_TO_DATE);
                board=collegeData.getString(config_staff_timetable.KEY_BOARD);
                medium=collegeData.getString(config_staff_timetable.KEY_MEDIUM);
                class1 = collegeData.getString(config_staff_timetable.KEY_CLASS);
                sub = collegeData.getString(config_staff_timetable.KEY_SUBJECT);
                mon = collegeData.getString(config_staff_timetable.KEY_MONDAY);
                tues = collegeData.getString(config_staff_timetable.KEY_TUESDAY);
                wed = collegeData.getString(config_staff_timetable.KEY_WEDN);
                thur = collegeData.getString(config_staff_timetable.KEY_THUR);
                fri = collegeData.getString(config_staff_timetable.KEY_FRI);
                sat = collegeData.getString(config_staff_timetable.KEY_SAT);
                sun = collegeData.getString(config_staff_timetable.KEY_SUN);
                monout = collegeData.getString(config_staff_timetable.KEY_MONTimeout);
                tuesout = collegeData.getString(config_staff_timetable.KEY_TUESTimeout);
                wedout = collegeData.getString(config_staff_timetable.KEY_WEDTimeout);
                thurout = collegeData.getString(config_staff_timetable.KEY_THURTimeout);
                friout = collegeData.getString(config_staff_timetable.KEY_FRITimeout);
                satout = collegeData.getString(config_staff_timetable.KEY_SATTimeout);
                sunout = collegeData.getString(config_staff_timetable.KEY_SUNTimeout);

                TableRow tr=new TableRow(this);
                tr.setLayoutParams(getLayoutParams());
                tr.addView(getTextView(i+1,f_date, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),t_date, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),board, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),medium, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),class1, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),sub, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),mon + " TO "+ monout , Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),tues+ " TO "+ tuesout, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),wed+ " TO "+ wedout, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),thur+ " TO "+ thurout, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),fri+ " TO "+ friout, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),sat+ " TO "+ satout, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),sun+ " TO "+ sunout, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));

                t1.addView(tr,getTblLayoutParams());
            }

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
