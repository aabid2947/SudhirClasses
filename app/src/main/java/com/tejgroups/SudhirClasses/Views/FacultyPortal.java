package com.tejgroups.SudhirClasses.Views;

import android.net.ConnectivityManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.MenuItem;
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

import com.tejgroups.SudhirClasses.Adapters.facultyPortalAdapter;
import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.Pojo.config_faculty;
import com.tejgroups.SudhirClasses.R;

public class FacultyPortal extends AppCompatActivity {

    RecyclerView.Adapter adapter;
    RecyclerView listView;
    List<GetDataAdapter> GetDataAdapter1;
    RecyclerView.LayoutManager recyclerViewlayoutManager;
    String s_id,s_image,s_fname,s_desg;
    String i;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faculty_portal);
        getSupportActionBar().setTitle("  Faculty Portal");
        listView=(RecyclerView) findViewById(R.id.grid_view);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        isNetOn();// checking if internet is on or off

        GetDataAdapter1=new ArrayList<>();
        listView.setHasFixedSize(true);
        recyclerViewlayoutManager = new LinearLayoutManager(this);
        listView.setLayoutManager(recyclerViewlayoutManager);

        getData();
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

        String url = config_faculty.URL_FACULTY;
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
            JSONArray result = jsonObject.getJSONArray(config_faculty.JSON_ARRAY_FACULTY);
            for (int i = 0; i < result.length(); i++) {
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                s_id = collegeData.getString(config_faculty.KEY_ID);
                s_fname = collegeData.getString(config_faculty.KEY_NAME);
                s_desg = collegeData.getString(config_faculty.KEY_DESG);
                s_image=collegeData.getString(config_faculty.KEY_IMAGE);

                GetDataAdapter2.setStaff_id(s_id);
                GetDataAdapter2.setStaff_fname(s_fname);
                GetDataAdapter2.setStaff_desg(s_desg);
                GetDataAdapter2.setStaff_image(s_image);
                GetDataAdapter1.add(GetDataAdapter2);
            }

            adapter = new facultyPortalAdapter(GetDataAdapter1,FacultyPortal.this);
            listView.setAdapter(adapter);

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
