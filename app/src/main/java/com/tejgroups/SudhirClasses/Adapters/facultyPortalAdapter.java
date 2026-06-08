package com.tejgroups.SudhirClasses.Adapters;

import android.app.DownloadManager;
import android.content.Context;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.Pojo.config_staff_details;
import com.tejgroups.SudhirClasses.R;

/**
 * Created by admin on 09/07/2018.
 */

public class facultyPortalAdapter extends RecyclerView.Adapter<facultyPortalAdapter.ViewHolder> {

    Context context;

    List<GetDataAdapter> getDataAdapter;
    private int cut_off;

    public ImageButton download,viewbtn;
    private long enqueue;
    private DownloadManager dm;
    private PopupWindow popupWindow;
    String id,fname,lname,desg,mobile,email,address,type,image,image1;


    public facultyPortalAdapter(List<GetDataAdapter> getDataAdapter, Context context) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        //this.listener=clickListener;
    }

    @Override
    public facultyPortalAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.faculty_details, parent, false);

        facultyPortalAdapter.ViewHolder viewHolder = new facultyPortalAdapter.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(facultyPortalAdapter.ViewHolder holder, int position) {

        GetDataAdapter getDataAdapter1 = getDataAdapter.get(position);

        holder.textView.setText(getDataAdapter1.getStaff_fname());
        holder.textView2.setText(getDataAdapter1.getStaff_desg());
        holder.textView1.setText(getDataAdapter1.getStaff_id());
        image=getDataAdapter1.getStaff_image();

        String src="https://sudhirclasses.tejitsolutions.com/uploads/staff_profile/"+ image;

        Glide.with(context).load(src).into(holder.img);

    }

    @Override
    public int getItemCount() {

        return getDataAdapter.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        public TextView textView,textView1,textView2,txt_fname,txt_lname,txt_desg,txt_mob,txt_name,txt_addr,txt_type;
        public ImageView img,close,profile;
        public LinearLayout linearLayout;

        public ViewHolder(View grid) {
            super(grid);

            textView = (TextView) grid.findViewById(R.id.fname);
            textView1 = (TextView) grid.findViewById(R.id.s_id);
            textView2 = (TextView) grid.findViewById(R.id.desg);
            img=(ImageView)grid.findViewById(R.id.img);
            linearLayout=(LinearLayout)grid.findViewById(R.id.layout);

            linearLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    LayoutInflater inflater=(LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                    View view=inflater.inflate(R.layout.staff_details,null);

                    txt_fname=(TextView)view.findViewById(R.id.fname);
                    txt_lname=(TextView)view.findViewById(R.id.lname);
                    txt_desg=(TextView)view.findViewById(R.id.desg);
                    txt_mob=(TextView)view.findViewById(R.id.contact);
                    txt_name=(TextView)view.findViewById(R.id.name);
                    txt_addr=(TextView)view.findViewById(R.id.addr);
                    txt_type=(TextView)view.findViewById(R.id.department);
                    close=(ImageView)view.findViewById(R.id.close);
                    profile=(ImageView)view.findViewById(R.id.profile);

                    id=textView1.getText().toString();

                    getData();

                    popupWindow=new PopupWindow(view, LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                    if(Build.VERSION.SDK_INT>=21)
                    {
                        popupWindow.setElevation(5.0f);
                    }

                    close.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            popupWindow.dismiss();
                        }
                    });
                }

            });

        }

        private void getData() {
            //loading = ProgressDialog.show(this,"Please wait...","Fetching...",false,false);

            String url = config_staff_details.URL_FACULTY+id;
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

            RequestQueue requestQueue = Volley.newRequestQueue(context);
            requestQueue.add(stringRequest);
        }
        private void showJSON(String response) {

            try {
                JSONObject jsonObject = new JSONObject(response);
                JSONArray result = jsonObject.getJSONArray(config_staff_details.JSON_ARRAY_FACULTY);
                for (int i = 0; i < result.length(); i++) {

                    JSONObject collegeData = result.getJSONObject(i);
                    fname = collegeData.getString(config_staff_details.KEY_FNAME);
                    lname = collegeData.getString(config_staff_details.KEY_LNAME);
                    desg = collegeData.getString(config_staff_details.KEY_DESG);
                    mobile = collegeData.getString(config_staff_details.KEY_MOB);
                    email = collegeData.getString(config_staff_details.KEY_EMAIL);
                    address = collegeData.getString(config_staff_details.KEY_ADDR);
                    type = collegeData.getString(config_staff_details.KEY_DEPT);
                    image1=collegeData.getString(config_staff_details.KEY_IMG);

                    txt_fname.setText(fname);
                    txt_lname.setText(lname);
                    txt_desg.setText(desg);
                    txt_mob.setText(mobile);
                    txt_name.setText(fname);
                    txt_addr.setText(address);
                    txt_type.setText(type);

                    String src="https://sudhirclasses.tejitsolutions.com/uploads/staff_profile/"+ image1;

                    Glide.with(context).load(src).into(profile);

                    popupWindow.showAtLocation(linearLayout, Gravity.CENTER,20,20);

                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }


    }
}
