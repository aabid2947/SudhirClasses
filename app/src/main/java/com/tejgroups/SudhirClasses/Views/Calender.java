package com.tejgroups.SudhirClasses.Views;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.os.Build;
import android.support.annotation.RequiresApi;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.GridView;
import android.widget.ImageView;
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

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashSet;

import com.tejgroups.SudhirClasses.Pojo.Config_Attendance;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.mcalendarview.MCalendarView;
import com.tejgroups.SudhirClasses.mcalendarview.MarkStyle;
import com.tejgroups.SudhirClasses.mcalendarview.listeners.OnDateClickListener;
import com.tejgroups.SudhirClasses.mcalendarview.listeners.OnMonthChangeListener;
import com.tejgroups.SudhirClasses.mcalendarview.vo.DateData;

public class Calender extends AppCompatActivity {
    ArrayList<String> date_array=new ArrayList<String>();
    ArrayList<String> status_array=new ArrayList<String>();
    ArrayList<String> dateList;
    String date,status,date2,dd;
    String i;
    GridView listView;
    int y,m,d,y1,m1,m2;
    TextView year1,day,absent,present,c_date;
    MCalendarView calendarView;
    String name,day1;
    ImageView previous,next;
    String[] dates={"0","0","0"};
    String[] dates1={"0","0","0"};
    int cnt_present=0,cnt_absent=0,cnt_present1=0,cnt_absent1=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calender);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("  Attendance");

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        previous=(ImageView)findViewById(R.id.previous);
        next=(ImageView)findViewById(R.id.next);
        c_date=(TextView)findViewById(R.id.date);

        absent=(TextView)findViewById(R.id.absent);
        present=(TextView)findViewById(R.id.present);

        isNetOn();// checking if internet is on or off

        Intent intent=getIntent();
        i=intent.getStringExtra("NO");
        Calendar c=Calendar.getInstance();
        y=c.get(Calendar.YEAR);
        m=c.get(Calendar.MONTH)+1;
        d=c.get(Calendar.DAY_OF_MONTH);
        m2=m;

        c.set(Calendar.MONTH,m-1);
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("MMM");
        simpleDateFormat.setCalendar(c);
        name= simpleDateFormat.format(c.getTime());

        year1=(TextView)findViewById(R.id.year);
        day=(TextView)findViewById(R.id.day);
        year1.setText(name+"-"+y);

        int currentDay=c.get(Calendar.DAY_OF_WEEK);

        String[] days=new String[]{"Sun","Mon","Tue","Wed","Thur","Fri","Sat"};

        day1=days[currentDay-1];

        day.setText(day1);

        c_date.setText(String.valueOf(d));

        calendarView = ((MCalendarView) findViewById(R.id.calendar));

        calendarView.markDate(
                new DateData(y, m, d).setMarkStyle(new MarkStyle(MarkStyle.BACKGROUND, Color.parseColor("#0927ed"))));

        calendarView.setOnMonthChangeListener(new OnMonthChangeListener() {
            @Override
            public void onMonthChange(int year, int month) {

                Calendar c=Calendar.getInstance();
                c.set(Calendar.MONTH,month-1);
                SimpleDateFormat simpleDateFormat=new SimpleDateFormat("MMM");
                simpleDateFormat.setCalendar(c);
                name= simpleDateFormat.format(c.getTime());

                year1.setText(year+"-"+name);
                y1=year;
                m1=month;
                m = m1;
                y = y1;

                if(m1==m2) {
                    Calendar c1 = Calendar.getInstance();
                    d=c1.get(Calendar.DAY_OF_MONTH);
                }
                else {
                    Calendar c1 = Calendar.getInstance();
                    d = c1.getActualMaximum(Calendar.DAY_OF_MONTH);
                }
                getData();
            }
        });

        calendarView.setOnDateClickListener(new OnDateClickListener() {
            @Override
            public void onDateClick(View view, DateData date) {
                date.getMarkStyle();

            }
        });
        getData();


        previous.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.KITKAT)
            @Override
            public void onClick(View v) {
                calendarView.childHasTransientStateChanged(v,true);
            }
        });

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

        String url = Config_Attendance.URL_ATTEN + i;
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
        int j=1;
        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config_Attendance.JSON_ARRAY_ATTENDANCE);
            JSONObject collegeData1 = result.getJSONObject(0);
            date2 = collegeData1.getString(Config_Attendance.KEY_DATE_ATTEN);
            dates1=date2.split("-");

            for (int i = 0; i < result.length(); i++) {

                JSONObject collegeData = result.getJSONObject(i);
                date = collegeData.getString(Config_Attendance.KEY_DATE_ATTEN);
                status = collegeData.getString(Config_Attendance.KEY_STATUS_ATTEN);

                date_array.add(date);


            }

            LinkedHashSet<String> list = new LinkedHashSet<>();

            list.addAll(date_array);
            date_array.clear();
            date_array.addAll(list);


            for (int i=0;i<date_array.size();i++)
            {
                dd=date_array.get(i);

                dates=dd.split("-");



                if(Integer.parseInt(dates[1])==m && Integer.parseInt(dates[0])==y)
                {
                    while(j<d)
                    {
                        if(Integer.parseInt(dates[2])==j)
                        {
                            calendarView.markDate(new DateData(y, m, j).setMarkStyle(new MarkStyle(MarkStyle.BACKGROUND, Color.parseColor("#188946"))));
                            j=Integer.parseInt(dates[2]);
                            j++;
                            cnt_present++;
                            break;

                        }
                        else {
                            calendarView.markDate(new DateData(y,m, j).setMarkStyle(new MarkStyle(MarkStyle.BACKGROUND, Color.parseColor("#b72929"))));
                            j++;
                            cnt_absent++;
                        }
                    }

                }else if(Integer.parseInt(dates[1])==m1 && Integer.parseInt(dates[0])==y1 ) {
                    while(j<31)
                    {
                        if(Integer.parseInt(dates[2])==j)
                        {
                            calendarView.markDate(
                                    new DateData(y1, m1, j).setMarkStyle(new MarkStyle(MarkStyle.BACKGROUND, Color.parseColor("#188946"))));
                            j=Integer.parseInt(dates[2]);
                            j++;
                            cnt_present++;
                            break;

                        }
                        else {
                            calendarView.markDate(
                                    new DateData(y1,m1, j).setMarkStyle(new MarkStyle(MarkStyle.BACKGROUND, Color.parseColor("#b72929"))));

                            j++;
                            cnt_absent++;
                        }
                    }

                }

            }

            if(Integer.parseInt(dates[1])==m && Integer.parseInt(dates[0])==y) {
                if (Integer.parseInt(dates[2]) != d) {
                    int date = Integer.parseInt(dates[2]);
                    for (int i = date; i < d; i++) {
                        calendarView.markDate(
                                new DateData(y, m, i).setMarkStyle(new MarkStyle(MarkStyle.BACKGROUND, Color.parseColor("#b72929"))));
                        // cnt_absent++;

                    }
                }
            }

            if(Integer.parseInt(dates1[1])>m || Integer.parseInt(dates[1])<m)
            {
                absent.setText(" Absent (" + 0 + ")");
                present.setText(" Present (" + 0 + ")");
                cnt_absent = 0;
                cnt_present = 0;
            }
            else {
                if(Integer.parseInt(dates[1])==m && Integer.parseInt(dates[0])==y) {
                    if (Integer.parseInt(dates[2]) != d) {
                        int date = Integer.parseInt(dates[2]);
                        int cnt=d-date;
                        cnt_absent=cnt_absent+(cnt-1);
                        absent.setText(" Absent (" + cnt_absent + ")");
                        present.setText(" Present (" + cnt_present + ")");
                        cnt_absent = 0;
                        cnt_present = 0;
                    }
                }
                else {
                    absent.setText(" Absent (" + cnt_absent + ")");
                    present.setText(" Present (" + cnt_present + ")");
                    cnt_absent = 0;
                    cnt_present = 0;
                }
            }

            // AttendenceAdapter adapter = new AttendenceAdapter(getApplicationContext(),date_array,status_array);
            // listView.setAdapter(adapter);

            // if (adapter.isEmpty()) {
            //     Toast.makeText(getApplicationContext(), "No Attendance details are available", Toast.LENGTH_SHORT).show();
            // }
        } catch (JSONException e) {
            e.printStackTrace();
        }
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
