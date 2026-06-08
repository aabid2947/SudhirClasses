package com.tejgroups.SudhirClasses.Adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

import com.tejgroups.SudhirClasses.R;

/**
 * Created by admin on 11/04/2018.
 */

public class AttendenceAdapter extends BaseAdapter {
    private Context mContext;
    private final ArrayList<String> date;
    private final ArrayList<String>  status;

    public AttendenceAdapter(Context c, ArrayList<String> date, ArrayList<String> status ) {
        mContext = c;
        this.date = date;
        this.status=status;
    }

    @Override
    public int getCount() {
        // TODO Auto-generated method stub
        return date.size();
    }

    @Override
    public Object getItem(int position) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public long getItemId(int position) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // TODO Auto-generated method stub
        View grid;
        LayoutInflater inflater = (LayoutInflater) mContext
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        if (convertView == null) {

            grid = new View(mContext);
            grid = inflater.inflate(R.layout.attendence_list, null);
            TextView textView = (TextView) grid.findViewById(R.id.txtdate);
            TextView textView1=(TextView)grid.findViewById(R.id.attendence);

            textView.setText(date.get(position));
            textView1.setText(status.get(position));

            String ss=status.get(position);
            if(ss.equals("A")) {
                textView1.setBackgroundColor(Color.RED);
            }


        } else {
            grid = (View) convertView;
        }

        return grid;
    }

    public int getRandomColor()
    {
        Random random=new Random();
        return Color.argb(255,random.nextInt(256),random.nextInt(256),random.nextInt(256));
    }
}
