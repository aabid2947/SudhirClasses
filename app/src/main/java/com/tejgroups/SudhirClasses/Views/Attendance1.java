package com.tejgroups.SudhirClasses.Views;

import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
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

public class Attendance1 extends AppCompatActivity {
    SwipeRefreshLayout swipeRefreshLayout;
    WebView mwebView;
    String i;
    ProgressBar progressBar;
    private int progressStatus=0;
    private Handler handler =new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance1);
        getSupportActionBar().setTitle("   Attendance");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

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

        SharedPreferences pref2 = getApplicationContext().getSharedPreferences("ID", MODE_PRIVATE);
        i = pref2.getString("id", null);
        String attendance_id = pref2.getString("attendance_id", null);
        //   Intent intent=getIntent();
      //  i=intent.getStringExtra("NO");

        String url_newLead = "https://sudhirclasses.tejitsolutions.com/webservices/Calendar/index.php?inquiry_id="+attendance_id ;
        WebSettings webSettings = mwebView.getSettings();// getting all settings to webview
        webSettings.setJavaScriptEnabled(true);// Enable Javascript
        mwebView.getSettings().setLoadWithOverviewMode(true);//loads the webview completely zoomed out
        mwebView.getSettings().setUseWideViewPort(true);//makes the webview have a normal viewreport(like desktop browser)
        mwebView.setWebViewClient(new WebViewClient());// forces the webview to load on an activity and not on browser//loads the url
        //progressBar.setVisibility(View.INVISIBLE);

        mwebView.getSettings().setAppCacheMaxSize( 200 * 1024 * 1024 ); // 5MB
        mwebView.getSettings().setAppCachePath( getApplicationContext().getCacheDir().getAbsolutePath() );
        mwebView.getSettings().setAllowFileAccess( true );
        mwebView.getSettings().setAppCacheEnabled( true );
        mwebView.getSettings().setJavaScriptEnabled( true );
        if(isNetworkAvailable()) {
            mwebView.getSettings().setCacheMode(WebSettings.LOAD_DEFAULT); // load online by default
            mwebView.loadUrl(url_newLead);
        }
        else if ( !isNetworkAvailable() ) { // loading offline
            mwebView.getSettings().setCacheMode( WebSettings.LOAD_CACHE_ELSE_NETWORK );
            Toast.makeText(getApplicationContext(), " Sorry! You are not Connect with Internet", Toast.LENGTH_LONG).show();
        }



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

    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService( CONNECTIVITY_SERVICE );
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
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

