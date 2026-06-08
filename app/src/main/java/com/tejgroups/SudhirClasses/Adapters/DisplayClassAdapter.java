package com.tejgroups.SudhirClasses.Adapters;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import java.util.List;

import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.DisplaySubject;

/**
 * Created by admin on 12/07/2018.
 */

public class DisplayClassAdapter extends RecyclerView.Adapter<DisplayClassAdapter.ViewHolder> {

    Context context;

    List<GetDataAdapter> getDataAdapter;
    private int cut_off;

    public ImageButton download,viewbtn;
    private long enqueue;
    private DownloadManager dm;


    public DisplayClassAdapter(List<GetDataAdapter> getDataAdapter, Context context) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        //this.listener=clickListener;
    }

    @Override
    public DisplayClassAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.class_list, parent, false);

        DisplayClassAdapter.ViewHolder viewHolder = new DisplayClassAdapter.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(DisplayClassAdapter.ViewHolder holder, int position) {

        GetDataAdapter getDataAdapter1 = getDataAdapter.get(position);

        holder.textView.setText(getDataAdapter1.getClass_name());
        holder.textView1.setText(getDataAdapter1.getClass_id());
    }

    @Override
    public int getItemCount() {

        return getDataAdapter.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        public TextView textView,textView1;
        public CardView cardView;


        public ViewHolder(View grid) {

            super(grid);

            textView = (TextView) grid.findViewById(R.id.txtname);
            textView1 = (TextView) grid.findViewById(R.id.class_id);
            cardView=(CardView) grid.findViewById(R.id.card_view);

            cardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String id=textView1.getText().toString();
                    Intent intent=new Intent(context, DisplaySubject.class);
                    intent.putExtra("NO",id);
                    context.startActivity(intent);
                }
            });
        }
    }
}
