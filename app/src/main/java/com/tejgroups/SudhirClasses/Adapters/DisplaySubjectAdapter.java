package com.tejgroups.SudhirClasses.Adapters;

import android.app.DownloadManager;
import android.content.Context;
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

/**
 * Created by admin on 13/07/2018.
 */

public class DisplaySubjectAdapter extends RecyclerView.Adapter<DisplaySubjectAdapter.ViewHolder>{
    Context context;

    List<GetDataAdapter> getDataAdapter;
    private int cut_off;

    public ImageButton download,viewbtn;
    private long enqueue;
    private DownloadManager dm;


    public DisplaySubjectAdapter(List<GetDataAdapter> getDataAdapter, Context context) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        //this.listener=clickListener;
    }

    @Override
    public DisplaySubjectAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.display_subject, parent, false);

        DisplaySubjectAdapter.ViewHolder viewHolder = new DisplaySubjectAdapter.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(DisplaySubjectAdapter.ViewHolder holder, int position) {

        GetDataAdapter getDataAdapter1 = getDataAdapter.get(position);

        holder.textView.setText(getDataAdapter1.getSubject());

    }

    @Override
    public int getItemCount() {

        return getDataAdapter.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        public TextView textView;
        public CardView cardView;


        public ViewHolder(View grid) {

            super(grid);

            textView = (TextView) grid.findViewById(R.id.txtname);
            cardView=(CardView) grid.findViewById(R.id.card_view);

        }
    }
}
