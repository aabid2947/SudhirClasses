package com.tejgroups.SudhirClasses.Fragments;

import android.Manifest;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.Fragment;
import android.support.v7.widget.CardView;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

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

import com.tejgroups.SudhirClasses.Adapters.UserAdapter;
import com.tejgroups.SudhirClasses.DatabaseHelper;
import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.Name;
import com.tejgroups.SudhirClasses.Pojo.Config1;
import com.tejgroups.SudhirClasses.PushNotification.SharedPrefManager;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_board;
import com.tejgroups.SudhirClasses.Views.AboutApp;
import com.tejgroups.SudhirClasses.Views.Attendance1;
import com.tejgroups.SudhirClasses.Views.FirstPage;
import com.tejgroups.SudhirClasses.Views.Forum;
import com.tejgroups.SudhirClasses.Views.Homework;
import com.tejgroups.SudhirClasses.Views.Installments;
import com.tejgroups.SudhirClasses.Views.NotificationListActivity;
import com.tejgroups.SudhirClasses.Views.QuestionPaper;
import com.tejgroups.SudhirClasses.Views.TestMarks;
import com.tejgroups.SudhirClasses.Views.Timetable;

import static android.content.Context.MODE_PRIVATE;

public class DashboardFragment extends Fragment implements Toolbar.OnMenuItemClickListener{

    static public String value_username,contact;
    static String name = "";
    static String gender = "";
    static String DOB = "";
    static String cno1 = "";
    static String board = "";
    static String medium = "";
    static String class_name = "";
    static String no = "";
    static String id1 = "";
    static String attendance_id = "";
    static String photo="";
    static PieChart pieChart;
    static BarChart barChart;
    static Toolbar toolbar;
    static TextView pass,fail,absent1;
    //RecyclerView recyclerView;
    static RecyclerView.Adapter adapter;
    static RecyclerView listView;
    static List<GetDataAdapter> GetDataAdapter1;
    static View popupView;
    static String a1;
    static PopupWindow popupWindow;
    static ImageView imageView;
    static TextView txt_name;
    public int[] yValues = {0, 0, 0};
    public String[] zValues = {"", "", ""};
    public String[] xValues = {"", "", ""};
    String present = "Present", absent = "Absent", holiday = "Holidays";
    public static final int[] MY_COLORS = {
            Color.rgb(66, 133, 244),
            Color.rgb(253, 85, 85),
            Color.rgb(0, 200, 81),};
    static private DatabaseHelper db;
    private ListView listViewNames;
    static CardView timetable_card,homework_card,questionpaper_card,fees_card,complaint_card;
    private List<Name> names1;
    public static final int NAME_SYNCED_WITH_SERVER = 1;
    public static final int NAME_NOT_SYNCED_WITH_SERVER = 0;
    public static final String DATA_SAVED_BROADCAST = "net.simplifiedcoding.datasaved";
    private BroadcastReceiver broadcastReceiver;
    static RecyclerView.LayoutManager recyclerViewlayoutManager;
    static Context context, context1;
    CardView attendance_card, test_card;

    public DashboardFragment() {
        // Required empty public constructor
    }
    private ListView getListViewNames;

    //List to store all the names
    private List<Name> names;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_dashboard2, container, false);
        pieChart = (PieChart) view.findViewById(R.id.chart1);
        barChart=(BarChart)view.findViewById(R.id.chart2);
        imageView=(ImageView)view.findViewById(R.id.imageview_profile);
        txt_name=(TextView)view.findViewById(R.id.name);
        timetable_card = (CardView)view.findViewById(R.id.timetable_card);
        homework_card=(CardView)view.findViewById(R.id.homework_card);
        questionpaper_card=(CardView)view.findViewById(R.id.questionpaper_card);
        fees_card=(CardView)view.findViewById(R.id.fees_card);
        complaint_card=(CardView)view.findViewById(R.id.complaint_card);
        pass=(TextView)view.findViewById(R.id.pass_cnt);
        fail=(TextView)view.findViewById(R.id.fail_cnt);
        absent1=(TextView)view.findViewById(R.id.absent1);
        attendance_card = (CardView)view.findViewById(R.id.bankcardId);
        test_card = (CardView)view.findViewById(R.id.bankcardId1);
        //recyclerView=(RecyclerView)view.findViewById(R.id.recycle);

        context = getActivity();
        context1 = getContext();

        db = new DatabaseHelper(getActivity());
        names1 = new ArrayList<>();

        toolbar=(Toolbar)view.findViewById(R.id.toolbar);
        toolbar.inflateMenu(R.menu.menu_student);
        MenuItem notifItem = toolbar.getMenu().findItem(R.id.notifications);
        if (notifItem != null) {
            notifItem.setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        }
        toolbar.setOnMenuItemClickListener(this);

        SharedPreferences pref2 = getActivity().getSharedPreferences("testapp", MODE_PRIVATE);
        a1 = pref2.getString("username", null);
        Log.e("aaaak", a1);//getting username from shared pref which is stored in login activity
        value_username = a1;

        ConnectivityManager cm = (ConnectivityManager)getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {
            getData(value_username);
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

        pieChart.setUsePercentValues(true);
        pieChart.getDescription().setEnabled(false);
        pieChart.setExtraOffsets(5, 10, 5, 5);
        pieChart.setDragDecelerationFrictionCoef(99f);
        pieChart.setDrawHoleEnabled(false);
        pieChart.setHoleColor(R.color.white);
        pieChart.setTransparentCircleRadius(61f);

        barChart.setDrawBarShadow(false);
        barChart.setDrawValueAboveBar(true);
        barChart.setMaxVisibleValueCount(50);
        //barChart.setPinchZoom(true);
        barChart.setDrawGridBackground(true);
        barChart.getDescription().setEnabled(false);

        timetable_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getContext(),Timetable.class);
                intent.putExtra("NO",id1);
                startActivity(intent);
            }
        });
        homework_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent=new Intent(getContext(),Homework.class);
                intent.putExtra("NO",id1);
                startActivity(intent);

            }
        });
        questionpaper_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent=new Intent(getContext(),QuestionPaper.class);
                intent.putExtra("NO",id1);
                startActivity(intent);

            }
        });
        fees_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent=new Intent(getContext(),Installments.class);
                intent.putExtra("NO",id1);
                startActivity(intent);

            }
        });
        complaint_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(getContext(), Forum.class);
                intent.putExtra("NO", id1);
                startActivity(intent);
            }
        });

        attendance_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),Attendance1.class);
                intent.putExtra("NO",id1);
                startActivity(intent);
            }
        });

        test_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),TestMarks.class);
                intent.putExtra("NO",id1);
                startActivity(intent);
            }
        });

        barChart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getContext(),Attendance1.class);
                intent.putExtra("NO",id1);
                startActivity(intent);
            }
        });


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
    private static void saveNameToLocalStorage(String rollno,String name,String gender,String dob, int status) {
        db.addProfile(rollno,name,gender,dob, status);
    }

    public static void getData(String username) {
        if (value_username.equals("")) {
            Toast.makeText(context, "Please enter an id_user", Toast.LENGTH_LONG).show();
            return;
        }
        //loading = ProgressDialog.show(this, "Please wait...", "Fetching...", false, false);

        String url = Config1.URL + username;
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
                        Toast.makeText(context, "No Internet", Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }

    public static void showJSON(String response) {

        db.DeleteProfile();
        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config1.JSON_ARRAY);
            JSONObject collegeData = result.getJSONObject(0);
            no = collegeData.getString(Config1.KEY_RNO);
            id1 = collegeData.getString(Config1.KEY_RID);
            attendance_id = collegeData.getString("attendance_id");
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

            Glide.with(context).load(src).into(imageView);

            insertTokenToDatabase();
            saveNameToLocalStorage(no,name, gender,DOB,NAME_SYNCED_WITH_SERVER);

            SharedPreferences preference = context1.getSharedPreferences("ID", MODE_PRIVATE);
            SharedPreferences.Editor editor = preference.edit();
            editor.putString("id", id1);
            editor.putString("attendance_id", attendance_id);
            editor.commit();

            getAttendencecnt();

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    public static void getTestMarkCnt() {
        String url = "https://sudhirclasses.tejitsolutions.com/webservices/TestMarksCount.php?no="+id1;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //      loading.dismiss();
                // String data=response.substring(3);
                showJSON2(response);
                barChart.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                    }
                });
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(context, "No Internet", Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }
    public static void showJSON2(String response) {

       // db.DeleteProfile();
        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config1.JSON_ARRAY);
            JSONObject collegeData = result.getJSONObject(0);
            String pass_cnt = collegeData.getString(Config1.KEY_pass_cnt);
            String fail_cnt = collegeData.getString(Config1.KEY_fail_cnt);
            String absent_cnt = collegeData.getString(Config1.KEY_absent_cnt);

            fail.setText("Failed : "+fail_cnt);
            pass.setText("Passed : "+pass_cnt);
            absent1.setText("Absent : "+absent_cnt);


            float p_cnt = Float.parseFloat(pass_cnt);
            float f_cnt = Float.parseFloat(fail_cnt);
            float a_cnt = Float.parseFloat(absent_cnt);

            ArrayList<PieEntry> yvalues = new ArrayList<>();
            yvalues.add(new PieEntry(p_cnt, ""));
            yvalues.add(new PieEntry(f_cnt, ""));
            yvalues.add(new PieEntry(a_cnt, ""));
            pieChart.animateY(2000, Easing.EasingOption.EaseInOutCubic);
            PieDataSet dataSet = new PieDataSet(yvalues, "%");
            dataSet.setSliceSpace(3f);
            dataSet.setSelectionShift(5f);
            dataSet.setColors(ColorTemplate.JOYFUL_COLORS);
            PieData data=new PieData((dataSet));
            data.setValueTextSize(10f);
            data.setValueTextColor(R.color.Yellow);
            pieChart.setData(data);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void getSwitchuser() {
        names.clear();
        String url = "https://sudhirclasses.tejitsolutions.com/webservices/UserList.php?no="+id1;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //      loading.dismiss();
                // String data=response.substring(3);
                showJSON4(response);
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
    public void showJSON4(String response) {

        // db.DeleteProfile();
        try {

            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config1.JSON_ARRAY);
            for (int i = 0; i < result.length(); i++) {

                JSONObject collegeData = result.getJSONObject(i);
                String inquiry_id = collegeData.getString(Config1.KEY_inquiry_id);
                String last_name = collegeData.getString(Config1.KEY_last_name);

                }

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    public static void getAttendencecnt() {
        String url = "https://sudhirclasses.tejitsolutions.com/webservices/AttendanceCount.php?no="+id1;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //      loading.dismiss();
                // String data=response.substring(3);
                showJSON3(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(context, "No Internet", Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);

       // requestQueue.add(stringRequest);
    }
    public static void showJSON3(String response) {

        // db.DeleteProfile();
        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config1.JSON_ARRAY);
            JSONObject collegeData = result.getJSONObject(0);
            String presnt_cnt = collegeData.getString(Config1.KEY_present_cnt);
            String absent1_cnt = collegeData.getString(Config1.KEY_absent1_cnt);
            String holidays_cnt = collegeData.getString(Config1.KEY_holidays_cnt);

           /* fail.setText("Present : "+presnt_cnt);
            pass.setText("Absent:"+absent1_cnt);
            absent1.setText("Holidays:"+holidays_cnt);*/


            float pr_cnt = Float.parseFloat(presnt_cnt);
            float ab_cnt = Float.parseFloat(absent1_cnt);
            float h_cnt = Float.parseFloat(holidays_cnt);

            ArrayList<BarEntry>barEntries=new ArrayList<>();
            barEntries.add(new BarEntry(1,h_cnt));
            barEntries.add(new BarEntry(2,ab_cnt));
            barEntries.add(new BarEntry(3,pr_cnt));
            BarDataSet barDataSet=new BarDataSet(barEntries,"");
            ArrayList<Integer> colors = new ArrayList<Integer>();

            // Added My Own colors
            for (int c : MY_COLORS)
                colors.add(c);

            barDataSet.setColors(colors);
            //barDataSet.setColors(ColorTemplate.COLORFUL_COLORS);
            BarData data1=new BarData(barDataSet);
            data1.setBarWidth(0.9f);
            barChart.setData(data1);

            getTestMarkCnt();
            //getSwitchuser();

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        switch (item.getItemId())
        {
            case R.id.notifications:
                Intent notifIntent = new Intent(getActivity(), NotificationListActivity.class);
                notifIntent.putExtra(NotificationListActivity.EXTRA_INQUIRY_ID, id1);
                startActivity(notifIntent);
                return true;
            case R.id.switch_user:
                popupView = LayoutInflater.from(getActivity()).inflate(R.layout.switchuser, null);
                popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
                listView=(RecyclerView)popupView.findViewById(R.id.recycle);

                GetDataAdapter1=new ArrayList<>();
                listView.setHasFixedSize(true);
                recyclerViewlayoutManager = new LinearLayoutManager(getActivity());
                listView.setLayoutManager(recyclerViewlayoutManager);


                ImageView close = (ImageView)popupView.findViewById(R.id.close1);


                getUser();
                close.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        popupWindow.dismiss();

                    }
                });

                return true;
            case R.id.about_insti:
                return true;

            case R.id.about_app:
                final Intent intent=new Intent(getActivity(), AboutApp.class);
                getActivity().startActivity(intent);
                return true;
            case R.id.logout:
                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                        getActivity());
                alertDialogBuilder.setMessage("Are you sure to Logout?");
                alertDialogBuilder
                        .setCancelable(false)
                        .setPositiveButton("Yes",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog,int id) {

                                        SharedPreferences sp=getActivity().getSharedPreferences("testapp",MODE_PRIVATE);
                                        SharedPreferences.Editor e=sp.edit();
                                        e.clear();
                                        e.commit();

                                        SharedPreferences preference1 = getActivity().getSharedPreferences("notification", MODE_PRIVATE);
                                        SharedPreferences.Editor editor = preference1.edit();

                                        editor.clear();
                                        editor.commit();
                                        final Intent intent1=new Intent(getActivity(),FirstPage.class);
                                        //startActivity(new Intent(getActivity(),FirstPage.class));
                                        getActivity().startActivity(intent1);
                                        //finish();   //finish current activity

                                    }
                                })
                        .setNegativeButton("No",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });


                AlertDialog alertDialog = alertDialogBuilder.create();
                alertDialog.show();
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

    private static void insertTokenToDatabase() {
        class SendPostReqAsyncTask extends AsyncTask<String, Void, String> {
            // private Dialog loadingDialog;

            @Override
            protected void onPreExecute() {
                super.onPreExecute();
                //  loadingDialog = ProgressDialog.show(MainActivity.this, "Please wait", "Loading...");
            }

            @Override
            protected String doInBackground(String... params) {

                final String token = SharedPrefManager.getInstance(context).getDeviceToken();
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


    private void getUser()
    {
        GetDataAdapter1.clear();

        String url = "https://sudhirclasses.tejitsolutions.com/webservices/UserList.php?no="+id1;
        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                showUser(response);
                popupWindow.showAsDropDown(popupView, 0, 0);
                //  loadingDialog.dismiss();
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        //  Toast.makeText(Fees.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getContext());
        requestQueue.add(stringRequest);
    }

    private void showUser(String response){

        GetDataAdapter1.clear();
        try
        {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config1.JSON_ARRAY);
            for(int i=0;i<result.length();i++){
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                String inquiry_id = collegeData.getString(Config1.KEY_inquiry_id);
                String last_name = collegeData.getString(Config1.KEY_NAME);
                String username = collegeData.getString(Config1.KEY_username);

                GetDataAdapter2.setInq_id(inquiry_id);
                GetDataAdapter2.setName(last_name);
                GetDataAdapter2.setUsername(username);

                GetDataAdapter1.add(GetDataAdapter2);
            }
            adapter = new UserAdapter(GetDataAdapter1,getActivity());
            listView.setAdapter(adapter);
            adapter.notifyDataSetChanged();
            //popupWindow.showAsDropDown(popupView, 0, 0);
        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }
    }

    public static void closePopup(String username)
    {
        popupWindow.dismiss();
        getData(username);
    }
}