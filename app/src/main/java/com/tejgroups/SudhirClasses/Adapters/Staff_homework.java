package com.tejgroups.SudhirClasses.Adapters;

import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.support.annotation.RequiresApi;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.List;
import java.util.Random;

import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.StaffMainPage;
import com.tejgroups.SudhirClasses.StaffModule.Staff_homework_onclick;

import com.tejgroups.SudhirClasses.StaffModule.StudentHomeworkRemark;
import com.tejgroups.SudhirClasses.StaffModule.pojo.config_students;
import com.tejgroups.SudhirClasses.model_qPaper;

public class Staff_homework extends RecyclerView.Adapter<Staff_homework.ViewHolder> {

    Context context;

    List<model_qPaper> getDataAdapter;

    // ClickListener listener;
    public ImageButton download, viewbtn;
    private long enqueue;
    private DownloadManager dm;
    LinearLayout layout;

    public Staff_homework(List<model_qPaper> getDataAdapter, Context context) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        //this.listener=clickListener;
    }
    @Override
    public Staff_homework.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.staff_homework_list, parent, false);

        Staff_homework.ViewHolder viewHolder = new Staff_homework.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final Staff_homework.ViewHolder holder, int position) {

        model_qPaper getDataAdapter1 = getDataAdapter.get(position);

        holder.sub_name.setText((getDataAdapter1.getName()).toUpperCase());
        holder.id.setText(getDataAdapter1.getId());
        holder.desc.setText(getDataAdapter1.getDesc());
        holder.paper_id.setText(getDataAdapter1.getPaper_id());

        String fname = getDataAdapter1.getName();
        String ff = fname.substring(0, 1);
        holder.first_name.setText(ff.toUpperCase());

        holder.first_name.setBackgroundColor(getRandomColor());

        holder.add_remark.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, StudentHomeworkRemark.class);
                intent.putExtra("NO", holder.paper_id.getText().toString());
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });

        holder.delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final AlertDialog.Builder builder = new AlertDialog.Builder(view.getRootView().getContext());
                builder.setMessage("Are you sure to delete this Homework?")
                        .setCancelable(false)
                        .setPositiveButton("Delete", new DialogInterface.OnClickListener() {
                            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
                            @Override
                            public void onClick(DialogInterface dialog, int which) {

                                String url = config_students.URL_STUD+"load_condition=remove_homework&&paper_id="+holder.paper_id.getText().toString();

                                StringRequest stringRequest = new StringRequest(url, new Response.Listener<String>() {
                                    @Override
                                    public void onResponse(String response) {
                                        if(response.contains("success")){
                                            Toast.makeText(context, "Homework Deleted successfully",Toast.LENGTH_SHORT).show();
                                           // getDrawingData();
                                            Intent intent = new Intent(context, StaffMainPage.class);
                                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                            context.startActivity(intent);
                                        }
                                        else {
                                            Toast.makeText(context, response, Toast.LENGTH_SHORT).show();
                                        }

                                    }
                                },
                                        new Response.ErrorListener() {
                                            @Override
                                            public void onErrorResponse(VolleyError error) {
                                            }
                                        });

                                RequestQueue requestQueue = Volley.newRequestQueue(context);
                                requestQueue.add(stringRequest);
                                dialog.cancel();
                            }
                        })
                        .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int i) {
                                dialog.cancel();
                            }
                        });

                AlertDialog alert = builder.create();
                alert.setTitle(R.string.app_name);//setting title for Alert dialogue box
                alert.show();
                Button b = alert.getButton(DialogInterface.BUTTON_NEGATIVE);
                Button a = alert.getButton(DialogInterface.BUTTON_POSITIVE);
                //  Button c = alert.getButton(DialogInterface.BUTTON_NEUTRAL);

                if ((b != null) || (a != null)) {
                    a.setTextColor(Color.BLACK);
                    b.setTextColor(Color.BLACK);
                    // c.setTextColor(Color.BLACK);
                }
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
        public TextView sub_name, id,desc, paper_id;
        Button add_remark;
        ImageView delete;

        public ViewHolder(View itemView) {

            super(itemView);

            first_name = (TextView) itemView.findViewById(R.id.first_letter);
            sub_name = (TextView) itemView.findViewById(R.id.sub_name);
            desc = (TextView) itemView.findViewById(R.id.desc);
            layout = (LinearLayout) itemView.findViewById(R.id.layout);
            id = (TextView) itemView.findViewById(R.id.q_id);
            paper_id = (TextView) itemView.findViewById(R.id.paper_id);
            add_remark = (Button)itemView.findViewById(R.id.add_remark);
            delete = (ImageView)itemView.findViewById(R.id.delete);

            layout.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {

            String file = id.getText().toString();

            Intent i1 = new Intent(context, Staff_homework_onclick.class);
            i1.putExtra("listItem", file);
            i1.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(i1);
        }
    }

}
