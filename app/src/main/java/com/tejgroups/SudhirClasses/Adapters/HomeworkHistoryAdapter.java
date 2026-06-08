package com.tejgroups.SudhirClasses.Adapters;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;
import java.util.Random;

import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.Views.HomeworkOnClick;
import com.tejgroups.SudhirClasses.model_qPaper;

/**
 * Created by admin on 04/07/2018.
 */

public class HomeworkHistoryAdapter extends RecyclerView.Adapter<HomeworkHistoryAdapter.ViewHolder> {

    Context context;

    List<model_qPaper> getDataAdapter;

    // ClickListener listener;
    public ImageButton download, viewbtn;
    private long enqueue;
    private DownloadManager dm;
    LinearLayout layout;


    public HomeworkHistoryAdapter(List<model_qPaper> getDataAdapter, Context context) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        //this.listener=clickListener;
    }

    @Override
    public HomeworkHistoryAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.homework_history_list, parent, false);

        HomeworkHistoryAdapter.ViewHolder viewHolder = new HomeworkHistoryAdapter.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(HomeworkHistoryAdapter.ViewHolder holder, int position) {

        try {

            model_qPaper getDataAdapter1 = getDataAdapter.get(position);

            holder.sub_name.setText((getDataAdapter1.getName()).toUpperCase());
            holder.id.setText(getDataAdapter1.getId());
            holder.desc.setText("Description:-" + getDataAdapter1.getDesc());
            holder.remark.setText("Remark:-" + getDataAdapter1.getRemark());

            String status1 = getDataAdapter1.getStatus();
            if (status1.equals("1")) {
                holder.status.setBackgroundColor(Color.parseColor("#409f69"));
            }
        }catch (Exception e)
        {
            e.printStackTrace();
        }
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

        public TextView sub_name, id,desc,status,remark;


        public ViewHolder(View itemView) {

            super(itemView);

            status = (TextView) itemView.findViewById(R.id.first_letter);
            sub_name = (TextView) itemView.findViewById(R.id.sub_name);
            desc = (TextView) itemView.findViewById(R.id.desc);
            layout = (LinearLayout) itemView.findViewById(R.id.layout);
            id = (TextView) itemView.findViewById(R.id.q_id);
            remark=(TextView)itemView.findViewById(R.id.remark);

            layout.setOnClickListener(this);

        }


        @Override
        public void onClick(View v) {

            String file = id.getText().toString();

            Intent i1 = new Intent(context, HomeworkOnClick.class);
            i1.putExtra("listItem", file);
            context.startActivity(i1);

        }
    }
}
