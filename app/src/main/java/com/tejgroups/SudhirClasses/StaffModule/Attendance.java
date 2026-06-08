package com.tejgroups.SudhirClasses.StaffModule;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.tejgroups.SudhirClasses.R;

public class Attendance extends AppCompatActivity {
    SwipeRefreshLayout swipeRefreshLayout;
    WebView mwebView;
    String i;
    ProgressBar progressBar;
    private int progressStatus=0;
    private Handler handler =new Handler();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);
        getSupportActionBar().setTitle("   Attendance");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        isNetOn();

        mwebView = (WebView)findViewById(R.id.webView12);
        swipeRefreshLayout = (SwipeRefreshLayout) findViewById(R.id.swipe);
        // progressBar=(ProgressBar)findViewById(R.id.progress_bar);
        progressStatus=0;
        //  progressBar.setVisibility(View.VISIBLE);

        swipeRefreshLayout.setRefreshing(true);
        new Thread(new Runnable() {
            @Override
            public void run() {

                while (progressStatus < 100) {
                    progressStatus += 1;

                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            swipeRefreshLayout.setRefreshing(false);

                        }
                    }, 5000);

                }
            }
        }).start();

        Intent intent=getIntent();
        i=intent.getStringExtra("NO");

        String url_newLead = "https://sudhirclasses.tejitsolutions.com/webservices-staff/Calendar/index.php?inquiry_id="+i ;
        WebSettings webSettings = mwebView.getSettings();// getting all settings to webview
        webSettings.setJavaScriptEnabled(true);// Enable Javascript
        mwebView.getSettings().setLoadWithOverviewMode(true);//loads the webview completely zoomed out
        mwebView.getSettings().setUseWideViewPort(true);//makes the webview have a normal viewreport(like desktop browser)
        mwebView.setWebViewClient(new WebViewClient());// forces the webview to load on an activity and not on browser
        mwebView.loadUrl(url_newLead);//loads the url
        //progressBar.setVisibility(View.INVISIBLE);
        swipeRefreshLayout.setOnRefreshListener(//setting swipe refresh to webview
                new SwipeRefreshLayout.OnRefreshListener() {
                    @Override
                    public void onRefresh() {
                        if (!isNetOn()) {
                            Toast.makeText(getApplicationContext(), " Sorry! You are not Connect with Internet", Toast.LENGTH_LONG).show();
                        } else {
                            mwebView.reload(); // reloading webview
                            swipeRefreshLayout.setColorSchemeResources(R.color.bg_screen1, R.color.bg_screen2, R.color.bg_screen3, R.color.bg_screen4);//setting colors to loading circle of swipe refresh
                            Handler h = new Handler();
                            h.postDelayed(new Runnable() {
                                @Override
                                public void run() {
                                    swipeRefreshLayout.setRefreshing(false);

                                }
                            }, 3500);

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
