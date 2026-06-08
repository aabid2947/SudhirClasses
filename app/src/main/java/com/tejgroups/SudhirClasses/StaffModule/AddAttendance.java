package com.tejgroups.SudhirClasses.StaffModule;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.os.AsyncTask;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.tejgroups.SudhirClasses.Adapters.AddAttendanceAdapter;
import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_students;
import com.tejgroups.SudhirClasses.R;

public class AddAttendance extends AppCompatActivity {

    RecyclerView.Adapter adapter;
    RecyclerView listView;
    List<GetDataAdapter> GetDataAdapter1;
    RecyclerView.LayoutManager recyclerViewlayoutManager;
    String subject_student,number1_date,number2_totalMarks,number3_GainedMarks,number5,chapter_no,chapter_description;
    String i,batch_id,subject_id;
    ArrayList<String> list=new ArrayList<String>();
    TextView total;
    Button submit;
    AddAttendanceAdapter addAttendanceAdapter;
    String formatedDate;
    String time;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_attendance);
        getSupportActionBar().setTitle("  Add Attendance");
        listView=(RecyclerView) findViewById(R.id.stud_list);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        addAttendanceAdapter=new AddAttendanceAdapter(GetDataAdapter1,this);

        isNetOn();// checking if internet is on or off

        total=(TextView)findViewById(R.id.total_stud);
        submit=(Button) findViewById(R.id.btn_submit);

        Intent intent=getIntent();
        batch_id=intent.getStringExtra("batch_id");
        subject_id=intent.getStringExtra("subject_id");
        i=intent.getStringExtra("NO");

        GetDataAdapter1=new ArrayList<>();
        listView.setHasFixedSize(true);
        recyclerViewlayoutManager = new LinearLayoutManager(this);
        listView.setLayoutManager(recyclerViewlayoutManager);

        Date c= Calendar.getInstance().getTime();
        SimpleDateFormat df=new SimpleDateFormat("yyyy-MM-dd");
        formatedDate=df.format(c);


        Calendar calendar=Calendar.getInstance();
        SimpleDateFormat dateFormat=new SimpleDateFormat("HH:mm:ss");
        time=dateFormat.format(calendar.getTime());

        getData();

      /*  list.add("Priya Sathe");
        list.add("Demo Demo");

        adapter = new AddAttendanceAdapter(list,AddAttendance.this);
        listView.setAdapter(adapter);*/

      submit.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
           //  list = addAttendanceAdapter.getAttendanceList();

              list = AddAttendanceAdapter.getAttendanceList();
              int i=0;
              while (i!=list.size()){
                  insertAttendance(list.get(i));
                  i++;
              }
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
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_students.URL_STUD+"load_condition=load_student_list&&batch_id="+batch_id+"&&subject_id="+subject_id+"&&staff_id="+i;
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

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_students.JSON_ARRAY_STUD);

            int t=result.length();
            total.setText("Total Students : "+t);

            for (int i = 0; i < result.length(); i++) {
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                subject_student = collegeData.getString(config_students.KEY_INQ_ID);
                number1_date = collegeData.getString(config_students.KEY_ROLLNO);
                number2_totalMarks = collegeData.getString(config_students.KEY_NAME);

                GetDataAdapter2.setInq_id(subject_student);
                GetDataAdapter2.setRollno(number1_date);
                GetDataAdapter2.setName(number2_totalMarks);
                GetDataAdapter1.add(GetDataAdapter2);
            }

            adapter = new AddAttendanceAdapter(GetDataAdapter1,AddAttendance.this);
            listView.setAdapter(adapter);

            if (GetDataAdapter1.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Students is not available", Toast.LENGTH_SHORT).show();
            }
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


    private void insertAttendance(final String inq_id) {

        class SendPostReqAsyncTask extends AsyncTask<String, Void, String> {
            @Override
            protected String doInBackground(String... params) {

                InputStream is = null;
                String result = null;

                List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();

                nameValuePairs.add(new BasicNameValuePair("inquiry_id", inq_id));
                nameValuePairs.add(new BasicNameValuePair("date", formatedDate));
                nameValuePairs.add(new BasicNameValuePair("time", time));
                try {
                    HttpClient httpClient = new DefaultHttpClient();

                    HttpPost httpPost = new HttpPost("https://sudhirclasses.tejitsolutions.com/webservices-staff/Add-Attendance.php");

                    httpPost.setEntity(new UrlEncodedFormEntity(nameValuePairs));

                    HttpResponse httpResponse = httpClient.execute(httpPost);

                    HttpEntity httpEntity = httpResponse.getEntity();
                    //   recyclerViewadapter.notifyDataSetChanged();


                    is = httpEntity.getContent();


                    BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"), 8);
                    StringBuilder sb = new StringBuilder();

                    String line = null;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line + "\n");
                    }
                    result = sb.toString();
                } catch (ClientProtocolException e) {
                    e.printStackTrace();
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return result;
            }

            @Override
            protected void onPostExecute(String result) {

                super.onPostExecute(result);
                String resp=result.trim();

                Toast.makeText(getApplicationContext(),resp,Toast.LENGTH_LONG).show();

            }
        }

        SendPostReqAsyncTask sendPostReqAsyncTask = new SendPostReqAsyncTask();

        sendPostReqAsyncTask.execute(inq_id);
    }


}
