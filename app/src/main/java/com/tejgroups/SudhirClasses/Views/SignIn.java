package com.tejgroups.SudhirClasses.Views;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.AsyncTask;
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
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

import com.tejgroups.SudhirClasses.MainActivity;
import com.tejgroups.SudhirClasses.MyUtility;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.StaffMainPage;

public class SignIn extends AppCompatActivity {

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

    String login_role;
    public static final String USER_NAME = "USERNAME";

    String url;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_sign_in);

        Intent intent=getIntent();
        login_name=intent.getStringExtra("login");

        textView=(TextView)findViewById(R.id.txt_name);
        textView.setText(login_name+" Login");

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
                    Toast.makeText(SignIn.this, "No internet", Toast.LENGTH_SHORT).show();
                } else {


                    if (UserName.getText().toString().equals("") || Password.getText().toString().equals("")) {
                        Toast.makeText(getApplicationContext(), "Please Enter User Name and Password", Toast.LENGTH_SHORT).show();
                    } else {
                        username = UserName.getText().toString();
                        password = Password.getText().toString();
                        Log.e("Namez", username);
                        Log.e("Password", password);

                        login_role=login_name.toLowerCase();

                        if (login_role.equals("staff"))
                        {
                           url= "https://sudhirclasses.tejitsolutions.com/Webservices-Staff/Login.php";
                        }else {
                            url= "https://sudhirclasses.tejitsolutions.com/webservices/Login.php";
                        }

                        login(username, password, login_role);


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

    private void login(final String username, final String password, final String login_role) {

        class LoginAsync extends AsyncTask<String, Void, String> {
            private Dialog loadingDialog;

            @Override
            protected void onPreExecute() {
                super.onPreExecute();
                loadingDialog = ProgressDialog.show(SignIn.this, "Please wait", "Loading...");
            }

            @Override
            protected String doInBackground(String... params) {
                String uname = params[0];
                String pass = params[1];
                String login_role = params[2];
                InputStream is = null;
                List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();

                if(login_role.equals("staff"))
                {
                    nameValuePairs.add(new BasicNameValuePair("username", uname));
                    nameValuePairs.add(new BasicNameValuePair("password", pass));
                }else {
                    nameValuePairs.add(new BasicNameValuePair("username", uname));
                    nameValuePairs.add(new BasicNameValuePair("password", pass));
                    nameValuePairs.add(new BasicNameValuePair("login_role", login_role));
                }
                String result = null;

                try {
                    HttpClient httpClient = new DefaultHttpClient();
                    HttpPost httpPost = new HttpPost(url);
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
                loadingDialog.dismiss();
                if (s.equalsIgnoreCase("success")) {//if webservice returns 'success'

                    //============storing username in shared preference=================================
                    preference = getSharedPreferences("testapp", MODE_PRIVATE);
                    SharedPreferences.Editor editor = preference.edit();

                    editor.putString("username", username);
                    editor.putString("password", password);
                    editor.putString("login_role", login_role);

                    Log.e("UName", username);
                    editor.apply();
                    //============================================================================

                     if(login_role.equals("staff"))
                    {
                        Intent i = new Intent(SignIn.this, StaffMainPage.class);
                        startActivity(i);
                        finish();
                    }
                    else {
                        Intent i = new Intent(SignIn.this, MainActivity.class);
                        i.putExtra(USER_NAME, username);
                        startActivity(i);
                        finish();
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Invalid User Name or Password", Toast.LENGTH_LONG).show();
                }
            }
        }
        LoginAsync la = new LoginAsync();
        la.execute(username, password,login_role);
    }

}
