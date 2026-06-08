package com.tejgroups.SudhirClasses.Views;

import android.app.ProgressDialog;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.os.AsyncTask;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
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

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.tejgroups.SudhirClasses.Pojo.Config_Forum;
import com.tejgroups.SudhirClasses.R;

public class Forum extends AppCompatActivity {
    private EditText question_add;
    String number, id_forum, reply, que_forum;
    private ProgressDialog loading;
    ArrayList<HashMap<String, String>> forumList;
    ListView list_forum;
    Button send_question;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);
        setContentView(R.layout.activity_forum);

        getSupportActionBar().setTitle("   Forum");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        BitmapDrawable back=new BitmapDrawable(BitmapFactory.decodeResource(getResources(),R.drawable.back8));
        getSupportActionBar().setBackgroundDrawable(back);

        question_add = (EditText) findViewById(R.id.add_que);
        list_forum = (ListView) findViewById(R.id.listView_forum);
        send_question = (Button) findViewById(R.id.send_que_forum);
        forumList = new ArrayList<HashMap<String, String>>();
        number = getIntent().getExtras().getString("NO");//getting student id

        isNETOn();
    }

    private boolean isNETOn() {
        // get Connectivity Manager object to check connection
        ConnectivityManager connec =
                (ConnectivityManager) getSystemService(getBaseContext().CONNECTIVITY_SERVICE);

        // Check for network connections
        if (connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTED ||
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTING ||
                connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.CONNECTED) {

            getData_Forum();
            send_question.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if (question_add.getText().toString().equals("")) {
                        Toast.makeText(getApplicationContext(), "Please Enter Question", Toast.LENGTH_SHORT).show();
                    } else {
                        String add = question_add.getText().toString();
                        insertQuestionToDatabase(number, add);//inserting data to webservice
                        question_add.setText("");//clear text after question is submitted

                    }
                }
            });
            return true;

        } else if (
                connec.getNetworkInfo(0).getState() == android.net.NetworkInfo.State.DISCONNECTED ||
                        connec.getNetworkInfo(1).getState() == android.net.NetworkInfo.State.DISCONNECTED) {

            Toast.makeText(this, "Sorry! You are not Connect with Internet", Toast.LENGTH_LONG).show();
            return false;
        }
        return false;
    }

    private void getData_Forum() {

        if (number.equals("")) {
            Toast.makeText(this, "Please enter an id", Toast.LENGTH_LONG).show();
            return;
        }
        //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

        String url = Config_Forum.DATA_URL_FORUM + number;
        Log.e("data", url);

        StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                //      loading.dismiss();
                showJSON_FORUM(response);
            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //  Toast.makeText(Remark.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);

    }

    private void showJSON_FORUM(String response) {

        try {
            JSONObject jsonObject = new JSONObject(response);
            JSONArray result = jsonObject.getJSONArray(Config_Forum.JSON_ARRAY_FORUM);
            for (int i = 0; i < result.length(); i++) {

                JSONObject collegeData = result.getJSONObject(i);
                que_forum = collegeData.getString(Config_Forum.KEY_STAMT2_FORUM);
                id_forum = collegeData.getString(Config_Forum.KEY_STAMT_FORUM);
                reply = collegeData.getString(Config_Forum.KEY_STAMT1_FORUM);

                HashMap<String, String> quesions = new HashMap<String, String>();

                quesions.put(Config_Forum.KEY_STAMT1_FORUM, reply);
                quesions.put(Config_Forum.KEY_STAMT2_FORUM, que_forum);
                quesions.put(Config_Forum.KEY_STAMT_FORUM, id_forum);

                Log.e("ID", id_forum);

                forumList.add(quesions);
            }

            ListAdapter adapter_forum = new SimpleAdapter(
                    Forum.this, forumList, R.layout.list_item_forum,
                    new String[]{Config_Forum.KEY_STAMT2_FORUM, Config_Forum.KEY_STAMT_FORUM, Config_Forum.KEY_STAMT1_FORUM},
                    new int[]{R.id.ques_forum, R.id.address1_forum, R.id.id1_forum}
            );

            list_forum.setAdapter(adapter_forum);

            if (adapter_forum.isEmpty()) {
                Toast.makeText(Forum.this, "No chats are availble", Toast.LENGTH_SHORT).show();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void insertQuestionToDatabase(final String id_user, final String que) {
        class SendPostReqAsyncTask extends AsyncTask<String, Void, String> {
            @Override
            protected String doInBackground(String... params) {

                List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
                nameValuePairs.add(new BasicNameValuePair("name", id_user));
                nameValuePairs.add(new BasicNameValuePair("address", que));

                try {
                    HttpClient httpClient = new DefaultHttpClient();
                    HttpPost httpPost = new HttpPost(
                            "https://sudhirclasses.tejitsolutions.com/webservices/forumQtn.php");
                    httpPost.setEntity(new UrlEncodedFormEntity(nameValuePairs));

                    HttpResponse response = httpClient.execute(httpPost);

                    HttpEntity entity = response.getEntity();


                } catch (ClientProtocolException e) {

                } catch (IOException e) {

                }
                return "success";
            }

            @Override
            protected void onPostExecute(String result) {
                super.onPostExecute(result);
                forumList.clear();
                getData_Forum();
                // Toast.makeText(getApplicationContext(), result, Toast.LENGTH_LONG).show();
            }
        }
        SendPostReqAsyncTask sendPostReqAsyncTask = new SendPostReqAsyncTask();
        sendPostReqAsyncTask.execute(id_user, que);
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
