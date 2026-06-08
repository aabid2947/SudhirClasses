package com.tejgroups.SudhirClasses;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.RequiresApi;
import android.widget.Button;

public class MyUtility {
    private static MyUtility obj = null;

    private MyUtility() {

    }

    public static MyUtility getObj() {
        if (obj == null)
            obj = new MyUtility();
        return obj;
    }

    public void showExitAlert(final Context mContext) {

        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);

        builder.setMessage("Do you want to close this application?")
                .setCancelable(false)
                .setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        ((Activity) mContext).finishAffinity();
                        System.exit(0);
                        //android.os.Process.killProcess(android.os.Process.myPid());
                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                });

        AlertDialog alert = builder.create();
        alert.setTitle("Sudhir Classes");//setting title for Alert dialogue box
        alert.show();
        Button b = alert.getButton(DialogInterface.BUTTON_NEGATIVE);
        Button a = alert.getButton(DialogInterface.BUTTON_POSITIVE);
      //  Button c = alert.getButton(DialogInterface.BUTTON_NEUTRAL);

        if ((b != null) || (a != null)) {
            a.setTextColor(Color.BLACK);
            b.setTextColor(Color.BLACK);
           // c.setTextColor(Color.BLACK);
        }
    }


    public void redirect_to_playstore(final Context mContext) {
        Intent check_for_updates = new Intent();
        check_for_updates.setAction(Intent.ACTION_VIEW);
        check_for_updates.addCategory(Intent.CATEGORY_BROWSABLE);
        check_for_updates.setData(Uri.parse("https://play.google.com/store/apps/details?id=in.tejgroups.pioneernews"));
        mContext.startActivity(check_for_updates);
    }

    public void share_app(final Context mContext){
        Intent sharingIntent = new Intent(Intent.ACTION_SEND);
        sharingIntent.setType("text/plain");
        String shareBody = "http://www.konkansamwad.com/Share.html";
        sharingIntent.putExtra(Intent.EXTRA_SUBJECT, "Tej Payroll");
        sharingIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
        mContext.startActivity(Intent.createChooser(sharingIntent, "Share via"));
    }


    public boolean appInstalledOrNot(String uri, final Context mContext) {
        PackageManager pm = mContext.getPackageManager();
        boolean app_installed;
        try {
            pm.getPackageInfo(uri, PackageManager.GET_ACTIVITIES);
            app_installed = true;
            //   Toast.makeText(mContext.getApplicationContext(), "Whatsapp is installed", Toast.LENGTH_SHORT).show();
        }
        catch (PackageManager.NameNotFoundException e) {
            app_installed = false;
            //  Toast.makeText(mContext.getApplicationContext(), "Whatsapp is not installed", Toast.LENGTH_SHORT).show();
        }
        return app_installed;
    }

    public void install_whatsapp(final Context mContext) {

        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        // builder.setMessage("alert") .setTitle("kkkkk");

        builder.setMessage("Install app")
                .setCancelable(true)
                .setNegativeButton("OK", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                });

        AlertDialog alert = builder.create();
        alert.setTitle("Tej Payroll");//setting title for Alert dialogue box
        alert.show();
        Button b = alert.getButton(DialogInterface.BUTTON_NEGATIVE);


        if ((b != null)) {
            b.setTextColor(Color.BLACK);
        }
    }

    public void showLogoutAlert(final Context mContext) {

        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);

        builder.setMessage("Are you sure to Logout?")
                .setIcon(R.drawable.logo)
                .setCancelable(false)
                .setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        ((Activity) mContext).finishAffinity();
                        System.exit(0);
                        //android.os.Process.killProcess(android.os.Process.myPid());
                    }
                })
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                });

        AlertDialog alert = builder.create();
        alert.setTitle("Tej Payroll");//setting title for Alert dialogue box
        alert.show();
        Button b = alert.getButton(DialogInterface.BUTTON_NEGATIVE);
        Button a = alert.getButton(DialogInterface.BUTTON_POSITIVE);
        //  Button c = alert.getButton(DialogInterface.BUTTON_NEUTRAL);

        if ((b != null) || (a != null)) {
            a.setTextColor(Color.BLACK);
            b.setTextColor(Color.BLACK);
            // c.setTextColor(Color.BLACK);
        }
    }


}
