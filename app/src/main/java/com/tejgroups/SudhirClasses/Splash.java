package com.tejgroups.SudhirClasses;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.tejgroups.SudhirClasses.AdminModule.AdminDashboard;
import com.tejgroups.SudhirClasses.PushNotification.MyFirebaseMessagingService;
import com.tejgroups.SudhirClasses.PushNotification.SharedPrefManager;
import com.tejgroups.SudhirClasses.StaffModule.StaffMainPage;
import com.tejgroups.SudhirClasses.Views.FirstPage;
import com.tejgroups.SudhirClasses.Views.NotificationListActivity;

public class Splash extends AppCompatActivity {

    SharedPreferences prefs;
    TextView tx;
    ImageView img;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,//hiding action bar when class is extended with Activity
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash);

        prefs = getSharedPreferences("testapp", MODE_PRIVATE);
        final String username = prefs.getString("username", "");
        final String login_role=prefs.getString("login_role","");
        Log.e("userName", username);

        FirebaseInstanceId.getInstance().getInstanceId()
                .addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
                    @Override
                    public void onComplete(Task<InstanceIdResult> task) {
                        if (!task.isSuccessful()) {
                            Log.w("FCM", "getInstanceId failed", task.getException());
                            return;
                        }
                        String token = task.getResult().getToken();
                        Log.d("FCM", "FCM token: " + token);
                        SharedPrefManager.getInstance(getApplicationContext()).saveDeviceToken(token);
                    }
                });
        //==========================================================================================================================

        tx = (TextView) findViewById(R.id.textView);
        img = (ImageView) findViewById(R.id.imageView);

        //==========setting fade animation to image and text on splash screen=======================================================
        Thread timer = new Thread() {
            public void run() {
                try {
                    Animation animation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade);
                    tx.startAnimation(animation);
                    img.startAnimation(animation);
                    sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        };
        timer.start();
        //============================================================================================================================
        //================================Handler is used to call activity after 3.5 second(3500 ms)===================================
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                if (username != null && !username.isEmpty()) {//checking if username is empty
                    String routedScreen = getIntent() != null
                            ? getIntent().getStringExtra(MyFirebaseMessagingService.EXTRA_SCREEN)
                            : null;
                    String routedBroadcastId = getIntent() != null
                            ? getIntent().getStringExtra(MyFirebaseMessagingService.EXTRA_BROADCAST_ID)
                            : null;
                    if (routedBroadcastId == null && getIntent() != null) {
                        routedBroadcastId = getIntent().getStringExtra("id");
                    }

                    boolean routeToNotifications = routedBroadcastId != null
                            || "BroadcastDetails".equalsIgnoreCase(routedScreen);

                    if(login_role.equalsIgnoreCase("admin"))
                    {
                        Intent intent = new Intent(Splash.this, AdminDashboard.class);
                        startActivity(intent);
                        finish();
                    }
                    else if(login_role.equals("staff"))
                    {
                        Intent intent = new Intent(Splash.this, StaffMainPage.class);
                        intent.putExtra("USERNAME", username);
                        startActivity(intent);
                        finish();
                    }
                    else {
                        Intent intent = new Intent(Splash.this, MainActivity.class);
                        intent.putExtra("USERNAME", username);
                        startActivity(intent);
                        if (routeToNotifications) {
                            Intent notif = new Intent(Splash.this, NotificationListActivity.class);
                            if (routedBroadcastId != null) {
                                notif.putExtra(NotificationListActivity.EXTRA_HIGHLIGHT_BROADCAST_ID, routedBroadcastId);
                            }
                            startActivity(notif);
                        }
                        finish();
                    }
                } else {//if username is empty
                /* Create an Intent that will start the Menu-Activity. */
                    Intent mainIntent = new Intent(Splash.this, FirstPage.class);
                    Splash.this.startActivity(mainIntent);
                    Splash.this.finish();
                }
            }
        }, 3500);
        //============================================================================================================================
    }
}
