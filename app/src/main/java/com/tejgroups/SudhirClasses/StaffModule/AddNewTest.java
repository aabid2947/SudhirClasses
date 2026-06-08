package com.tejgroups.SudhirClasses.StaffModule;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.support.annotation.NonNull;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.CardView;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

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

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_board;
import com.tejgroups.SudhirClasses.R;

public class AddNewTest extends AppCompatActivity {

    ImageView calender_icon;

    String date,board,medium,s_class,batch,subject,max_marks,cutt_off,entered_by,sub,ch_no,desc,board_name,board_id;

    EditText edtdate,edtmaxmarks, edtcutoff, edtenteredby,  edtsubject,  edtchno,edtdesc;

    Spinner edtboard,edtmedium,edtclass,edtbatch,edtsub;

    Button submit,reset;
    String test_id;

    String id;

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

    Calendar calendar;
    private int myear,mmonth,mday;
    static final int DATE_DIALOG_ID=999;
    CardView rl1,rl2;

    //storage permission cod
    private static final int STORAGE_PERMISSION_CODE = 123;

    double marks;
    int total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_new_test);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("  New Test");

        Intent intent=getIntent();
        id=intent.getStringExtra("NO");

        edtdate=(EditText)findViewById(R.id.date);
        edtmaxmarks=(EditText)findViewById(R.id.max_marks);
        edtcutoff=(EditText)findViewById(R.id.cut_off);
        edtboard=(Spinner)findViewById(R.id.board);
        edtmedium=(Spinner)findViewById(R.id.medium);
        edtclass=(Spinner)findViewById(R.id.class1);
        edtbatch=(Spinner)findViewById(R.id.batch);
        edtsub=(Spinner)findViewById(R.id.subject);
        edtenteredby=(EditText)findViewById(R.id.entered_by);
        edtsubject=(EditText)findViewById(R.id.sub);
        edtchno=(EditText)findViewById(R.id.ch_no);
        edtdesc=(EditText)findViewById(R.id.desc);

        calender_icon=(ImageView)findViewById(R.id.calender);
        rl1=(CardView) findViewById(R.id.rl1);

        submit=(Button)findViewById(R.id.submit);
        reset=(Button)findViewById(R.id.reset);

        getData();

        edtcutoff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                max_marks=edtmaxmarks.getText().toString();
                marks=Integer.parseInt(max_marks)* 0.35;
                cutt_off=String.valueOf(marks);
            }
        });


        calendar=Calendar.getInstance();
        final DatePickerDialog.OnDateSetListener date1=new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                calendar.set(Calendar.YEAR,year);
                calendar.set(Calendar.MONTH,month);
                calendar.set(Calendar.DAY_OF_MONTH,dayOfMonth);
                updateLabel();
            }
        };

        final DatePickerDialog.OnDateSetListener datePicker=new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

                Calendar calendar1=Calendar.getInstance();

                calendar1.set(Calendar.YEAR,year);
                calendar1.set(Calendar.MONTH,month);
                calendar1.set(Calendar.DAY_OF_MONTH,dayOfMonth);

                String format="yyyy/MM/dd";
                SimpleDateFormat sdf=new SimpleDateFormat(format, Locale.getDefault());

                edtdate.setText(sdf.format(calendar1.getTime()));
            }
        };

        edtdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(final View v) {
                // new DatePickerDialog(getActivity(),datePicker,calendar.get(Calendar.YEAR),calendar.get(Calendar.MONTH),calendar.get(Calendar.DAY_OF_MONTH))

                Calendar calendar1=Calendar.getInstance();
                myear=calendar1.get(Calendar.YEAR);
                mmonth=calendar1.get(Calendar.MONTH);
                mday=calendar1.get(Calendar.DAY_OF_MONTH);

                new DatePickerDialog(AddNewTest.this,datePicker,myear,mmonth,mday)
                {
                    @Override
                    public void onDateChanged(@NonNull DatePicker view, int year, int month, int dayOfMonth) {
                        if(year<myear)
                        {
                            view.updateDate(myear,mmonth,mday);
                        }
                        if(month<mmonth && year==myear)
                        {
                            view.updateDate(myear,mmonth,mday);
                        }
                        if(dayOfMonth<mday && month==mmonth && year==myear)
                        {
                            view.updateDate(myear,mmonth,mday);
                        }
                    }
                }.show();
            }

        });




        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                getTestNo();
                date=edtdate.getText().toString();
                max_marks=edtmaxmarks.getText().toString();
                cutt_off=edtcutoff.getText().toString();
                entered_by=edtenteredby.getText().toString();
                subject=edtsubject.getText().toString();
                ch_no=edtchno.getText().toString();
                desc=edtdesc.getText().toString();

                if(date.equals(""))
                {
                    edtdate.requestFocus();
                    edtdate.setError("Please Enter Date");
                }
                else if(max_marks.equals(""))
                {
                    edtmaxmarks.requestFocus();
                    edtmaxmarks.setError("Please Enter Max Marks");
                }

                else if(edtboard.getSelectedItemId()==0)
                {
                    Toast.makeText(getApplicationContext(),"Please select Board",Toast.LENGTH_SHORT).show();
                }
                else if(edtmedium.getSelectedItemId()==0)
                {
                    Toast.makeText(getApplicationContext(),"Please select Medium",Toast.LENGTH_SHORT).show();
                }
                else if(edtclass.getSelectedItemId()==0)
                {
                    Toast.makeText(getApplicationContext(),"Please select Class",Toast.LENGTH_SHORT).show();
                }
                else if(edtbatch.getSelectedItemId()==0)
                {
                    Toast.makeText(getApplicationContext(),"Please select Batch",Toast.LENGTH_SHORT).show();
                }
                else if(edtsub.getSelectedItemId()==0)
                {
                    Toast.makeText(getApplicationContext(),"Please select Subject",Toast.LENGTH_SHORT).show();
                }

                else {

                    insertQuestionToDatabase(date, board, medium, s_class,batch,sub, max_marks, cutt_off,entered_by,subject,ch_no,desc,test_id);
                }
            }
        });

        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                edtdate.setText("");
                edtdate.requestFocus();
                edtmaxmarks.setText("");
                edtcutoff.setText("");
                edtsubject.setText("");
                edtenteredby.setText("");
                edtchno.setText("");
                edtdesc.setText("");
                edtboard.setSelection(0);
                edtmedium.setSelection(0);
                edtclass.setSelection(0);
                edtbatch.setSelection(0);
                edtsub.setSelection(0);
            }
        });

    }


    private void updateLabel(){
        String format="dd/MM/yyyy";
        SimpleDateFormat sdf=new SimpleDateFormat(format, Locale.getDefault());

        edtdate.setText(sdf.format(calendar.getTime()));
    }

    private void insertQuestionToDatabase(final String date1,final String board,final String medium,final String class1,final String batch,final String sub,final String max_marks,final String cutt_off,final String entered_by,final String subject, final String ch_no,final String desc, final String test_id) {

        class SendPostReqAsyncTask extends AsyncTask<String, Void, String> {
            @Override
            protected String doInBackground(String... params) {

                InputStream is = null;
                String result = null;

                List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();

                nameValuePairs.add(new BasicNameValuePair("test_date", date1));
                nameValuePairs.add(new BasicNameValuePair("branch_id", "1"));
                nameValuePairs.add(new BasicNameValuePair("board_id", board));
                nameValuePairs.add(new BasicNameValuePair("medium_id", medium));
                nameValuePairs.add(new BasicNameValuePair("class_id", class1));
                nameValuePairs.add(new BasicNameValuePair("batch_id", batch));
                nameValuePairs.add(new BasicNameValuePair("subject_id", sub));
                nameValuePairs.add(new BasicNameValuePair("max_marks", max_marks));
                nameValuePairs.add(new BasicNameValuePair("cut_of_marks", cutt_off));
                nameValuePairs.add(new BasicNameValuePair("entered_by", entered_by));
                nameValuePairs.add(new BasicNameValuePair("subject_name", subject));
                nameValuePairs.add(new BasicNameValuePair("chapter_number", ch_no));
                nameValuePairs.add(new BasicNameValuePair("chapter_description", desc));
                nameValuePairs.add(new BasicNameValuePair("test_id_val", test_id));

                try {
                    HttpClient httpClient = new DefaultHttpClient();

                    HttpPost httpPost = new HttpPost("https://sudhirclasses.tejitsolutions.com/webservices-staff/Add-New-Test.php?");

                    httpPost.setEntity(new UrlEncodedFormEntity(nameValuePairs));

                    HttpResponse httpResponse = httpClient.execute(httpPost);

                    HttpEntity httpEntity = httpResponse.getEntity();
                    //   recyclerViewadapter.notifyDataSetChanged();


                    is = httpEntity.getContent();


                    BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"), 8);
                    StringBuilder sb = new StringBuilder();

                    String line = null;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line + "\n");
                    }
                    result = sb.toString();
                } catch (ClientProtocolException e) {
                    e.printStackTrace();
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return result;
            }

            @Override
            protected void onPostExecute(String result) {

                super.onPostExecute(result);
                String resp=result.trim();

                Toast.makeText(getApplicationContext(),resp,Toast.LENGTH_LONG).show();

                edtdate.setText("");
                edtdate.requestFocus();
                edtmaxmarks.setText("");
                edtcutoff.setText("");
                edtsubject.setText("");
                edtenteredby.setText("");
                edtchno.setText("");
                edtdesc.setText("");
                edtboard.setSelection(0);
                edtmedium.setSelection(0);
                edtclass.setSelection(0);
                edtbatch.setSelection(0);
                edtsub.setSelection(0);
            }
        }

        SendPostReqAsyncTask sendPostReqAsyncTask = new SendPostReqAsyncTask();

        sendPostReqAsyncTask.execute( date1, board, medium, class1,batch,sub, max_marks, cutt_off,entered_by,subject,ch_no,test_id);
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

        list1.add("Select Board");
        list11.add("0");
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
                edtboard.setAdapter(adapter1);

            }
            edtboard.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    board=list11.get(position);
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

        String url = config_board.URL_BOARD+"load_condition=load_medium&&staff_id="+id+"&&board_id="+board;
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
                edtmedium.setAdapter(adapter1);

            }
            edtmedium.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    medium=list21.get(position);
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

        String url = config_board.URL_BOARD+"load_condition=load_class&&staff_id="+id+"&&medium_id="+medium;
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
                edtclass.setAdapter(adapter1);

            }
            edtclass.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    s_class=list31.get(position);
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

        String url = config_board.URL_BOARD+"load_condition=load_batch&&staff_id="+id+ "&&class_id="+s_class;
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
                edtbatch.setAdapter(adapter1);
            }
            edtbatch.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    batch=list41.get(position);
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

        String url = config_board.URL_BOARD+"load_condition=load_subject&&staff_id="+id+"&&class_id="+s_class;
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
                edtsub.setAdapter(adapter1);

            }
            edtsub.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    sub=list51.get(position);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }



    private void getTestNo() {
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = config_board.URL_BOARD+"load_condition=load_test_number&&staff_id="+id+ "&&board_test="+board+"&&medium_test="+medium+"&&class_test="+s_class;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //  loading.dismiss();
                showTest(response);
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

    private void showTest(String response) {

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_board.JSON_ARRAY_BOARD);
            for (int i = 0; i < result.length(); i++) {
                GetDataAdapter GetDataAdapter2 = new GetDataAdapter();

                JSONObject collegeData = result.getJSONObject(i);
                test_id = collegeData.getString(config_board.KEY_TEST_NO);
            }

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
