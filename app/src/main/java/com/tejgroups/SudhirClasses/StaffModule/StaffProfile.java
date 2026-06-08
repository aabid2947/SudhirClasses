package com.tejgroups.SudhirClasses.StaffModule;

import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

import com.tejgroups.SudhirClasses.Pojo.Config1;
import com.tejgroups.SudhirClasses.R;

import static android.content.Context.MODE_PRIVATE;


public class StaffProfile extends Fragment {
    public String value_username;
    String name = "";
    String gender = "";
    String DOB = "";
    String cno1 = "";
    String board = "";
    String medium = "";
    String class_name = "";
    String no = "";
    String id = "";
    String photo="";
    String a1;
    ImageView imageView;
    TextView txt_name,txt_no,txt_id,txt_gender,txt_bday;

    public StaffProfile() {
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
        View view= inflater.inflate(R.layout.fragment_staff_profile, container, false);
        imageView=(ImageView)view.findViewById(R.id.profile);
        txt_name=(TextView)view.findViewById(R.id.s_name);
        txt_no=(TextView)view.findViewById(R.id.s_no);
        txt_id=(TextView)view.findViewById(R.id.s_id);
        txt_gender=(TextView)view.findViewById(R.id.s_gender);
        txt_bday=(TextView)view.findViewById(R.id.s_bday);

        // imageView.setImageResource(R.drawable.logo);
        SharedPreferences pref2 = getActivity().getSharedPreferences("testapp", MODE_PRIVATE);
        a1 = pref2.getString("username", null);
        Log.e("aaaak", a1);//getting username from shared pref which is stored in login activity
        value_username = a1;
        isNetOn();
        return view;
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
                //  String data=response.substring(3);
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

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config1.JSON_ARRAY);
            JSONObject collegeData = result.getJSONObject(0);
            no = collegeData.getString(Config1.KEY_RNO);
            id = collegeData.getString(Config1.KEY_RID);
            name = collegeData.getString(Config1.KEY_NAME);
            gender = collegeData.getString(Config1.KEY_ADDRESS);
            DOB = collegeData.getString(Config1.KEY_VC);
            cno1 = collegeData.getString(Config1.KEY_cno);
            board = collegeData.getString(Config1.KEY_BOARD);
            medium = collegeData.getString(Config1.KEY_MEDIUM);
            class_name = collegeData.getString(Config1.KEY_CLASS);
            photo=collegeData.getString(Config1.KEY_PHOTO);

            txt_name.setText(name);
            txt_id.setText(no);
            txt_no.setText(cno1);
            txt_bday.setText(DOB);
            txt_gender.setText(gender);

            String src="https://sudhirclasses.tejitsolutions.com/uploads/"+ photo;

            Glide.with(this).load(src).into(imageView);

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

}
