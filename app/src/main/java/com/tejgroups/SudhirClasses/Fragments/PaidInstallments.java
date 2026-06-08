package com.tejgroups.SudhirClasses.Fragments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import com.tejgroups.SudhirClasses.DatabaseHelper;
import com.tejgroups.SudhirClasses.Name;
import com.tejgroups.SudhirClasses.Pojo.Config_Fees;
import com.tejgroups.SudhirClasses.R;


public class PaidInstallments extends Fragment {

    Context context=getActivity();
    String i;
    String number,date_fees,paid_amt,rem_amount,total_amt, discount1;
    TableLayout t1;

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


    public PaidInstallments() {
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
        View view = inflater.inflate(R.layout.fragment_paid_installments, container, false);

        t1=(TableLayout)view.findViewById(R.id.table);

        db = new DatabaseHelper(getActivity());
        names = new ArrayList<>();

        Intent intent = getActivity().getIntent();
        i = intent.getStringExtra("NO");

       addHeaders();
       /* isNetOn();
        getData();*/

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
return view;
    }

    private void loadNames() {

        Cursor cursor = db.getFees();
        if (cursor.moveToFirst()) {
            do {
                TableRow tr=new TableRow(getActivity());
                tr.setLayoutParams(getLayoutParams());
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FEES1)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.light_red)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FEES2)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.light_red)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FEES3)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.light_red)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FEES4)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.light_red)));
                tr.addView(getTextView(cursor.getPosition(),cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_FEES5)), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.light_red)));

                t1.addView(tr,getTblLayoutParams());

            } while (cursor.moveToNext());
        }

        //nameAdapter = new NameAdapter(this, R.layout.names, names);
        //listViewNames.setAdapter(nameAdapter);
    }

    private void saveNameToLocalStorage(String date_fees, String total_amt,String discount1, String paid_amt, String rem,  int status) {
        db.addFees(date_fees,total_amt,discount1,paid_amt,rem, status);
        //refreshList();
    }


    public void addHeaders()
    {

        TableRow tr=new TableRow(getActivity());
        tr.setLayoutParams(getLayoutParams());

        tr.addView(getTextView(0,"Date", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Total Fee", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Discount", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Paid", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Remaining", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        t1.addView(tr,getTblLayoutParams());
    }

    private TextView getTextView(int id, String title,int color, int typeface, int bgcolor)
    {
        TextView tv=new TextView(getActivity());
        tv.setId(id);
        tv.setText(title.toUpperCase());
        tv.setTextColor(color);
        tv.setPadding(30,30,30,30);
        tv.setTypeface(Typeface.DEFAULT,typeface);
        tv.setBackgroundColor(bgcolor);
        tv.setLayoutParams(getLayoutParams());
        return tv;
    }

    private TableRow.LayoutParams getLayoutParams()
    {
        TableRow.LayoutParams params=new TableRow.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.setMargins(2,0,0,2);
        return params;
    }

    private TableLayout.LayoutParams getTblLayoutParams()
    {
        return  new TableLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private void getData() {
        if (i.equals(""))
        {
            Toast.makeText(getContext(), "Please enter an id", Toast.LENGTH_LONG).show();
            return;
        }
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = Config_Fees.DATA_URL_FEES+i;
        Log.e("data",url);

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
                        //  Toast.makeText(Fees.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON(String response){

        db.DeleteFees();

        int total=0,rem;

        try
        {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config_Fees.JSON_ARRAY_FEES);

            for(int i=0;i<result.length();i++){

                JSONObject collegeData = result.getJSONObject(i);
                date_fees = collegeData.getString(Config_Fees.KEY_DATE_FEES);//getting fees paid date
                paid_amt = collegeData.getString(Config_Fees.KEY_PAID_AMT_FEES);//getting paid amount
                rem_amount = collegeData.getString(Config_Fees.KEY_REM_AMT_FEES);//getting remaining amount
                total_amt = collegeData.getString(Config_Fees.KEY_TOTALAMT_FEES);//getting total amount
                discount1 = collegeData.getString(Config_Fees.KEY_DISCOUNT_FEES);//getting discount
                if(discount1.equals("")||discount1.equals("NaN"))
                {
                    discount1="0";
                }
                if(i==0)
                {
                    total=Integer.parseInt(total_amt);
                }
                rem=total-(Integer.parseInt(discount1)+Integer.parseInt(paid_amt));
                saveNameToLocalStorage(date_fees,total_amt,discount1,paid_amt,String.valueOf(rem), NAME_SYNCED_WITH_SERVER);

              /*  TableRow tr=new TableRow(getActivity());
                tr.setLayoutParams(getLayoutParams());
                tr.addView(getTextView(i+1,date_fees, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.gray)));
                tr.addView(getTextView(i+result.length(),total_amt, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.gray)));
                tr.addView(getTextView(i+result.length(),discount1, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.gray)));
                tr.addView(getTextView(i+result.length(),paid_amt, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.gray)));
                tr.addView(getTextView(i+result.length(), String.valueOf(rem), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.gray)));
                t1.addView(tr,getTblLayoutParams());
*/
                total=rem;
            }
            loadNames();
        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }
    }

    private boolean isNetOn() {
        ConnectivityManager c =
                (ConnectivityManager)getActivity().getSystemService(getContext().CONNECTIVITY_SERVICE);

        // Check for network connections
        if (c.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTED ||
                c.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTING ||
                c.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTING ||
                c.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTED) {
            return true;

        } else if (
                c.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.DISCONNECTED ||
                        c.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.DISCONNECTED) {
            Toast.makeText(getContext(), " Sorry! You are not Connect with Internet", Toast.LENGTH_LONG).show();
            return false;
        }
        return false;
    }

}
