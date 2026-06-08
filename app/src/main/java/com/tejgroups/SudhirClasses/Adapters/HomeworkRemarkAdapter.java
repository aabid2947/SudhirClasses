package com.tejgroups.SudhirClasses.Adapters;

import android.app.Dialog;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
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
import java.util.Random;

import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.Staff_homework_onclick;
import com.tejgroups.SudhirClasses.model_qPaper;

public class HomeworkRemarkAdapter extends RecyclerView.Adapter<HomeworkRemarkAdapter.ViewHolder> {

    Context context;
    PopupWindow popupWindow;

    List<model_qPaper> getDataAdapter;
    String paper_id;

    // ClickListener listener;
    public ImageButton download, viewbtn;
    private long enqueue;
    private DownloadManager dm;
    LinearLayout layout;


    public HomeworkRemarkAdapter(List<model_qPaper> getDataAdapter, Context context, String paper_id) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        this.paper_id = paper_id;
        //this.listener=clickListener;
    }
    @Override
    public HomeworkRemarkAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.homework_student_list, parent, false);

        HomeworkRemarkAdapter.ViewHolder viewHolder = new HomeworkRemarkAdapter.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final HomeworkRemarkAdapter.ViewHolder holder, int position) {

        model_qPaper getDataAdapter1 = getDataAdapter.get(position);

        holder.sub_name.setText((getDataAdapter1.getName()));
        holder.id.setText(getDataAdapter1.getId());
        holder.first_name.setText(getDataAdapter1.getRollNo());
        holder.first_name.setBackgroundColor(getRandomColor());

        holder.add_remark.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                View view1 = inflater.inflate(R.layout.add_remark, null);
                final EditText remark = (EditText)view1.findViewById(R.id.remark);
                Button add = (Button)view1.findViewById(R.id.add);
                Button cancel = (Button)view1.findViewById(R.id.cancel);
                popupWindow = new PopupWindow(view1, LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);
                popupWindow.setFocusable(true);
                if (Build.VERSION.SDK_INT >= 21) {
                    popupWindow.setElevation(5.0f);
                }

                cancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        popupWindow.dismiss();
                    }
                });

                add.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (!remark.getText().toString().equals("")) {
                            addRemark(paper_id,holder.id.getText().toString(),remark.getText().toString());

                        }
                        else {
                            Toast.makeText(context, "Please add remark", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
                popupWindow.showAtLocation(holder.relativeLayout, Gravity.CENTER, 20, 20);

            }
        });

    }

    private int getRandomColor() {
        Random random = new Random();
        return Color.argb(255, random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

    @Override
    public int getItemCount() {

        return getDataAdapter.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        public TextView first_name;
        public TextView sub_name, id,desc;
        Button add_remark;
        RelativeLayout relativeLayout;

        public ViewHolder(View itemView) {

            super(itemView);

            first_name = (TextView) itemView.findViewById(R.id.first_letter);
            sub_name = (TextView) itemView.findViewById(R.id.sub_name);
            layout = (LinearLayout) itemView.findViewById(R.id.layout);
            id = (TextView) itemView.findViewById(R.id.q_id);
            add_remark = (Button)itemView.findViewById(R.id.add_remark);
            relativeLayout = (RelativeLayout)itemView.findViewById(R.id.q_paper_layout);

            layout.setOnClickListener(this);

        }


        @Override
        public void onClick(View v) {

            String file = id.getText().toString();

            Intent i1 = new Intent(context, Staff_homework_onclick.class);
            i1.putExtra("listItem", file);
            context.startActivity(i1);
        }
    }

    private void addRemark(final String homework_id, final String inquiry_id, final String remark) {

        class generatePRNDetailsAsync extends AsyncTask<String, Void, String> {
            private Dialog loadingDialog;

            @Override
            protected void onPreExecute() {
                super.onPreExecute();
              //  loadingDialog = ProgressDialog.show(context, "Please wait", "Processing...");
            }

            @Override
            protected String doInBackground(String... params) {

                InputStream is = null;
                List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
                nameValuePairs.add(new BasicNameValuePair("homework_id",homework_id));
                nameValuePairs.add(new BasicNameValuePair("inquiry_id",inquiry_id));
                nameValuePairs.add(new BasicNameValuePair("remark",remark));

                String result = null;

                try {
                    HttpClient httpClient = new DefaultHttpClient();
                    HttpPost httpPost = new HttpPost(
                            "https://www.tejitsolutions.com/MY-CLASSES/webservices-staff/Add-Homework-Remark.php");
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
                if(s.contains("success")){
                    Toast.makeText(context, "Add Remark successfully.",Toast.LENGTH_SHORT).show();
                 //   loadingDialog.dismiss();
                    popupWindow.dismiss();
                    // notifyDataSetChanged();
                }
                else {
                    Toast.makeText(context, s, Toast.LENGTH_LONG).show();
                   // loadingDialog.dismiss();
                    popupWindow.dismiss();
                }
            }
        }
        generatePRNDetailsAsync la = new generatePRNDetailsAsync();
        la.execute(homework_id, inquiry_id,remark);
    }

}
