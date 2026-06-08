package com.tejgroups.SudhirClasses.StaffModule;

import android.Manifest;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.Fragment;
import android.support.v7.app.AlertDialog;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.tejgroups.SudhirClasses.Adapters.StaffHomeAdapter;
import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.pojo.Config1;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_board;
import com.tejgroups.SudhirClasses.Views.AboutApp;
import com.tejgroups.SudhirClasses.Views.FirstPage;

import static android.content.Context.MODE_PRIVATE;

public class StaffMain extends Fragment implements Toolbar.OnMenuItemClickListener {
    GridView gridView;

    int icons[] = {R.drawable.atten,R.drawable.atten, R.drawable.subject1, R.drawable.timetable, R.drawable.exam,R.drawable.homework, R.drawable.download1};

    String names[] = {"Attendance","Student Attendance", "Subjects", "Time Table", "Test Schedule","Homework", "Call Support"};
    ImageView imageView;
    TextView txt_name;

    String contact;
    Toolbar toolbar;
    String a1,value_username,id1,name,photo,designation,mobile,gender,doj;

    public StaffMain() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_staff_main, container, false);

        imageView = (ImageView) view.findViewById(R.id.imageview_profile);
        txt_name = (TextView) view.findViewById(R.id.name);

        toolbar=(Toolbar)view.findViewById(R.id.toolbar);
        toolbar.inflateMenu(R.menu.menus);
        toolbar.setOnMenuItemClickListener(this);

        SharedPreferences pref2 = getActivity().getSharedPreferences("testapp", MODE_PRIVATE);
        a1 = pref2.getString("username", null);
        Log.e("aaaak", a1);//getting username from shared pref which is stored in login activity
        value_username = a1;

        getProfile();

        StaffHomeAdapter adapter = new StaffHomeAdapter(getActivity(), names, icons);
        gridView = (GridView) view.findViewById(R.id.grid_view);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (names[position].equals("Subjects")) {
                    Intent intent =new Intent(getActivity(),StaffSubjects.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                } else if (names[position].equals("Time Table")) {
                    Intent intent = new Intent(getActivity(), StaffTimetable.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                } else if (names[position].equals("Test Schedule")) {
                    Intent intent = new Intent(getActivity(), TestTimetable.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                }else if (names[position].equals("Student Attendance")) {
                    Intent intent = new Intent(getActivity(), StaffAtendance.class);
                    intent.putExtra("NO",id1);
                    startActivity(intent);
                }else if (names[position].equals("Attendance")) {
                    Intent intent = new Intent(getActivity(), Attendance.class);
                    intent.putExtra("NO", id1);
                    startActivity(intent);
                }else if (names[position].equals("Homework")) {
                    Intent intent = new Intent(getActivity(), DisplayHomework.class);
                    intent.putExtra("NO", id1);
                    startActivity(intent);
                }
                else if (names[position].equals("Call Support")) {
                    getData();
                }
                else if (names[position].equals("Fees")) {

                }
            }
        });
        isNetOn();

        return view;
    }
    private boolean isNetOn() {
        // get Connectivity Manager object to check connection
        ConnectivityManager connec =
                (ConnectivityManager) getActivity().getSystemService(getContext().CONNECTIVITY_SERVICE);

        // Check for network connections
        if (connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTED ||
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTED) {
            // getData();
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

    private void getData() {
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_board.URL_BOARD+"load_condition=contact_no&&staff_id=1";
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

        RequestQueue requestQueue = Volley.newRequestQueue(getContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON(String response) {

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
    public void getProfile() {
        //loading = ProgressDialog.show(this, "Please wait...", "Fetching...", false, false);

        String url = Config1.URL + value_username;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //      loading.dismiss();
                // String data=response.substring(3);
                showJSON1(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getContext(), "No Internet", Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getActivity());
        requestQueue.add(stringRequest);
    }

    public void showJSON1(String response) {

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config1.JSON_ARRAY);
            JSONObject collegeData = result.getJSONObject(0);
            id1 = collegeData.getString(Config1.KEY_RID);
            name = collegeData.getString(Config1.KEY_NAME);
            designation = collegeData.getString(Config1.KEY_DESIGNATION);
            mobile = collegeData.getString(Config1.KEY_MOBILE);
            gender = collegeData.getString(Config1.KEY_GENDER);
            doj = collegeData.getString(Config1.KEY_DOJ);
            photo=collegeData.getString(Config1.KEY_IMAGE);

            txt_name.setText(name);

            String src="https://sudhirclasses.tejitsolutions.com/uploads/staff_profile/"+ photo;

            Glide.with(this).load(src).into(imageView);

        } catch (JSONException e) {
            e.printStackTrace();
        }catch (Exception e)
        {

        }
    }


    @Override
    public boolean onMenuItemClick(MenuItem item) {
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
                Intent intent=new Intent(getActivity(), AboutApp.class);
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

                                        startActivity(new Intent(getActivity(),FirstPage.class));
                                        getActivity().finish();   //finish current activity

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
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
