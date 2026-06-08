package com.tejgroups.SudhirClasses.StaffModule;

import android.content.Intent;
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
import android.widget.Button;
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

import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_subjects;

public class StaffSubjects extends AppCompatActivity {
    String i;
    String no,sub_name,date,max_marks,cut_off,ch_no,ch_desc,board,class1,medium;
    Button new_test;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_subjects);
        getSupportActionBar().setTitle("   Subjects");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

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

        tr.addView(getTextView(0,"Board", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Medium", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Class", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));
        tr.addView(getTextView(0,"Subject", Color.WHITE, Typeface.BOLD,Color.parseColor("#002080")));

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

        String url = config_subjects.URL_STUD+"load_condition=load_staff_subjects&&staff_id="+i;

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
            JSONArray result = jsonObject.getJSONArray(config_subjects.JSON_ARRAY_STUD);
            TableLayout t1=(TableLayout)findViewById(R.id.table);
            for(int i=0;i<result.length();i++){

                JSONObject collegeData = result.getJSONObject(i);
                sub_name = collegeData.getString(config_subjects.KEY_SUBJECT);
                board = collegeData.getString(config_subjects.KEY_BOARD);
                class1 = collegeData.getString(config_subjects.KEY_CLASS);
                medium = collegeData.getString(config_subjects.KEY_MEDIUM);

                TableRow tr=new TableRow(this);
                tr.setLayoutParams(getLayoutParams());
                tr.addView(getTextView(i+result.length(),board, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),medium, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),class1, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));
                tr.addView(getTextView(i+result.length(),sub_name, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.light_blue)));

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
