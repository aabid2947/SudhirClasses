package com.tejgroups.SudhirClasses.AdminModule;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import com.tejgroups.SudhirClasses.R;

public class AdminLoginSession extends AppCompatActivity {

    private static final int INPUT_FILE_REQUEST_CODE = 2888;
    private static final int FILECHOOSER_RESULTCODE = 2888;
    private static final String TAG = Main2Activity.class.getSimpleName();
    private WebView webView;
    private WebSettings webSettings;
    private ValueCallback<Uri> mUploadMessage;
    private Uri mCapturedImageURI = null;
    private ValueCallback<Uri[]> mFilePathCallback;
    private String mCameraPhotoPath;

    private Context mContext=this;
    SharedPreferences preference;
    String uname,pass;
    String url_timetable;
    // SwipeRefreshLayout swipeRefreshLayout;
    public ValueCallback<Uri[]> uploadMessage;
    public ValueCallback<Uri> uploadMessage1;
    public static final int REQUEST_SELECT_FILE = 100;
    //    private final static int FILECHOOSER_RESULTCODE = 100;
    private static final int READ_REQUEST_CODE = 42;
    private static int Time_out=1000;

    String url,title;
    private ProgressDialog progressDialog;
    Handler updateBarHandler;
    private Dialog loadingDialog;



    private Handler handler = new Handler() {
        @Override
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1: {
                    if (!isNetOn()) // if internet is off
                    {
                       // Intent i = new Intent(getApplicationContext(), NoInternetActivity.class);
                        //startActivity(i);
                    } else {
                        webView.goBack(); // webview goback method
                    }

                }
                break;
            }
        }
    };

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent intent) {

        super.onActivityResult(requestCode, resultCode, intent);

        if (requestCode == FILECHOOSER_RESULTCODE) {

            if (null == this.mUploadMessage) {
                return;
            }

            Uri result = null;

            try {
                if (resultCode != RESULT_OK) {

                    result = null;

                } else {

                    // retrieve from the private variable if the intent is null
                    result = intent == null ? mCapturedImageURI : intent.getData();
                }
            } catch (Exception e) {
                Toast.makeText(getApplicationContext(), "activity :" + e, Toast.LENGTH_LONG).show();
            }

            mUploadMessage.onReceiveValue(result);
            mUploadMessage = null;

        }
        if (requestCode == READ_REQUEST_CODE && resultCode == RESULT_OK) {

            Uri uri = null;
            if (intent != null) {
                uri = intent.getData();
                Log.i(TAG, "Uri: " + uri.toString());
                //  showImage(uri);
            }
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) { // for Android versions lollipop & more
            if (requestCode == REQUEST_SELECT_FILE) {
                if (uploadMessage == null)
                    return;
                uploadMessage.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(resultCode, intent));
                uploadMessage = null;
            }
        } else if (requestCode == REQUEST_SELECT_FILE) {
            if (mUploadMessage == null)
                return;
            // Use MainActivity.RESULT_OK if you're implementing WebView inside Fragment
            // Use RESULT_OK only if you're implementing WebView inside an Activity
            Uri result = intent == null || resultCode != Main2Activity.RESULT_OK ? null : intent.getData();

            mUploadMessage.onReceiveValue(result);
            mUploadMessage = null;
        } else
            Toast.makeText(getApplicationContext(), "Failed to Upload Image", Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login_session);
        mContext = this;

        //  swipeRefreshLayout = (SwipeRefreshLayout) findViewById(R.id.swipeContainer);

        Intent intent=getIntent();
        url=intent.getStringExtra("url");
        title=intent.getStringExtra("title");

        // loadingDialog = ProgressDialog.show(LoginSession.this, "Please wait", "Loading...");
        updateBarHandler=new Handler();
        progressDialog=new ProgressDialog(this);
        progressDialog.setMessage("Please Wait");
        progressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        progressDialog.setIndeterminate(true);
        progressDialog.setProgress(0);
        progressDialog.setMax(100);
        progressDialog.show();
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    while (progressDialog.getProgress() <= progressDialog.getMax()) {
                        Thread.sleep(1000);
                        updateBarHandler.post(new Runnable() {
                            @Override
                            public void run() {
                                progressDialog.incrementProgressBy(10);
                            }
                        });
                        if (progressDialog.getProgress() == progressDialog.getMax()) {
                            progressDialog.dismiss();
                        }
                    }
                }catch (Exception e)
                {

                }
            }
        }).start();


        // getSupportActionBar().setTitle(title);
        // getSupportActionBar().setBackgroundDrawable(getResources().getDrawable(R.drawable.action_bar_background));

        SharedPreferences pref2 =getSharedPreferences("testapp", MODE_PRIVATE);
        uname = pref2.getString("username", null);
        pass=pref2.getString("password",null);

        webView = (WebView)findViewById(R.id.webView_timetable);
        url_timetable = "http://payroll.tejitsolutions.com/System/Admin/"+url;
        String url_login="http://payroll.tejitsolutions.com/Android-Login.php?"+"username="+uname+ "&&"+"password="+pass;
      //  webView.addJavascriptInterface(new WebAppInterface(this),"Android");
        webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setJavaScriptCanOpenWindowsAutomatically(true);
        webSettings.getJavaScriptEnabled();
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setAllowFileAccess(true);
        webSettings.setDomStorageEnabled(true);

        //  webView.loadUrl(url_login);


        String appCachePath=getApplicationContext().getCacheDir().getAbsolutePath();
        webSettings.setAppCachePath(appCachePath);
        webSettings.setAllowFileAccess(true);
        webSettings.setAppCacheEnabled(true);

        webView.setWebViewClient(new Client());

        if (Build.VERSION.SDK_INT >= 19) {
            webView.setLayerType(View.LAYER_TYPE_HARDWARE, null);
        }
        else if(Build.VERSION.SDK_INT >=11 && Build.VERSION.SDK_INT < 19) {
            webView.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        }
        // webView.loadUrl(url_agreement);
        webView.getSettings().setPluginState(WebSettings.PluginState.ON);

        if (!isNetOn()) {

            // finish();
        } else {
            //  WebV.loadUrl(url);
           // loadurl(url_login);
            // loadingDialog.dismiss();
            //  loadurl1(url_timetable);
            // start_WebView();

            webView.setOnKeyListener(new View.OnKeyListener() {
                public boolean onKey(View v, int keyCode, KeyEvent event) {
                    if (keyCode == KeyEvent.KEYCODE_BACK
                            && event.getAction() == MotionEvent.ACTION_UP
                            && webView.canGoBack()) {
                        handler.sendEmptyMessage(1);
                        return true;
                    }
                    return false;
                }
            });
        }



        final WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent=new Intent(AdminLoginSession.this,AdminDashboard.class);
                startActivity(intent);
                finish();
            }
        },Time_out);

    }



    public class Client extends WebViewClient {
        ProgressDialog progressDialog;
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            // If url contains mailto link then open Mail Intent
            if (url.contains("mailto:")) {
                // Could be cleverer and use a regex
                //Open links in new browser
                view.getContext().startActivity(
                        new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                // Here we can open new activity
                return true;
            }else {
                // Stay within this webview and load url
                view.loadUrl(url);
                return true;
            }


        }
        //Show loader on url load
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            // Then show progress  Dialog
            // in standard case YourActivity.this
            if (progressDialog == null) {
                progressDialog = new ProgressDialog(getApplication());
                progressDialog.setMessage("Loading...");
                progressDialog.show();
            }
        }
        // Called when all page resources loaded
        public void onPageFinished(WebView view, String url) {
            try {
                // Close progressDialog
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                    progressDialog = null;
                }
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private boolean isNetOn() {
        // get Connectivity Manager object to check connection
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

            Toast.makeText(getApplicationContext(), " Sorry! You are not Connected with Internet", Toast.LENGTH_LONG).show();
            return false;
        }
        return false;
    }

}
