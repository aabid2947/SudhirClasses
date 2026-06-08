package com.tejgroups.SudhirClasses.StaffModule;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.tejgroups.SudhirClasses.Adapters.HomeworkAdapter;
import com.tejgroups.SudhirClasses.Adapters.HomeworkRemarkAdapter;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_students;
import com.tejgroups.SudhirClasses.model_qPaper;

public class StudentHomeworkRemark extends AppCompatActivity {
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
    HomeworkAdapter agreeAdapter;
    String u_id;
    String id,name,desc;
    int user_id;
    String i,year;
    Button new_homework;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_homework_remark);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("   Homework Remark");
        agreement_List = new ArrayList<HashMap<String, String>>();

        GetDataAdapter1=new ArrayList<>();

        //  agreeAdapter=new HomeworkAdapter(GetDataAdapter1,getApplicationContext());

        recyclerView=(RecyclerView)findViewById(R.id.q_paper);
        recyclerView.setHasFixedSize(true);

        recyclerViewlayoutManager = new LinearLayoutManager(getApplicationContext());

        recyclerView.setLayoutManager(recyclerViewlayoutManager);
        Intent intent=getIntent();
        i=intent.getStringExtra("NO");

        SharedPreferences pref2 = getSharedPreferences("testapp", MODE_PRIVATE);
        a1 = pref2.getString("year_id", null);
        year = a1;
        isNetOn();

    }
    private boolean isNetOn() {
        // get Connectivity Manager object to check connection
        ConnectivityManager connec =
                (ConnectivityManager)getSystemService(CONNECTIVITY_SERVICE);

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

            Toast.makeText(getApplicationContext(), " Sorry! You are not Connected with Internet", Toast.LENGTH_LONG).show();

            return false;
        }
        return false;
    }
    private void getDrawingData() {

        String url = config_students.URL_STUD+"load_condition=homework_student_list&&educational_year="+year+"&&PaperId="+i;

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

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }
    private void showJSON(String response) {

        try {

            JSONObject jsonObj = new JSONObject(response);
            JSONArray result = jsonObj.getJSONArray(config_students.JSON_ARRAY_STUD);
            for(int i=0;i<result.length();i++){

                model_qPaper GetDataAdapter2 = new model_qPaper();

                JSONObject collegeData = result.getJSONObject(i);
                String subject_student = collegeData.getString(config_students.KEY_INQ_ID);
                String number1_date = collegeData.getString(config_students.KEY_ROLLNO);
                String number2_totalMarks = collegeData.getString(config_students.KEY_NAME);

                GetDataAdapter2.setId(subject_student);
                GetDataAdapter2.setRollNo(number1_date);
                GetDataAdapter2.setName(number2_totalMarks);
                GetDataAdapter1.add(GetDataAdapter2);
            }

            recyclerViewadapter = new HomeworkRemarkAdapter(GetDataAdapter1, getApplicationContext(), i);

            recyclerView.setAdapter(recyclerViewadapter);

            //  recyclerView.scrollToPosition(GetDataAdapter1.size() - 1);

            recyclerViewadapter.notifyDataSetChanged();

            progressBar.setVisibility(View.GONE);

        } catch (Exception e) {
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
