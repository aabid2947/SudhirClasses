package com.tejgroups.SudhirClasses;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ListView;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.tejgroups.SudhirClasses.StaffModule.pojo.config_board;

public class About_us extends AppCompatActivity {
    String id;
    ListView list;
    String listItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);
        getSupportActionBar().setTitle(" About Us");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        getData();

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

        String url = config_board.URL_BOARD+"load_condition=load_about_file";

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
            JSONArray result = jsonObject.getJSONArray(config_board.JSON_ARRAY_BOARD);
            for(int i=0;i<result.length();i++){

                JSONObject collegeData = result.getJSONObject(i);
                listItem = collegeData.getString(config_board.KEY_ABOUT_US);//getting fees paid date

                WebView webView_qpaper_onclick = new WebView(About_us.this);
                webView_qpaper_onclick.getSettings().setJavaScriptEnabled(true);// enable webservice
                webView_qpaper_onclick.setWebViewClient(new WebViewClient());// forcing webview to load on an activity
                String url = "https://docs.google.com/viewerng/viewer?url=https://sudhirclasses.tejitsolutions.com/uploads/about/" + listItem;
                webView_qpaper_onclick.loadUrl(url);
                setContentView(webView_qpaper_onclick);
            }

        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }
    }

}
