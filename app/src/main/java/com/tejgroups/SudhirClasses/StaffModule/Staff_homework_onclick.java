package com.tejgroups.SudhirClasses.StaffModule;

import android.app.DownloadManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;

import com.bumptech.glide.Glide;

import com.tejgroups.SudhirClasses.R;

public class Staff_homework_onclick extends AppCompatActivity {
    String listItem;
    private long enqueue;
    private DownloadManager dm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_homework_onclick);
        getSupportActionBar().setTitle("   Homework");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // getSupportActionBar().hide();
        listItem = getIntent().getStringExtra("listItem");
        ImageView imageView = (ImageView)findViewById(R.id.webView1);
        String img_path = "https://sudhirclasses.tejitsolutions.com/"+listItem;
        Glide.with(getApplicationContext()).load(img_path).into(imageView);

        //Log.e("List", listItem);
//        WebView webView_qpaper_onclick = new WebView(Staff_homework_onclick.this);
//        webView_qpaper_onclick.getSettings().setJavaScriptEnabled(true);// enable webservice
//        webView_qpaper_onclick.setWebViewClient(new WebViewClient());// forcing webview to load on an activity
//        String url = "https://docs.google.com/viewerng/viewer?url=https://sudhirclasses.tejitsolutions.com/" + listItem;
//        webView_qpaper_onclick.loadUrl(url);
//        setContentView(webView_qpaper_onclick);


    }

//    @Override
//    public boolean onCreateOptionsMenu(Menu menu) {
//        MenuInflater inflater = getMenuInflater();
//        inflater.inflate(R.menu.download_menu, menu);
//        return true;
//    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                onBackPressed();
                return true;

//            case R.id.download:
//                dm = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
//                DownloadManager.Request request = new DownloadManager.Request(
//                        Uri.parse("https://sudhirclasses.tejitsolutions.com/" + listItem));
//                enqueue = dm.enqueue(request);
//                Intent i = new Intent();
//                i.setAction(DownloadManager.ACTION_VIEW_DOWNLOADS);
//                startActivity(i);
//
//                finish();
//                BroadcastReceiver receiver = new BroadcastReceiver() {
//                    @Override
//                    public void onReceive(Context context, Intent intent) {
//                        String action = intent.getAction();
//                        if (DownloadManager.ACTION_DOWNLOAD_COMPLETE.equals(action)) {
//                            long downloadId = intent.getLongExtra(
//                                    DownloadManager.EXTRA_DOWNLOAD_ID, 0);
//                            DownloadManager.Query query = new DownloadManager.Query();
//                            query.setFilterById(enqueue);
//                            Cursor c = dm.query(query);
//                            if (c.moveToFirst()) {
//                                int columnIndex = c
//                                        .getColumnIndex(DownloadManager.COLUMN_STATUS);
//                                if (DownloadManager.STATUS_SUCCESSFUL == c
//                                        .getInt(columnIndex)) {
//
//
//                                    String uriString = c
//                                            .getString(c
//
//                                                    .getColumnIndex(DownloadManager.COLUMN_LOCAL_URI));
//
//                                }
//                            }
//                        }
//                    }
//                };
//
//                registerReceiver(receiver, new IntentFilter(
//                        DownloadManager.ACTION_DOWNLOAD_COMPLETE));
//                return true;

            default:
                return super.onOptionsItemSelected(item);
        }

    }

}
