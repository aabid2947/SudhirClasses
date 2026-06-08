package com.tejgroups.SudhirClasses.Views;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.support.v4.app.ActivityCompat;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.CardView;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import java.util.Timer;
import java.util.TimerTask;

import com.tejgroups.SudhirClasses.About_us;
import com.tejgroups.SudhirClasses.AdminModule.AdminLogin;
import com.tejgroups.SudhirClasses.Contact_us;
import com.tejgroups.SudhirClasses.MyUtility;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.StaffModule.StaffLogin;

public class FirstPage extends AppCompatActivity {

    private int[] IMAGE_IDS = {
            R.drawable.a1,R.drawable.a2,R.drawable.a3,R.drawable.a4,R.drawable.a5};
    LinearLayout linearLayout;
    public int currentimageindex=0;
    Button student,staff,admin;
    ImageView contact_us,about_us,faculty;
    private MyUtility myUtility;
    Context context=this;
    CardView card1,card2,card3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_page);

        final Handler mHandler=new Handler();

        // Create runnable for posting
        final Runnable mUpdateResults = new Runnable() {
            public void run() {
                AnimateandSlideShow();
            }
        };
        int delay = 500; // delay for 1 sec.

        int period = 4000; // repeat every 5 sec.

        Timer timer = new Timer();

        timer.scheduleAtFixedRate(new TimerTask() {

            public void run() {

                mHandler.post(mUpdateResults);

            }

        }, delay, period);

        myUtility = MyUtility.getObj();

        if (ActivityCompat.checkSelfPermission(FirstPage.this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(FirstPage.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(FirstPage.this, new String[]{Manifest.permission.CALL_PHONE, Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE},1);
            //return;
        }
        student=(Button)findViewById(R.id.btn_stud);
        staff=(Button)findViewById(R.id.btn_staff);
        admin=(Button)findViewById(R.id.btn_admin);

        contact_us=(ImageView)findViewById(R.id.contact_us);
        about_us=(ImageView)findViewById(R.id.about_us);
        faculty=(ImageView)findViewById(R.id.faculty);

        card1=(CardView)findViewById(R.id.card1);
        card2=(CardView)findViewById(R.id.card2);
        card3=(CardView)findViewById(R.id.card3);

        Animation animation=AnimationUtils.loadAnimation(getApplicationContext(),R.anim.swing_up_left);
        card1.startAnimation(animation);

        Animation animation1=AnimationUtils.loadAnimation(getApplicationContext(),R.anim.swing_up_right);
        card2.startAnimation(animation1);

        Animation animation2=AnimationUtils.loadAnimation(getApplicationContext(),R.anim.swing_bottom_up);
        card3.startAnimation(animation2);

        student.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(),SignIn.class);
                intent.putExtra("login","Student");
                startActivity(intent);
            }
        });
        staff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(),StaffLogin.class);
                intent.putExtra("login","Staff");
                startActivity(intent);
            }
        });
        admin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(),AdminLogin.class);
                intent.putExtra("login","Admin");
                startActivity(intent);
            }
        });
        card1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(), About_us.class);
                startActivity(intent);
            }
        });
        card2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(), Contact_us.class);
                startActivity(intent);
            }
        });

        card3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(),FacultyPortal.class);
                startActivity(intent);
            }
        });


    }

    private void AnimateandSlideShow() {

        linearLayout=(LinearLayout)findViewById(R.id.layout1);

        linearLayout.setBackgroundResource(IMAGE_IDS[currentimageindex%IMAGE_IDS.length]);


        currentimageindex++;
        Animation rotateimage = AnimationUtils.loadAnimation(this,android.R.anim.fade_in);

        linearLayout.startAnimation(rotateimage);

    }

    @Override
    public void onBackPressed() {

        myUtility.showExitAlert(context);

    }
}
