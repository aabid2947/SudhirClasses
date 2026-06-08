package com.tejgroups.SudhirClasses.StaffModule;

import android.app.DownloadManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ListView;

import com.tejgroups.SudhirClasses.R;

public class AddMarkScore extends AppCompatActivity {
    String id;
    ListView list;
    String listItem;
    private long enqueue;
    private DownloadManager dm;
    private WebView webView;
    private WebSettings webSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_mark_score);
        getSupportActionBar().setTitle("   Add Score   ");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // getSupportActionBar().hide();
        listItem = getIntent().getStringExtra("test_no");
        webView = (WebView)findViewById(R.id.webView1);
        String url_agreement = "https://sudhirclasses.tejitsolutions.com/webservices-staff/Load-Data.php?load_condition=mark_scored&&test_number="+listItem;

        webView.loadUrl(url_agreement);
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
