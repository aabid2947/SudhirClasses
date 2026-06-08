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
 * Created by admin on 10/04/2018.
 */

public class TestmarkAdapter extends BaseAdapter{
        private Context mContext;
        private final ArrayList<String> subject,date,totalmarks,gainedmarks;


        public TestmarkAdapter(Context c, ArrayList<String> subject_array, ArrayList<String> date_array, ArrayList<String> totalmarks_array, ArrayList<String> gainedmarks_array) {
            mContext = c;
            this.subject = subject_array;
            this.date=date_array;
            this.totalmarks=totalmarks_array;
            this.gainedmarks=gainedmarks_array;

        }

        @Override
        public int getCount() {
            // TODO Auto-generated method stub
            return subject.size();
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
                grid = inflater.inflate(R.layout.test_mark_list, null);
                TextView cardView=(TextView) grid.findViewById(R.id.r_layout);
                cardView.setBackgroundColor(getRandomColor());
                TextView textView = (TextView) grid.findViewById(R.id.txtname);
                TextView textView1 = (TextView) grid.findViewById(R.id.txtdate);
                TextView textView2 = (TextView) grid.findViewById(R.id.o_marks);
                TextView textView3 = (TextView) grid.findViewById(R.id.t_marks);

                textView.setText(subject.get(position));
                textView1.setText(date.get(position));
                textView2.setText(gainedmarks.get(position));
                textView3.setText(totalmarks.get(position));

                int total=Integer.parseInt(textView3.getText().toString());
                int gained= Integer.parseInt(textView2.getText().toString());

                if(total==100)
                {
                    if(gained<35)
                    {
                        textView2.setTextColor(Color.RED);
                    }
                }else if(total==80 && gained<28)
                {
                    textView2.setTextColor(Color.RED);
                }
                else if(total==20 && gained<7)
                {
                    textView2.setTextColor(Color.RED);
                }
                else if(total==40 && gained<14)
                {
                    textView2.setTextColor(Color.RED);
                }

                // imageView.setImageResource(Imageid[position]);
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