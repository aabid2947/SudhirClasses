package com.tejgroups.SudhirClasses.Adapters;

import android.content.Context;
import android.graphics.Color;
import android.support.v7.widget.CardView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

import com.tejgroups.SudhirClasses.R;

/**
 * Created by admin on 10/04/2018.
 */

public class SubjectAdapter extends BaseAdapter {
    private Context mContext;
    private final ArrayList<String> subject;


    public SubjectAdapter(Context c, ArrayList<String> subject ) {
        mContext = c;
        this.subject = subject;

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
            grid = inflater.inflate(R.layout.subject_list, null);
            CardView cardView=(CardView)grid.findViewById(R.id.card_view);
            //cardView.setCardBackgroundColor(getRandomColor());
            cardView.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
            TextView textView = (TextView) grid.findViewById(R.id.txtname);


            //Name name = subject.get(position);
            textView.setText(subject.get(position));
            //setting the name to textview
            //textView.setText(name.getName());
            //  ImageView imageView = (ImageView)grid.findViewById(R.id.img_thumbnail);
           // textView.setText(subject.get(position));
            // imageView.setImageResource(Imageid[position]);
        } else {
            grid = (View) convertView;
        }

        return grid;
    }

    /*public int getRandomColor()
    {
        Random random=new Random();
        return Color.argb(255,random.nextInt(256),random.nextInt(256),random.nextInt(256));
    }*/
}