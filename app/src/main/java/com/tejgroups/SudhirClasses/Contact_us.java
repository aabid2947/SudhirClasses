package com.tejgroups.SudhirClasses;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class Contact_us extends AppCompatActivity {

    EditText name_edt, mob_edt,sub_edt,msg_edt;
    String name,mob,sub,message;
    Button send;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("  Contact Us");

        name_edt=(EditText)findViewById(R.id.name);
        mob_edt=(EditText)findViewById(R.id.mob);
        sub_edt=(EditText)findViewById(R.id.subject);
        msg_edt=(EditText)findViewById(R.id.message);

        send=(Button)findViewById(R.id.submit);
        send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendEmail();
            }
        });
    }

    protected void sendEmail() {
        String email ="swapnali@tejgroups.in";
        name= name_edt.getText().toString();
        mob=mob_edt.getText().toString();
        sub=sub_edt.getText().toString();
        message=msg_edt.getText().toString();
        String subject = "New Enquiry from "+name;

        String total_msg= "Name - "+name+"\n Mobile No - "+mob+ "\n Email Id -"+sub+ "\n Message - "+message;

      /*  Intent emailIntent = new Intent(android.content.Intent.ACTION_SENDTO);
        emailIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        //emailIntent.setType("plain/text");
        emailIntent.setClassName("com.google.android.gm", "com.google.android.gm.ComposeActivityGmail");
        emailIntent.putExtra(android.content.Intent.EXTRA_EMAIL, new String[]{email});
        emailIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, sub);
        emailIntent.putExtra(android.content.Intent.EXTRA_TEXT, total_msg);
        startActivity(emailIntent);*/

      //  GMailSender gm=new GMailSender(this);

      //  gm.sendMail(sub,total_msg,"gorule.nisha.ng@gmail.com",gm.getToken(),email);

        //Creating SendMail object
        Spanned class_name= Html.fromHtml("<b>Sudhir Classes </b> <br>(9925663654632)");
        String ss=class_name.toString();

      //  Toast.makeText(getApplicationContext(),ss,Toast.LENGTH_LONG).show();
        SendMail sm = new SendMail(this, email, subject, total_msg ,sub);

        //Executing sendmail to send email
        sm.execute();

        name_edt.setText("");
        mob_edt.setText("");
        sub_edt.setText("");
        msg_edt.setText("");
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case android.R.id.home:
                onBackPressed();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

}
