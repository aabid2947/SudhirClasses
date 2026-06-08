package com.tejgroups.SudhirClasses.Views;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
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

public class Fees extends AppCompatActivity {

    String date[]={"2/2/2018","5/3/2018"};
    String total[]={"2000","500"};
    String paid[]={"1500","500"};
    String discount[]={"0","0"};
    String rem[]={"1500","0"};
    String i;
    String number,date_fees,paid_amt,rem_amount,total_amt, discount1;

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
    TableLayout t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fees);
        getSupportActionBar().setTitle("   Fees");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        t1=(TableLayout)findViewById(R.id.table);

        db = new DatabaseHelper(this);
        names = new ArrayList<>();

        Intent intent=getIntent();
        i=intent.getStringExtra("NO");

        ConnectivityManager cm = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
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
        registerReceiver(broadcastReceiver, new IntentFilter(DATA_SAVED_BROADCAST));
       /* addHeaders();
        isNetOn();
        getData();*/
    }

    private void loadNames() {
        names.clear();
        Cursor cursor = db.getNames();
        if (cursor.moveToFirst()) {
            do {
                View tableRow = LayoutInflater.from(this).inflate(R.layout.table_item,null,false);
                TextView date  = (TextView) tableRow.findViewById(R.id.date);
                TextView total_fee  = (TextView) tableRow.findViewById(R.id.total_fee);
                TextView discount  = (TextView) tableRow.findViewById(R.id.discount);
                TextView paid  = (TextView) tableRow.findViewById(R.id.paid);
                TextView remaining  = (TextView) tableRow.findViewById(R.id.remaining);

                date.setText(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_NAME)));
                total_fee.setText(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_STATUS)));
                discount.setText(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_STATUS)));
                paid.setText(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_STATUS)));
                remaining.setText(cursor.getInt(cursor.getColumnIndex(DatabaseHelper.COLUMN_STATUS)));

                t1.addView(tableRow);
            } while (cursor.moveToNext());
        }
    }
    private void saveNameToLocalStorage(String date_fees, String total_amt,String discount1, String paid_amt, String rem,  int status) {
        db.addFees(date_fees,total_amt,discount1,paid_amt,rem, status);
        //refreshList();
    }

    public void addHeaders()
    {
        TableLayout t1=(TableLayout)findViewById(R.id.table);
        TableRow tr=new TableRow(this);
        tr.setLayoutParams(getLayoutParams());
        tr.addView(getTextView(0,"Date", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Total Fee", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Discount", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Paid", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        tr.addView(getTextView(0,"Remaining", Color.WHITE, Typeface.BOLD,Color.parseColor("#424242")));
        t1.addView(tr,getTblLayoutParams());
    }

    public void addData()
    {
        int numDate=date.length;
        TableLayout t1=(TableLayout)findViewById(R.id.table);
        for(int i=0;i<numDate;i++)
        {
            TableRow tr=new TableRow(this);
            tr.setLayoutParams(getLayoutParams());
            tr.addView(getTextView(i+1,date[i], Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));
            tr.addView(getTextView(i+numDate,total[i], Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));
            tr.addView(getTextView(i+numDate,discount[i], Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));
            tr.addView(getTextView(i+numDate,paid[i], Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));
            tr.addView(getTextView(i+numDate,rem[i], Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));

            t1.addView(tr,getTblLayoutParams());
        }
    }

    private TextView getTextView(int id, String title,int color, int typeface, int bgcolor)
    {
        TextView tv=new TextView(this);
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

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case android.R.id.home:
                onBackPressed();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    private void getData() {
        if (i.equals(""))
        {
            Toast.makeText(getApplicationContext(), "Please enter an id", Toast.LENGTH_LONG).show();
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

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON(String response){

        db.DeleteNames();
        int total=0,rem;

        try
        {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config_Fees.JSON_ARRAY_FEES);
            TableLayout t1=(TableLayout)findViewById(R.id.table);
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


              /*  TableRow tr=new TableRow(this);
                tr.setLayoutParams(getLayoutParams());
                tr.addView(getTextView(i+1,date_fees, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));
                tr.addView(getTextView(i+result.length(),total_amt, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));
                tr.addView(getTextView(i+result.length(),discount1, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));
                tr.addView(getTextView(i+result.length(),paid_amt, Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));
                tr.addView(getTextView(i+result.length(), String.valueOf(rem), Color.BLACK, Typeface.NORMAL, ContextCompat.getColor(this,R.color.gray)));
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
            Toast.makeText(getApplicationContext(), " Sorry! You are not Connect with Internet", Toast.LENGTH_LONG).show();
            return false;
        }
        return false;
    }

}
