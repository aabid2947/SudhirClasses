package com.tejgroups.SudhirClasses.Fragments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.tejgroups.SudhirClasses.Adapters.HomeworkHistoryAdapter;
import com.tejgroups.SudhirClasses.DatabaseHelper;
import com.tejgroups.SudhirClasses.Name;
import com.tejgroups.SudhirClasses.Pojo.config_homework_history;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.model_qPaper;


public class HomeworkRemark extends Fragment {
    private static String value_userid;
    Context context;
    ProgressBar progressBar;
    ArrayList<HashMap<String, String>> agreement_List;
    public String a1;
    public static final int DIALOG_DOWNLOAD_PROGRESS = 0;
    String p_name,agree_no,agree_date,agree_file;
    List<model_qPaper> GetDataAdapter1;
    RecyclerView recyclerView;
    RecyclerView.LayoutManager recyclerViewlayoutManager;
    RecyclerView.Adapter recyclerViewadapter;
    HomeworkHistoryAdapter agreeAdapter;
    String u_id;
    String id,name,desc,status,remark;
    int user_id;
    String i;

    private DatabaseHelper db;
    //View objects
    private ListView listViewNames;

    //List to store all the names
    private List<Name> names;

    //1 means data is synced and 0 means data is not synced
    public static final int NAME_SYNCED_WITH_SERVER = 1;
    public static final int NAME_NOT_SYNCED_WITH_SERVER = 0;

    //a broadcast to know weather the data is synced or not
    public static final String DATA_SAVED_BROADCAST = "net.simplifiedcoding.datasaved";

    //Broadcast receiver to know the sync status
    private BroadcastReceiver broadcastReceiver;

    public HomeworkRemark() {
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
        View view= inflater.inflate(R.layout.fragment_homework_remark, container, false);
        context=getContext();

        agreement_List = new ArrayList<HashMap<String, String>>();

        db = new DatabaseHelper(getActivity());
        names = new ArrayList<>();

        GetDataAdapter1=new ArrayList<>();

       // agreeAdapter=new HomeworkHistoryAdapter(GetDataAdapter1,getContext());

        recyclerView=(RecyclerView)view.findViewById(R.id.q_paper);
        recyclerView.setHasFixedSize(true);

        recyclerViewlayoutManager = new LinearLayoutManager(getContext());

        recyclerView.setLayoutManager(recyclerViewlayoutManager);
        Intent intent=getActivity().getIntent();
        i=intent.getStringExtra("NO");

//        recyclerView.setAdapter(agreeAdapter);

//       recyclerView.addItemDecoration(new DividerItemDecoration(this, LinearLayoutManager.VERTICAL));
      //  isNetOn();
        ConnectivityManager cm = (ConnectivityManager)getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {
            getDrawingData();
        }else {
            loadNames();
        }

        broadcastReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {

            }
        };

        //registering the broadcast receiver to update sync status
  //      getActivity().registerReceiver(broadcastReceiver, new IntentFilter(DATA_SAVED_BROADCAST));

        return view;
    }
    private void loadNames() {
        names.clear();
        Cursor cursor = db.getHomeworkRemark();
        if (cursor.moveToFirst()) {
            do {
                Name name = new Name(
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_HOMEWORK_REMARK1)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_HOMEWORK_REMARK2)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_HOMEWORK_REMARK3)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_HOMEWORK_REMARK4)),
                        cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_HOMEWORK_REMARK5)),
                        cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_STATUS))
                );
                names.add(name);
            } while (cursor.moveToNext());

           // recyclerViewadapter = new HomeworkHistoryAdapter(names, getContext());

            recyclerView.setAdapter(recyclerViewadapter);

            recyclerView.scrollToPosition(names.size() - 1);

            recyclerViewadapter.notifyDataSetChanged();
        }
    }
    private void saveNameToLocalStorage(String name,String file,String desc,String homework_status,String remark, int status) {
        db.addHomeworkRemark(name,file,desc,homework_status,remark, status);
        Name n = new Name(name, file,desc,homework_status,remark,"demo",status);
        names.add(n);
        //refreshList();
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
            getDrawingData();
            return true;

        } else if (
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.DISCONNECTED ||
                        connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.DISCONNECTED) {

            Toast.makeText(getContext(), " Sorry! You are not Connected with Internet", Toast.LENGTH_LONG).show();

            return false;
        }
        return false;
    }
    private void getDrawingData() {

        if (i.equals(""))
        {
            Toast.makeText(getContext(), "Please enter id", Toast.LENGTH_LONG).show();
            return;
        }
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_homework_history.DATA_URL_HOMEWORK_PAPER+i;
        Log.e("data_urllllll123",url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //      loading.dismiss();
                showJSON(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                    }
                });

        com.android.volley.RequestQueue requestQueue = Volley.newRequestQueue(getContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON(String response) {

        db.DeleteHomeworkRemark();
        try {

            JSONObject jsonObj = new JSONObject(response);
            JSONArray result = jsonObj.getJSONArray(config_homework_history.JSON_ARRAY_RESULT_QPAPER);
            for(int i=0;i<result.length();i++){

                model_qPaper GetDataAdapter2 = new model_qPaper();

                JSONObject collegeData = result.getJSONObject(i);
                id = collegeData.getString(config_homework_history.KEY_ID);
                name=collegeData.getString(config_homework_history.KEY__NAME);
                desc=collegeData.getString(config_homework_history.KEY_desc);
                status=collegeData.getString(config_homework_history.KEY_status);
                remark=collegeData.getString(config_homework_history.KEY_remark);

                saveNameToLocalStorage(name,id, desc,status,remark,NAME_SYNCED_WITH_SERVER);

                GetDataAdapter2.setName(name);
                GetDataAdapter2.setId(id);
                GetDataAdapter2.setDesc(desc);
                GetDataAdapter2.setStatus(status);
                GetDataAdapter2.setRemark(remark);

                GetDataAdapter1.add(GetDataAdapter2);

            }
            recyclerViewadapter = new HomeworkHistoryAdapter(GetDataAdapter1, getContext());

            recyclerView.setAdapter(recyclerViewadapter);

            recyclerView.scrollToPosition(names.size() - 1);

            recyclerViewadapter.notifyDataSetChanged();
           // loadNames();

            progressBar.setVisibility(View.GONE);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


}
