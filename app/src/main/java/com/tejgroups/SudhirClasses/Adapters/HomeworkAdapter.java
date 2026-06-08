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

import com.tejgroups.SudhirClasses.Name;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.Views.HomeworkOnClick;


/**
 * Created by admin on 21/06/2018.
 */

public class HomeworkAdapter extends RecyclerView.Adapter<HomeworkAdapter.ViewHolder> {

    Context context;

    List<Name> getDataAdapter;

    // ClickListener listener;
    public ImageButton download, viewbtn;
    private long enqueue;
    private DownloadManager dm;
    LinearLayout layout;


    public HomeworkAdapter(List<Name> getDataAdapter, Context context) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        //this.listener=clickListener;
    }

    @Override
    public HomeworkAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.homework_list, parent, false);

        HomeworkAdapter.ViewHolder viewHolder = new HomeworkAdapter.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(HomeworkAdapter.ViewHolder holder, int position) {

        Name getDataAdapter1 = getDataAdapter.get(position);

        holder.sub_name.setText((getDataAdapter1.getName()).toUpperCase());
        holder.id.setText(getDataAdapter1.getFile());
        holder.desc.setText(getDataAdapter1.getDesc());

        String fname = getDataAdapter1.getName();
        String ff = fname.substring(0, 1);
        holder.first_name.setText(ff.toUpperCase());

        holder.first_name.setBackgroundColor(getRandomColor());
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


        public ViewHolder(View itemView) {

            super(itemView);

            first_name = (TextView) itemView.findViewById(R.id.first_letter);
            sub_name = (TextView) itemView.findViewById(R.id.sub_name);
            desc = (TextView) itemView.findViewById(R.id.desc);
            layout = (LinearLayout) itemView.findViewById(R.id.layout);
            id = (TextView) itemView.findViewById(R.id.q_id);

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