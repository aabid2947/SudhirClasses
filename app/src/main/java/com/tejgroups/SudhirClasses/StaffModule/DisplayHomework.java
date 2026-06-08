package com.tejgroups.SudhirClasses.StaffModule;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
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
import com.tejgroups.SudhirClasses.Adapters.Staff_homework;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_show_homework;
import com.tejgroups.SudhirClasses.model_qPaper;

public class DisplayHomework extends AppCompatActivity {
    private static String value_userid;
    static  ProgressBar progressBar;
    ArrayList<HashMap<String, String>> agreement_List;
    public String a1;
    public static final int DIALOG_DOWNLOAD_PROGRESS = 0;
    String p_name,agree_no,agree_date,agree_file;
   static List<model_qPaper> GetDataAdapter1;
   static RecyclerView recyclerView;
    RecyclerView.LayoutManager recyclerViewlayoutManager;
  static   RecyclerView.Adapter recyclerViewadapter;
    HomeworkAdapter agreeAdapter;
    String u_id;
   static String id,name,desc;
    int user_id;
    static String i,year;
    Button new_homework;
    static  Context context, context1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_homework);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("   Homework");
        agreement_List = new ArrayList<HashMap<String, String>>();

        GetDataAdapter1=new ArrayList<>();

        context = getApplicationContext();
        context1 = DisplayHomework.this;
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

        new_homework = (Button)findViewById(R.id.new_homework);

//        recyclerView.setAdapter(agreeAdapter);

//       recyclerView.addItemDecoration(new DividerItemDecoration(this, LinearLayoutManager.VERTICAL));
        isNetOn();

        new_homework.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(getApplicationContext(), AddNewHomework.class);
                intent1.putExtra("NO",i);
                startActivity(intent1);
            }
        });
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
    public static void getDrawingData() {

        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_show_homework.DATA_URL_HOMEWORK+"staff_id="+i+"&&year_id="+year;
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

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }
    private static void showJSON(String response) {

        try {

            JSONObject jsonObj = new JSONObject(response);
            JSONArray result = jsonObj.getJSONArray(config_show_homework.JSON_ARRAY_TESTMARKS);
            for(int i=0;i<result.length();i++){

                model_qPaper GetDataAdapter2 = new model_qPaper();

                JSONObject collegeData = result.getJSONObject(i);
                id = collegeData.getString(config_show_homework.KEY_FILE);
                name=collegeData.getString(config_show_homework.KEY_SUBJECT);
                desc=collegeData.getString(config_show_homework.KEY_DESC);
                String paper_id=collegeData.getString(config_show_homework.KEY_PaperId);

                GetDataAdapter2.setName(name);
                GetDataAdapter2.setId(id);
                GetDataAdapter2.setDesc(desc);
                GetDataAdapter2.setPaper_id(paper_id);
                GetDataAdapter1.add(GetDataAdapter2);
            }

            recyclerViewadapter = new Staff_homework(GetDataAdapter1,context);

            recyclerView.setAdapter(recyclerViewadapter);

            recyclerView.scrollToPosition(GetDataAdapter1.size() - 1);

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
