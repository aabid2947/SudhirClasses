package com.tejgroups.SudhirClasses.Fragments;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.Fragment;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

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
import java.util.List;

import com.tejgroups.SudhirClasses.Adapters.CGrid;
import com.tejgroups.SudhirClasses.DatabaseHelper;
import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.Name;
import com.tejgroups.SudhirClasses.Pojo.Config1;
import com.tejgroups.SudhirClasses.PushNotification.SharedPrefManager;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_board;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.Views.AboutApp;
import com.tejgroups.SudhirClasses.Views.Attendance1;
import com.tejgroups.SudhirClasses.Views.ExamTimetable;
import com.tejgroups.SudhirClasses.Views.Homework;
import com.tejgroups.SudhirClasses.Views.Installments;
import com.tejgroups.SudhirClasses.Views.QuestionPaper;
import com.tejgroups.SudhirClasses.Views.TestMarks;
import com.tejgroups.SudhirClasses.Views.Timetable;
import android.widget.PopupWindow;

import static android.content.Context.MODE_PRIVATE;

public class HomeFragment extends Fragment implements Toolbar.OnMenuItemClickListener{
    GridView gridView;

    int icons[]={R.drawable.atten,R.drawable.payment,R.drawable.timetable,R.drawable.testmark1,R.drawable.exam,R.drawable.q_paper,R.drawable.homework,R.drawable.download1,R.drawable.record};

    String names[]={"Attendence","Fees","Time Table","Test Marks","Test Schedule","Question Paper","Homework","Call Support","Report"};

    public String value_username,contact;
    String name = "";
    String gender = "";
    String DOB = "";
    String cno1 = "";
    String board = "";
    String medium = "";
    String class_name = "";
    String no = "";
    String id1 = "";
    String photo="";
    String a1;
    ImageView imageView;
    TextView txt_name;
    PopupWindow popupWindow;
        Toolbar toolbar;

    private DatabaseHelper db;
    //View objects
    private ListView listViewNames;

    //List to store all the names
    private List<Name> names1;

    //1 means data is synced and 0 means data is not synced
    public static final int NAME_SYNCED_WITH_SERVER = 1;
    public static final int NAME_NOT_SYNCED_WITH_SERVER = 0;

    //a broadcast to know weather the data is synced or not
    public static final String DATA_SAVED_BROADCAST = "net.simplifiedcoding.datasaved";

    //Broadcast receiver to know the sync status
    private BroadcastReceiver broadcastReceiver;



    public HomeFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(final LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        View view= inflater.inflate(R.layout.fragment_home, container, false);

        imageView=(ImageView)view.findViewById(R.id.imageview_profile);
        txt_name=(TextView)view.findViewById(R.id.name);


        db = new DatabaseHelper(getActivity());
        names1 = new ArrayList<>();

        toolbar=(Toolbar)view.findViewById(R.id.toolbar);
        toolbar.inflateMenu(R.menu.menus);
        toolbar.setOnMenuItemClickListener(this);
       // setHasOptionsMenu(true);

        // imageView.setImageResource(R.drawable.logo);
        SharedPreferences pref2 = getActivity().getSharedPreferences("testapp", MODE_PRIVATE);
        a1 = pref2.getString("username", null);
        Log.e("aaaak", a1);//getting username from shared pref which is stored in login activity
        value_username = a1;

        CGrid adapter = new CGrid(getContext(), names, icons);
        gridView = (GridView) view.findViewById(R.id.grid_view);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                 if(names[position].equals("Test Marks"))
                {
                    Intent intent=new Intent(getContext(),TestMarks.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                }
                else if(names[position].equals("Attendence"))
                {
                    Intent intent=new Intent(getContext(),Attendance1.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                }
                else if(names[position].equals("Fees"))
                {
                    Intent intent=new Intent(getContext(),Installments.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                }
                else if(names[position].equals("Question Paper"))
                {
                    Intent intent=new Intent(getContext(),QuestionPaper.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                }
                else if(names[position].equals("Time Table"))
                {
                    Intent intent=new Intent(getContext(),Timetable.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                }
                else if(names[position].equals("Test Schedule"))
                {
                    Intent intent=new Intent(getContext(),ExamTimetable.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                }
                else if(names[position].equals("Homework"))
                {
                    Intent intent=new Intent(getContext(),Homework.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                }

                else if(names[position].equals("Call Support"))
                {
                    //getContact();
                    final View popupView = LayoutInflater.from(getActivity()).inflate(R.layout.callpopup, null);
                    final PopupWindow popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);

                    ImageView close = (ImageView)popupView.findViewById(R.id.close);
//                    TextView callsupport = (TextView)popupView.findViewById(R.id.call_support);
//                    TextView softwaresupport = (TextView)popupView.findViewById(R.id.software_support);
                     Button cancel=popupView.findViewById(R.id.cancel);

                    cancel.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            popupWindow.dismiss();
                        }
                    });

                    popupWindow.showAsDropDown(popupView, 0, 0);


                }
                 else
                 if(names[position].equals("Report"))
                {
                    /*Intent intent=new Intent(getContext(),StudentreportActivity.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);*/
                }

            }
        });

        ConnectivityManager cm = (ConnectivityManager)getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {
            getData();
        }else {
            loadNames();
        }

        broadcastReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {

            }
        };

        //registering the broadcast receiver to update sync status
        getActivity().registerReceiver(broadcastReceiver, new IntentFilter(DATA_SAVED_BROADCAST));
      //  isNetOn();
        return view;
    }
    private void loadNames() {
        Cursor cursor = db.getProfile();
        if (cursor.moveToFirst()) {
            do {
                txt_name.setText(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_PROFILE2)));

            } while (cursor.moveToNext());
        }
    }
    private void saveNameToLocalStorage(String rollno,String name,String gender,String dob, int status) {
        db.addProfile(rollno,name,gender,dob, status);
    }


    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {

        inflater.inflate(R.menu.menus,menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId())
        {
            case R.id.about_insti:
                return true;
           /* case R.id.share:
                String shareBody = "https://play.google.com/store/apps/details?id=in.tejgroups.tejclasses";

                Intent sharingIntent = new Intent(android.content.Intent.ACTION_SEND);
                sharingIntent.setType("text/plain");
                sharingIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, "Sudhir Classes (Open it in Google Play Store to Download the Application)");

                sharingIntent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
                startActivity(Intent.createChooser(sharingIntent, "Share via"));

                return true;*/
            case R.id.about_app:
                return true;
            case R.id.logout:

                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    public void getData() {
        if (value_username.equals("")) {
            Toast.makeText(getActivity(), "Please enter an id_user", Toast.LENGTH_LONG).show();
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
                        Toast.makeText(getActivity(), "No Internet", Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getActivity());
        requestQueue.add(stringRequest);
    }

    public void showJSON(String response) {

        db.DeleteProfile();
        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config1.JSON_ARRAY);
            JSONObject collegeData = result.getJSONObject(0);
            no = collegeData.getString(Config1.KEY_RNO);
            id1 = collegeData.getString(Config1.KEY_RID);
            name = collegeData.getString(Config1.KEY_NAME);
            gender = collegeData.getString(Config1.KEY_ADDRESS);
            DOB = collegeData.getString(Config1.KEY_VC);
            cno1 = collegeData.getString(Config1.KEY_cno);
            board = collegeData.getString(Config1.KEY_BOARD);
            medium = collegeData.getString(Config1.KEY_MEDIUM);
            class_name = collegeData.getString(Config1.KEY_CLASS);
            photo=collegeData.getString(Config1.KEY_PHOTO);

            txt_name.setText(name);

            String src="https://sudhirclasses.tejitsolutions.com/uploads/"+ photo;

            Glide.with(this).load(src).into(imageView);

            insertTokenToDatabase();
            saveNameToLocalStorage(no,name, gender,DOB,NAME_SYNCED_WITH_SERVER);

            SharedPreferences preference = getContext().getSharedPreferences("ID", MODE_PRIVATE);
            SharedPreferences.Editor editor = preference.edit();
            editor.putString("id", id1);
            editor.commit();

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    private boolean isNetOn() {
        // get Connectivity Manager object to check connection
        ConnectivityManager connec =
                (ConnectivityManager) getActivity().getSystemService(getActivity().getBaseContext().CONNECTIVITY_SERVICE);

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

            Toast.makeText(getActivity(), "Sorry! You are not Connected with Internet", Toast.LENGTH_LONG).show();
            //displayAlertDialog();
            return false;
        }
        return false;
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        switch (item.getItemId())
        {
            case R.id.about_insti:
                return true;
            /*case R.id.share:
                String shareBody = "https://play.google.com/store/apps/details?id=in.tejgroups.tejclasses";

                Intent sharingIntent = new Intent(android.content.Intent.ACTION_SEND);
                sharingIntent.setType("text/plain");
                sharingIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, "Sudhir Classes (Open it in Google Play Store to Download the Application)");

                sharingIntent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
                startActivity(Intent.createChooser(sharingIntent, "Share via"));

                return true;*/
            case R.id.about_app:
                Intent intent=new Intent(getActivity(), AboutApp.class);
                getActivity().startActivity(intent);
                return true;
            case R.id.logout:
                return true;

            default:
                return super.onOptionsItemSelected(item);
        }
    }

    private void getContact() {
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_board.URL_BOARD+"load_condition=contact_no&&stud_id="+id1;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //  loading.dismiss();
                showJSON1(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //      Toast.makeText(Subject.this,error.getMessage().toString(), Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getActivity());
        requestQueue.add(stringRequest);
    }

    private void showJSON1(String response) {

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_board.JSON_ARRAY_BOARD);
            for (int i = 0; i < result.length(); i++) {
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                contact = collegeData.getString(config_board.KEY_CONTACT);

                Intent intent = new Intent(Intent.ACTION_CALL);
                Uri data = Uri.parse("tel: +91"+contact);
                intent.setData(data);
                if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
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

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void insertTokenToDatabase() {
        class SendPostReqAsyncTask extends AsyncTask<String, Void, String> {
            // private Dialog loadingDialog;

            @Override
            protected void onPreExecute() {
                super.onPreExecute();
                //  loadingDialog = ProgressDialog.show(MainActivity.this, "Please wait", "Loading...");
            }

            @Override
            protected String doInBackground(String... params) {

                final String token = SharedPrefManager.getInstance(getActivity()).getDeviceToken();
                //  String token = FirebaseInstanceId.getInstance().getToken();
                List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
                nameValuePairs.add(new BasicNameValuePair("inquiry_id", id1)); //id
                nameValuePairs.add(new BasicNameValuePair("token", token)); // tokens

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
                //  loadingDialog.dismiss();
                //  Toast.makeText(getApplicationContext(), result, Toast.LENGTH_LONG).show();
            }
        }
        SendPostReqAsyncTask sendPostReqAsyncTask = new SendPostReqAsyncTask();
        sendPostReqAsyncTask.execute();


    }

}
