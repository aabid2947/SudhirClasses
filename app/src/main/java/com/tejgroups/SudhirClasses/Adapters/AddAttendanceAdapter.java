package com.tejgroups.SudhirClasses.Adapters;

import android.app.DownloadManager;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import com.tejgroups.SudhirClasses.GetDataAdapter;
import com.tejgroups.SudhirClasses.R;

/**
 * Created by admin on 09/07/2018.
 */

public class AddAttendanceAdapter extends RecyclerView.Adapter<AddAttendanceAdapter.ViewHolder> {

    Context context;

    List<GetDataAdapter> getDataAdapter;
    private int cut_off;
    static ArrayList al = new ArrayList();
    public ImageButton download, viewbtn;
    private long enqueue;
    private DownloadManager dm;
    public ArrayList<String> attendanceList;


    public AddAttendanceAdapter(List<GetDataAdapter> getDataAdapter, Context context) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        attendanceList = new ArrayList<String>();
        //this.listener=clickListener;
    }

    @Override
    public AddAttendanceAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.stud_atten_list, parent, false);

        AddAttendanceAdapter.ViewHolder viewHolder = new AddAttendanceAdapter.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(AddAttendanceAdapter.ViewHolder holder, int position) {

        GetDataAdapter getDataAdapter1 = getDataAdapter.get(position);

        // String f=getDataAdapter1.getName();
        // String first=f.substring(0,1);
        holder.textView.setText(getDataAdapter1.getRollno());
        holder.textView1.setText(getDataAdapter1.getName());
        holder.textView2.setText(getDataAdapter1.getInq_id());
        attendanceList.add(holder.textView2.getText().toString());
        al.add(holder.textView2.getText().toString());
    }

    @Override
    public int getItemCount() {

        return getDataAdapter.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {


        public TextView textView, textView1, textView2, textView3, textView4, textView5, textView6;
        public CheckBox chk_p, chk_a;

        public ViewHolder(View grid) {

            super(grid);

            textView = (TextView) grid.findViewById(R.id.first_letter);
            textView1 = (TextView) grid.findViewById(R.id.name);
            textView2 = (TextView) grid.findViewById(R.id.inq_id);
            chk_p = (CheckBox) grid.findViewById(R.id.p);
            chk_a = (CheckBox) grid.findViewById(R.id.a);


            chk_p.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (chk_p.isChecked()) {
                        chk_p.setBackgroundResource(R.drawable.presenty_color);
                        chk_a.setBackgroundResource(R.drawable.a_round);
                    }
                }
            });

            chk_a.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (chk_a.isChecked()) {
                        chk_a.setBackgroundResource(R.drawable.absenty_color);
                        chk_p.setBackgroundResource(R.drawable.p_round);
                        al.remove(textView2.getText().toString());
                    }
                }
            });
        }

    }

    public static ArrayList<String> getAttendanceList() {
        // attendence
            return al;

    }

}

