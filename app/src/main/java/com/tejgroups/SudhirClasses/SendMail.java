package com.tejgroups.SudhirClasses;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.widget.Toast;
 
import java.util.Properties;
 
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import com.tejgroups.SudhirClasses.Pojo.Config;

/**
 * Created by Belal on 10/30/2015.
 */
 
//Class is extending AsyncTask because this class is going to perform a networking operation
public class SendMail extends AsyncTask<Void,Void,Void> {
 
    //Declaring Variables
    private Context context;
    private Session session;
 
    //Information to send email
    private String email;
    private String subject;
    private String message;
    private String mail_id;
    //Progressdialog to show while sending email
    private ProgressDialog progressDialog;
 
    //Class Constructor
    public SendMail(Context context, String email, String subject, String message ,String mail_id){
        //Initializing variables
        this.context = context;
        this.email = email;
        this.subject = subject;
        this.message = message;
        this.mail_id=mail_id;
    }
 
    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        //Showing progress dialog while sending email
        progressDialog = ProgressDialog.show(context,"Sending message","Please wait...",false,false);
    }
 
    @Override
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
        //Dismissing the progress dialog
        progressDialog.dismiss();
        //Showing a success message
        Toast.makeText(context,"Message Sent",Toast.LENGTH_LONG).show();

        String body="Thank you for contacting Sudhir Classes \nWe will get back to you soon. \n\n\nRespected Sir/Madam, \nWith this mail, \nIf you have any further questions or comments regarding this matter, please feel free to discuss it with us. \nThanks and Regards, \nSudhir Classes\n(997006956656)";

        ResponseMail sm = new ResponseMail(context, mail_id , "Thank You for contacting us.",body);

        //Executing sendmail to send email
        sm.execute();

    }
 
    @Override
    protected Void doInBackground(Void... params) {
        //Creating properties
        Properties props = new Properties();
 
        //Configuring properties for gmail
        //If you are not using gmail you may need to change the values
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.socketFactory.port", "465");
        props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.port", "465");
 
        //Creating a new session
        session = Session.getDefaultInstance(props,
                new javax.mail.Authenticator() {
                    //Authenticating the password
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(Config.EMAIL, Config.PASSWORD);
                    }
                });
 
        try {
            //Creating MimeMessage object
            MimeMessage mm = new MimeMessage(session);
 
            //Setting sender address
            mm.setFrom(new InternetAddress(Config.EMAIL));
            //Adding receiver
            mm.addRecipient(Message.RecipientType.TO, new InternetAddress(email));
            //Adding subject
            mm.setSubject(subject);
            //Adding message
            mm.setText(message);
 
            //Sending email
            Transport.send(mm);
 
        } catch (MessagingException e) {
            e.printStackTrace();
        }
        return null;
    }
}