package com.tejgroups.SudhirClasses.StaffModule;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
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

import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_board;
import com.tejgroups.SudhirClasses.R;

public class StaffAtendance extends AppCompatActivity {

    Spinner spinner1,spinner2,spinner3,spinner4,spinner5;
    ImageView go;
    String board_name,board_id,class_id,medium_id,batch_id,subject_id,id1,id2,id3,id4,id5;
    List<String> list1=new ArrayList<String>();
    List<String> list11=new ArrayList<String>();

    List<String> list2=new ArrayList<String>();
    List<String> list21=new ArrayList<String>();

    List<String> list3=new ArrayList<String>();
    List<String> list31=new ArrayList<String>();

    List<String> list4=new ArrayList<String>();
    List<String> list41=new ArrayList<String>();

    List<String> list5=new ArrayList<String>();
    List<String> list51=new ArrayList<String>();
    String id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_atendance);

        getSupportActionBar().setTitle("  Attendance");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        Intent intent=getIntent();
        id=intent.getStringExtra("NO");

        spinner1=(Spinner)findViewById(R.id.spinner1);
        spinner2=(Spinner)findViewById(R.id.spinner2);
        spinner3=(Spinner)findViewById(R.id.spinner3);
        spinner4=(Spinner)findViewById(R.id.spinner4);
        spinner5=(Spinner)findViewById(R.id.spinner5);
        go=(ImageView)findViewById(R.id.go_btn);

        list1.add("Select Board");
        list11.add("0");

        list2.add("Select Medium");
        list21.add("0");

        list3.add("Select Class");
        list31.add("0");

        list4.add("Select Batch");
        list41.add("0");

        list5.add("Select Subject");
        list51.add("0");

        getData();

        go.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!id1.equals("0") && !id2.equals("0") && !id3.equals("0") && !id4.equals("0") && !id5.equals("0")) {
                    Intent intent = new Intent(getApplicationContext(), AddAttendance.class);
                    intent.putExtra("batch_id",id4);
                    intent.putExtra("subject_id",id5);
                    intent.putExtra("NO",id);
                    startActivity(intent);
                }else {
                    Toast.makeText(getApplicationContext(),"Please Select all feilds..",Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void getData() {
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_board.URL_BOARD+"load_condition=load_board&&staff_id="+id;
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

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON(String response) {

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_board.JSON_ARRAY_BOARD);
            for (int i = 0; i < result.length(); i++) {
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                board_name = collegeData.getString(config_board.KEY_NAME);
                board_id=collegeData.getString(config_board.KEY_ID);

                list1.add(board_name);
                list11.add(board_id);


                ArrayAdapter<String> adapter1=new ArrayAdapter<String>(this,android.R.layout.simple_spinner_item,list1);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner1.setAdapter(adapter1);


            }
            spinner1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    id1=list11.get(position);
                    getData1();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void getData1() {
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_board.URL_BOARD+"load_condition=load_medium&&staff_id="+id+"&&board_id="+id1;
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

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON1(String response) {

        list2.clear();
        list21.clear();

        list2.add("Select Medium");
        list21.add("0");

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_board.JSON_ARRAY_BOARD);
            for (int i = 0; i < result.length(); i++) {
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                board_name = collegeData.getString(config_board.KEY_NAME1);
                board_id=collegeData.getString(config_board.KEY_ID1);

                list2.add(board_name);
                list21.add(board_id);

                ArrayAdapter<String> adapter1=new ArrayAdapter<String>(this,android.R.layout.simple_spinner_item,list2);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner2.setAdapter(adapter1);

            }
            spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    id2=list21.get(position);
                    getData2();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void getData2() {
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_board.URL_BOARD+"load_condition=load_class&&staff_id="+id+"&&medium_id="+id2;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //  loading.dismiss();
                showJSON2(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //      Toast.makeText(Subject.this,error.getMessage().toString(), Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON2(String response) {

        list3.clear();
        list31.clear();

        list3.add("Select Class");
        list31.add("0");

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_board.JSON_ARRAY_BOARD);
            for (int i = 0; i < result.length(); i++) {
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                board_name = collegeData.getString(config_board.KEY_NAME2);
                board_id=collegeData.getString(config_board.KEY_ID2);

                list3.add(board_name);
                list31.add(board_id);

                ArrayAdapter<String> adapter1=new ArrayAdapter<String>(this,android.R.layout.simple_spinner_item,list3);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner3.setAdapter(adapter1);

            }
            spinner3.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    id3=list31.get(position);
                    getData3();
                    getData4();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    private void getData3() {
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_board.URL_BOARD+"load_condition=load_batch&&staff_id="+id+"&&class_id="+id3;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //  loading.dismiss();
                showJSON3(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //      Toast.makeText(Subject.this,error.getMessage().toString(), Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON3(String response) {

        list4.clear();
        list41.clear();

        list4.add("Select Batch");
        list41.add("0");

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_board.JSON_ARRAY_BOARD);
            for (int i = 0; i < result.length(); i++) {
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                board_name = collegeData.getString(config_board.KEY_NAME4);
                board_id=collegeData.getString(config_board.KEY_ID4);

                list4.add(board_name);
                list41.add(board_id);

                ArrayAdapter<String> adapter1=new ArrayAdapter<String>(this,android.R.layout.simple_spinner_item,list4);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner4.setAdapter(adapter1);
            }
            spinner4.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    id4=list41.get(position);
                   // getData4();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void getData4() {
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_board.URL_BOARD+"load_condition=load_subject&&staff_id="+id+"&&class_id="+id3;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //  loading.dismiss();
                showJSON4(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //      Toast.makeText(Subject.this,error.getMessage().toString(), Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }

    private void showJSON4(String response) {

        list5.clear();
        list51.clear();

        list5.add("Select Subject");
        list51.add("0");

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_board.JSON_ARRAY_BOARD);
            for (int i = 0; i < result.length(); i++) {
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                board_name = collegeData.getString(config_board.KEY_NAME3);
                board_id=collegeData.getString(config_board.KEY_ID3);

                list5.add(board_name);
                list51.add(board_id);

                ArrayAdapter<String> adapter1=new ArrayAdapter<String>(this,android.R.layout.simple_spinner_item,list5);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner5.setAdapter(adapter1);

            }
            spinner5.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    id5=list51.get(position);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
        }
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

}
