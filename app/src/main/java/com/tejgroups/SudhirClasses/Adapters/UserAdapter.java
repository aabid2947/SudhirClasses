package com.tejgroups.SudhirClasses.Adapters;

import android.content.Context;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.R;

import static com.tejgroups.SudhirClasses.Fragments.DashboardFragment.closePopup;

public class UserAdapter  extends RecyclerView.Adapter<UserAdapter.ViewHolder> {

    Context context;
    List<GetDataAdapter> getDataAdapter;


    public UserAdapter(List<GetDataAdapter> getDataAdapter, Context context) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        //this.listener=clickListener;
    }

    @Override
    public UserAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.switchrecycle, parent, false);

        UserAdapter.ViewHolder viewHolder = new UserAdapter.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final UserAdapter.ViewHolder holder, int position) {

        GetDataAdapter getDataAdapter1 = getDataAdapter.get(position);

        holder.user_id.setText(getDataAdapter1.getName());
        holder.user_name.setText(getDataAdapter1.getUsername());
        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                closePopup(holder.user_name.getText().toString());
            }
        });

    }

    @Override
    public int getItemCount() {

        return getDataAdapter.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        public TextView user_id,user_name,preferable_time,contact,work_type,textView5,textView6,textView7,textView8;
        public ImageView call, sms, whatsapp;
        CardView cardView;

        public ViewHolder(View grid) {

            super(grid);

            user_id = (TextView) grid.findViewById(R.id.switch_txt);
            user_name = (TextView) grid.findViewById(R.id.username);
            cardView = (CardView)grid.findViewById(R.id.switch_card);
        }
    }

}
