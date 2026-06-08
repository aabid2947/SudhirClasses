package com.tejgroups.SudhirClasses.Adapters;

import android.app.DownloadManager;
import android.content.Context;
import android.graphics.Color;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import java.util.List;

import com.tejgroups.SudhirClasses.Name;
import com.tejgroups.SudhirClasses.R;


/**
 * Created by admin on 29/05/2018.
 */

public class TestMark extends RecyclerView.Adapter<TestMark.ViewHolder> {

    Context context;

    List<Name> getDataAdapter;
    private int cut_off;

    public ImageButton download,viewbtn;
    private long enqueue;
    private DownloadManager dm;
    TextView Totaltest,count;


    public TestMark(List<Name> getDataAdapter, Context context) {

        super();

        this.getDataAdapter = getDataAdapter;
        this.context = context;
        //this.listener=clickListener;
    }

    @Override
    public TestMark.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.test_mark_list, parent, false);

        TestMark.ViewHolder viewHolder = new TestMark.ViewHolder(v);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(TestMark.ViewHolder holder, int position) {

        Name getDataAdapter1 = getDataAdapter.get(position);

        holder.textView.setText(getDataAdapter1.getSubject_student());
        holder.textView1.setText(getDataAdapter1.getNumber1_date());
        holder.textView2.setText(getDataAdapter1.getNumber3_GainedMarks());
        holder.textView3.setText(getDataAdapter1.getNumber2_totalMarks());
        holder.textViewChapter.setText(getDataAdapter1.getChapter());

        //if((getDataAdapter1.getNumber3_GainedMarks()).equals("A") || (getDataAdapter1.getNumber3_GainedMarks()).equals("")){
        if((getDataAdapter1.getNumber3_GainedMarks()).equals("A")){
            holder.textView2.setText("0");
            holder.textView6.setVisibility(View.VISIBLE);
            holder.textView2.setTextColor(Color.RED);
        }
        else {
            holder.textView6.setVisibility(View.INVISIBLE);
            int gained = Integer.parseInt(holder.textView2.getText().toString());

            cut_off = Integer.parseInt(getDataAdapter1.getNumber5());

            if (gained < cut_off) {
                holder.textView2.setTextColor(Color.RED);
            }else{
                holder.textView2.setTextColor(Color.BLACK);
            }
        }
    }

    @Override
    public int getItemCount() {

        return getDataAdapter.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        public TextView textView,textView1,textView2,textView3,textView4,textView5,textView6,textViewChapter;


        public ViewHolder(View grid) {

            super(grid);

             textView = (TextView) grid.findViewById(R.id.txtname);
             textView1 = (TextView) grid.findViewById(R.id.txtdate);
             textView2 = (TextView) grid.findViewById(R.id.o_marks);
             textView3 = (TextView) grid.findViewById(R.id.t_marks);
            textView6=(TextView)grid.findViewById(R.id.presenty);
            textViewChapter=(TextView)grid.findViewById(R.id.txtchapter);


        }

    }
}
