package com.tejgroups.SudhirClasses.AdminModule;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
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
import java.util.ArrayList;
import java.util.List;

import com.tejgroups.SudhirClasses.MyUtility;
import com.tejgroups.SudhirClasses.R;

public class AdminLogin extends AppCompatActivity {
    String login_name;
    TextView textView;

    private EditText UserName;
    private EditText Password;
    Button sub;
    CheckBox ShowPwd;
    String username;
    String password;
    SharedPreferences preference;
    private MyUtility myUtility;
    Context context=this;
    LinearLayout linearLayout;
    String branch_id,branch_name,year_id,year_name;
    public static final String USER_NAME = "USERNAME";

    String url;

    List<String> list1=new ArrayList<String>();
    List<String> list11=new ArrayList<String>();

    List<String> list2=new ArrayList<String>();
    List<String> list21=new ArrayList<String>();

    Spinner spinner1,spinner2;
    String id1,id2,b_name,y_name;

    WebView webView;
    private WebSettings webSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_admin_login);
        Intent intent=getIntent();
        login_name=intent.getStringExtra("login");

        textView=(TextView)findViewById(R.id.txt_name);
        textView.setText(login_name+" Login");

        spinner1=(Spinner)findViewById(R.id.spinner1);
        spinner2=(Spinner)findViewById(R.id.spinner2);

        webView =(WebView)findViewById(R.id.webView);
        list1.add("Select Branch");
        list11.add("0");

        list2.add("Select Year");
        list21.add("0");

        linearLayout=(LinearLayout)findViewById(R.id.linearLayout);

        linearLayout.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                InputMethodManager imm=(InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(),0);
                return true;
            }
        });

        UserName = (EditText) findViewById(R.id.input_username);// edittext for entering username
        Password = (EditText) findViewById(R.id.password);// edittext for entering password
        sub = (Button) findViewById(R.id.login); // Button for login
        ShowPwd = (CheckBox) findViewById(R.id.ShowPwd); //Checkbox to show/hide password
        myUtility = MyUtility.getObj();

        getBranch();
        getYear();

        UserName.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {

                if ((keyEvent.getAction() == KeyEvent.ACTION_DOWN) &&
                        (i == KeyEvent.KEYCODE_ENTER)) {
                    // Perform action on Enter key press
                    UserName.clearFocus();
                    Password.requestFocus();
                    return true;
                }
                return false;
            }
        });
        Password.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if ((keyEvent.getAction() == KeyEvent.ACTION_DOWN) &&
                        (i == KeyEvent.KEYCODE_ENTER)) {
                    // Perform action on Enter key press
                    return true;
                }
                return false;
            }
        });

        ShowPwd.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {

                if (!isChecked) {
                    // show password
                    Password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    // hide password
                    Password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }

            }
        });
        isInternetOn();

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!isInternetOn()) {
                    Toast.makeText(AdminLogin.this, "No internet", Toast.LENGTH_SHORT).show();
                } else {


                    if (UserName.getText().toString().equals("") || Password.getText().toString().equals("")) {
                        Toast.makeText(getApplicationContext(), "Please Enter User Name and Password", Toast.LENGTH_SHORT).show();
                    } else {
                        username = UserName.getText().toString();
                        password = Password.getText().toString();
                        Log.e("Namez", username);
                        Log.e("Password", password);

                        login(username, password, id1,id2);
                    }
                }
            }
        });

        SharedPreferences preference = getApplicationContext().getSharedPreferences("login", MODE_PRIVATE);
        SharedPreferences.Editor editor = preference.edit();

        editor.putString("username", username);
        editor.putString("Password", password);
        editor.commit();
    }

    private boolean isInternetOn() {
        // get Connectivity Manager object to check connection
        ConnectivityManager connec =
                (ConnectivityManager) getSystemService(getBaseContext().CONNECTIVITY_SERVICE);

        // Check for network connections
        if (connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTED ||
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTED) {

            return true;

        } else if (
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.DISCONNECTED ||
                        connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.DISCONNECTED) {

            Toast.makeText(this, " Sorry! You are not Connect with Internet", Toast.LENGTH_LONG).show();
            return false;
        }
        return false;
    }

    private void login(final String username, final String password, final String branch_id,final String year_id) {

        class LoginAsync extends AsyncTask<String, Void, String> {
            private Dialog loadingDialog;

            @Override
            protected void onPreExecute() {
                super.onPreExecute();
                loadingDialog = ProgressDialog.show(AdminLogin.this, "Please wait", "Loading...");
            }

            @Override
            protected String doInBackground(String... params) {
                String uname = params[0];
                String pass = params[1];
                String b_id = params[2];
                String y_id = params[3];
                InputStream is = null;
                List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();

                    nameValuePairs.add(new BasicNameValuePair("username", uname));
                    nameValuePairs.add(new BasicNameValuePair("password", pass));

                String result = null;

                try {
                    HttpClient httpClient = new DefaultHttpClient();
                    HttpPost httpPost = new HttpPost("https://sudhirclasses.tejitsolutions.com/Webservices-Staff/Admin-Login.php");
                    httpPost.setEntity(new UrlEncodedFormEntity(nameValuePairs));

                    HttpResponse response = httpClient.execute(httpPost);

                    HttpEntity entity = response.getEntity();

                    is = entity.getContent();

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
                String s = result.trim();

                if (s.equalsIgnoreCase("success")) {//if webservice returns 'success'

                    //============storing username in shared preference=================================
                    preference = getSharedPreferences("testapp", MODE_PRIVATE);
                    SharedPreferences.Editor editor = preference.edit();

                    editor.putString("username", username);
                    editor.putString("password", password);
                    editor.putString("branch", id1);
                    editor.putString("year", id2);
                    editor.putString("login_role", login_name);

                    Log.e("UName", username);
                    editor.apply();
                    //============================================================================


                    String url_agreement = "https://sudhirclasses.tejitsolutions.com/checkLogin.php?username="+username+"&&password="+password+"&&branchname="+id1+"&&educational_year="+id2;
                    webSettings = webView.getSettings();
                    webSettings.setJavaScriptEnabled(true);
                    webSettings.setLoadWithOverviewMode(true);
                    webSettings.setAllowFileAccess(true);

                    if (Build.VERSION.SDK_INT >= 19) {
                        webView.setLayerType(View.LAYER_TYPE_HARDWARE, null);
                    }
                    else if(Build.VERSION.SDK_INT >=11 && Build.VERSION.SDK_INT < 19) {
                        webView.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
                    }
                    // webView.loadUrl(url_agreement);
                    webView.getSettings().setPluginState(WebSettings.PluginState.ON);

                    webView.loadUrl(url_agreement);

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            loadingDialog.dismiss();
                            Intent i = new Intent(AdminLogin.this, AdminDashboard.class);
                            startActivity(i);
                            finish();
                        }
                    },5000);



                } else {
                    Toast.makeText(getApplicationContext(), "Invalid User Name or Password", Toast.LENGTH_LONG).show();
                }
            }
        }
        LoginAsync la = new LoginAsync();
        la.execute(username, password,branch_id,year_id);
    }

    public void getBranch() {

        String url = config_branch.URL;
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
                        Toast.makeText(AdminLogin.this, "No Internet", Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }

    public void showJSON(String response) {

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_branch.JSON_ARRAY);
            for (int i = 0; i < result.length(); i++) {

                JSONObject collegeData = result.getJSONObject(i);
                branch_id = collegeData.getString(config_branch.KEY_ID);
                branch_name = collegeData.getString(config_branch.KEY_NAME);

                list1.add(branch_name);
                list11.add(branch_id);

                ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, list1);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner1.setAdapter(adapter1);
            }
            spinner1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    id1=list11.get(position);
                    b_name=list1.get(position);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    public void getYear() {

        String url = config_year.URL;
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
                        Toast.makeText(AdminLogin.this, "No Internet", Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }

    public void showJSON1(String response) {

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(config_year.JSON_ARRAY);
            for (int i = 0; i < result.length(); i++) {

                JSONObject collegeData = result.getJSONObject(i);
                year_id = collegeData.getString(config_year.KEY_ID);
                year_name = collegeData.getString(config_year.KEY_NAME);

                list2.add(year_name);
                list21.add(year_id);


                ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, list2);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner2.setAdapter(adapter1);
            }
            spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    id2=list21.get(position);
                    y_name=list2.get(position);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

}
