package com.tejgroups.SudhirClasses.Fragments;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

import com.tejgroups.SudhirClasses.Pojo.config_next_installments;
import com.tejgroups.SudhirClasses.R;


public class FutureInstallments extends Fragment {
    String i;
    String number,date_fees,paid_amt,rem_amount,total_amt, discount1;
    TableLayout t1;
    public FutureInstallments() {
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
        View view= inflater.inflate(R.layout.fragment_future_installments, container, false);
        t1=(TableLayout)view.findViewById(R.id.table);

        Intent intent = getActivity().getIntent();
        i = intent.getStringExtra("NO");

        addHeaders();
        isNetOn();
        getData();
        return view;
    }

    public void addHeaders()
    {

        TableRow tr=new TableRow(getActivity());
        tr.setLayoutParams(getLayoutParams());

        tr.addView(getTextView(0,"Date", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Paid", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Remaining", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        t1.addView(tr,getTblLayoutParams());
    }

    private TextView getTextView(int id, String title, int color, int typeface, int bgcolor)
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

        String url = config_next_installments.DATA_URL_FEES+i;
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

        int total=0,rem;

        try
        {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_next_installments.JSON_ARRAY_FEES);

            for(int i=0;i<result.length();i++){

                JSONObject collegeData = result.getJSONObject(i);
                date_fees = collegeData.getString(config_next_installments.KEY_DATE_FEES);//getting fees paid date
                paid_amt = collegeData.getString(config_next_installments.KEY_PAID_AMT_FEES);//getting paid amount
                rem_amount = collegeData.getString(config_next_installments.KEY_REM_AMT_FEES);//getting remaining amount

                TableRow tr=new TableRow(getActivity());
                tr.setLayoutParams(getLayoutParams());
                tr.addView(getTextView(i+1,date_fees, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.gray)));
                tr.addView(getTextView(i+result.length(),paid_amt, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.gray)));
                tr.addView(getTextView(i+result.length(),rem_amount, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(getActivity(),R.color.gray)));
                t1.addView(tr,getTblLayoutParams());

            }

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
