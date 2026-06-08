package com.tejgroups.SudhirClasses;


import android.Manifest;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.Fragment;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.CardView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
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

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.tejgroups.SudhirClasses.Fragments.DashboardFragment;
import com.tejgroups.SudhirClasses.Fragments.ProfileFragment;
import com.tejgroups.SudhirClasses.Pojo.Config1;
import com.tejgroups.SudhirClasses.PushNotification.FcmTokenSync;
import com.tejgroups.SudhirClasses.PushNotification.SharedPrefManager;
import com.tejgroups.SudhirClasses.Views.Forum;
import com.tejgroups.SudhirClasses.Views.NotificationListActivity;

public class MainActivity extends AppCompatActivity {

    Context context = this;

    public String value_username;
    String ids = "";
    String name = "";
    String address = "";
    String DOB = "";
    String cno1 = "";
    String board = "";
    String medium = "";
    String class_name = "";
    String no = "";
    String id1 = "";
    String photo = "";
    String a1;
    SharedPreferences pref1;
    PopupWindow popupWindow;
    private MyUtility myUtility;


    public static int navItemIndex = 0;

    private static final String TAG_HOME = "home";
    private static final String TAG_PROFILE = "profile";
    private static final String TAG_Attendance = "attendance";
    private static final String TAG_Subject = "subject";
    private static final String TAG_fees = "fees";
    private static final String TAG_timetable = "timetable";
    private static final String TAG_testmarks = "testmarks";
    private static final String TAG_etimetable = "etimetable";
    private static final String TAG_qpaper = "qpaper";

    // toolbar titles respected to selected nav menu item
    private String[] activityTitles;

    // flag to load home fragment when user presses back key
    private Handler handler;

    String username_student, tokenss;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SharedPreferences pref2 = getSharedPreferences("testapp", MODE_PRIVATE);
        a1 = pref2.getString("username", null);
        Log.e("aaaak", a1);//getting username from shared pref which is stored in login activity
        value_username = a1;

        isNetOn();

        //=================username=================================================================
        SharedPreferences preff2 = getSharedPreferences("testapp", MODE_PRIVATE);
        username_student = preff2.getString("username", null);
        Log.e("aaaak", username_student);//getting username from shared pref which is stored in login activity
        value_username = username_student;
        //==========================================================================================

        //=================tokens===================================================================
        //   SharedPreferences pref_token = getSharedPreferences("token", MODE_PRIVATE);
        //  tokenss = pref_token.getString("token", null);
        //  Log.e("aaaak1", tokenss);//getting token from shared pref
        //==========================================================================================

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                //=================id===================================================================
                SharedPreferences pref_id = getSharedPreferences("SharID", MODE_PRIVATE);
                // SharedPreferences pref = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
                ids = pref_id.getString("userid", id1);
                Log.e("aaaak2", ids);
                //==========================================================================================
            }
        }, 3000);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                //  Log.e("jjjhfggf", ids);
                //  Log.e("jjjhfggf", tokenss);
                // Log.e("jjjhfggf", username_student);


                // insertTokenToDatabase(ids, tokenss, username_student);
            }
        }, 3000);
        handler = new Handler();
        myUtility = MyUtility.getObj();

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab_btn);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Forum.class);
                intent.putExtra("NO", id1);
                startActivity(intent);
            }
        });

        setupNavigationView();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_student, menu);
        MenuItem notif = menu.findItem(R.id.notifications);
        if (notif != null) {
            notif.setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.notifications:
                Intent ni = new Intent(MainActivity.this, NotificationListActivity.class);
                ni.putExtra(NotificationListActivity.EXTRA_INQUIRY_ID, id1);
                startActivity(ni);
                return true;
            case R.id.about_insti:
                return true;
            case R.id.about_app:
                return true;
            case R.id.logout:

                //return true;
            default:
                return super.onOptionsItemSelected(item);
        }

    }

    private void setupNavigationView() {
        final BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_nav);
        if (bottomNavigationView != null) {
            Menu menu = bottomNavigationView.getMenu();
            selectFragment(menu.getItem(0));

            bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    selectFragment(item);
                    return false;
                }
            });
        }
    }

    protected void selectFragment(MenuItem item) {
        item.setChecked(true);
        switch (item.getItemId()) {
            case R.id.home:
                pushFragment(new DashboardFragment());
                break;
            case R.id.profile:
                pushFragment(new ProfileFragment());
                break;
            case R.id.call_support:
                final View popupView = LayoutInflater.from(MainActivity.this).inflate(R.layout.callpopup, null);
                final PopupWindow popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);

                CardView call_support = (CardView) popupView.findViewById(R.id.call_support);
                CardView app_support = (CardView) popupView.findViewById(R.id.app_support);

                call_support.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(Intent.ACTION_DIAL);
                        Uri data = Uri.parse("tel: +919422029448");
                        intent.setData(data);
                        if (ActivityCompat.checkSelfPermission(MainActivity.this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                            // TODO: Consider calling
                            //    ActivityCompat#requestPermissions
                            // here to request the missing permissions, and then overriding
                            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                            //                                          int[] grantResults)
                            // to handle the case where the user grants the permission. See the documentation
                            // for ActivityCompat#requestPermissions for more details.
                            return;
                        }
                        startActivity(intent);
                    }
                });

                app_support.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(Intent.ACTION_DIAL);
                        Uri data = Uri.parse("tel: +919168681342");
                        intent.setData(data);
                        if (ActivityCompat.checkSelfPermission(MainActivity.this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                            // TODO: Consider calling
                            //    ActivityCompat#requestPermissions
                            // here to request the missing permissions, and then overriding
                            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                            //                                          int[] grantResults)
                            // to handle the case where the user grants the permission. See the documentation
                            // for ActivityCompat#requestPermissions for more details.
                            return;
                        }
                        startActivity(intent);
                    }
                });
                ImageView close = (ImageView)popupView.findViewById(R.id.close);

                close.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        popupWindow.dismiss();

                    }
                });



                popupWindow.showAsDropDown(popupView, 0, 0);
                break;
            case R.id.nav_share:

                String shareBody = "https://play.google.com/store/apps/details?id=in.tejgroups.tejclasses";

                Intent sharingIntent = new Intent(android.content.Intent.ACTION_SEND);
                sharingIntent.setType("text/plain");
                sharingIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, "Sudhir Classes (Open it in Google Play Store to Download the Application)");

                sharingIntent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
                startActivity(Intent.createChooser(sharingIntent, "Share via"));

                break;
          /* case R.id.logout:
                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                        context);
                alertDialogBuilder.setMessage("Are you sure to Logout?");
                alertDialogBuilder
                        .setCancelable(false)
                        .setPositiveButton("Yes",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog,int id) {

                                        SharedPreferences sp=getSharedPreferences("testapp",MODE_PRIVATE);
                                        SharedPreferences.Editor e=sp.edit();
                                        e.clear();
                                        e.commit();

                                        SharedPreferences preference1 = getSharedPreferences("notification", MODE_PRIVATE);
                                        SharedPreferences.Editor editor = preference1.edit();

                                        editor.clear();
                                        editor.commit();

                                        startActivity(new Intent(MainActivity.this,FirstPage.class));
                                        finish();   //finish current activity

                                    }
                                })
                        .setNegativeButton("No",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });


                AlertDialog alertDialog = alertDialogBuilder.create();
                alertDialog.show();*/
        }
    }

    protected void pushFragment(Fragment fragment)
    {
        if(fragment!=null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.frame, fragment).commit();
        }

    }

    private void insertTokenToDatabase(String student_a3, String student_a1, String student_name1) {
        class SendPostReqAsyncTask extends AsyncTask<String, Void, String> {
            private Dialog loadingDialog;

            @Override
            protected void onPreExecute() {
                super.onPreExecute();
                loadingDialog = ProgressDialog.show(MainActivity.this, "Please wait", "Loading...");
            }

            @Override
            protected String doInBackground(String... params) {

                SharedPreferences pref_id = getSharedPreferences("SharID", MODE_PRIVATE);
                // SharedPreferences pref = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
                String ids = pref_id.getString("userid", id1);
                Log.e("aaaak2", ids);
                //  editor.apply();

                SharedPreferences pref_token = getSharedPreferences("token", MODE_PRIVATE);
                tokenss = pref_token.getString("token", null);
                Log.e("aaaak1", tokenss);//getting token from shared pref
                Log.e("Tokensddd", tokenss);

                // a6= getIntent().getExtras().getString("NO1");
                String a6 = username_student;
                Log.e("ididid", a6);
                List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
                nameValuePairs.add(new BasicNameValuePair("title", ids)); //id
                nameValuePairs.add(new BasicNameValuePair("id", tokenss)); // tokens
                nameValuePairs.add(new BasicNameValuePair("username", a6)); // username

                try {
                    HttpClient httpClient = new DefaultHttpClient();
                    HttpPost httpPost = new HttpPost(
                            "https://sudhirclasses.tejitsolutions.com/webservices/tokeninsert.php");
                    httpPost.setEntity(new UrlEncodedFormEntity(nameValuePairs));

                    HttpResponse response = httpClient.execute(httpPost);

                    HttpEntity entity = response.getEntity();

                } catch (ClientProtocolException e) {

                } catch (IOException e) {

                }
                return "success";
            }

            @Override
            protected void onPostExecute(String result) {
                super.onPostExecute(result);
                loadingDialog.dismiss();
              //  Toast.makeText(getApplicationContext(), result, Toast.LENGTH_LONG).show();
            }
        }
        SendPostReqAsyncTask sendPostReqAsyncTask = new SendPostReqAsyncTask();
        sendPostReqAsyncTask.execute(student_a3, student_a1, student_name1);
    }




    public void getData() {
        if (value_username.equals("")) {
           // Toast.makeText(this, "Please enter an id_user", Toast.LENGTH_LONG).show();
            return;
        }
        //loading = ProgressDialog.show(this, "Please wait...", "Fetching...", false, false);

        String url = Config1.URL + value_username;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //      loading.dismiss();
               // String data=response.substring(3);
                showJSON(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(MainActivity.this, "No Internet", Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }

    public void showJSON(String response) {

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config1.JSON_ARRAY);
            JSONObject collegeData = result.getJSONObject(0);
            no = collegeData.getString(Config1.KEY_RNO);
            id1 = collegeData.getString(Config1.KEY_RID);
            FcmTokenSync.registerToken(this, id1);
            name = collegeData.getString(Config1.KEY_NAME);
            address = collegeData.getString(Config1.KEY_ADDRESS);
            DOB = collegeData.getString(Config1.KEY_VC);
            cno1 = collegeData.getString(Config1.KEY_cno);
            board = collegeData.getString(Config1.KEY_BOARD);
            medium = collegeData.getString(Config1.KEY_MEDIUM);
            class_name = collegeData.getString(Config1.KEY_CLASS);
            photo=collegeData.getString(Config1.KEY_PHOTO);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private boolean isNetOn() {
        // get Connectivity Manager object to check connection
        ConnectivityManager connec =
                (ConnectivityManager) getSystemService(getBaseContext().CONNECTIVITY_SERVICE);

        // Check for network connections
        if (connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTED ||
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTED) {
            getData();
            return true;
        } else if (
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.DISCONNECTED ||
                        connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.DISCONNECTED) {

            Toast.makeText(this, "Sorry! You are not Connected with Internet", Toast.LENGTH_LONG).show();
            //displayAlertDialog();
            return false;
        }
        return false;
    }

    @Override
    public void onBackPressed() {

            myUtility.showExitAlert(context);

    }


}
