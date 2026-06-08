package com.tejgroups.SudhirClasses.AdminModule;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AlertDialog;
import android.view.View;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.Toast;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.tejgroups.SudhirClasses.AdminModule.Fragments.DataManagement.DailyAttendance;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.DataManagement.SendMessage;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.DataManagement.StudAddmissionList;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.DataManagement.StudHomework;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.DataManagement.StudNotification;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.DataManagement.UploadQuestionPaper;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.BatchMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.BoardMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.ClassMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.CounsellerMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.DefaultFee;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.ExpenseMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.HolidayMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.MediumMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.SubjectMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.TemplateMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Masters.UserMaster;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.Admission;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.Attendance;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.AttendanceReport;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.CollectionReport;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Dashboard;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.Enquiries;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.Fees;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.StaffDetails;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.StudAcademicReport;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.StudLoginDetails;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.QuickLinks.TestExam;
import com.tejgroups.SudhirClasses.AdminModule.Fragments.Timetable.Timetable;
import com.tejgroups.SudhirClasses.MyUtility;
import com.tejgroups.SudhirClasses.R;
import com.tejgroups.SudhirClasses.Views.FirstPage;

public class AdminDashboard extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    Context context=this;
    ArrayList<String> listDataHeader;
    HashMap<String,List<String>> listDataChild;
    ExpandableListView expListView;
    ExpandListAdapter listAdapter;
    private MyUtility myUtility;
    FrameLayout frameLayout;
    SessionManager session;
    DrawerLayout drawer;
    String contact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        session = new SessionManager(getApplicationContext());

        expListView=(ExpandableListView)findViewById(R.id.left_drawer);
        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        frameLayout=(FrameLayout)findViewById(R.id.frame_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.setDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        enableExpandableList();

        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        ft.replace(R.id.frame_layout, new Dashboard());
        ft.commit();
        myUtility = MyUtility.getObj();

        //  login("admin","1234");
    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            myUtility.showExitAlert(context);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.admin_dashboard, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();
        //noinspection SimplifiableIfStatement
        if (id == R.id.contact_no) {
            Intent intent = new Intent(getApplicationContext(), Main2Activity.class);
            startActivity(intent);
        }
        else if (id == R.id.about_us) {
                Intent intent=new Intent(getApplicationContext(),AddAboutUs.class);
                startActivity(intent);

        }else if(id==R.id.logout)
        {
            AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                    context);
            alertDialogBuilder.setMessage("Are you sure to Logout?");
            alertDialogBuilder
                    .setCancelable(false)
                    .setPositiveButton("Yes",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog,int id) {

                                    SharedPreferences sp=getSharedPreferences("testapp",MODE_PRIVATE);
                                    SharedPreferences.Editor e=sp.edit();
                                    e.clear();
                                    e.commit();

                                    SharedPreferences preference1 = getSharedPreferences("notification", MODE_PRIVATE);
                                    SharedPreferences.Editor editor = preference1.edit();

                                    editor.clear();
                                    editor.commit();

                                    startActivity(new Intent(AdminDashboard.this,FirstPage.class));
                                    finish();   //finish current activity

                                }
                            })
                    .setNegativeButton("No",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });

            AlertDialog alertDialog = alertDialogBuilder.create();
            alertDialog.show();
        }

        return super.onOptionsItemSelected(item);
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.nav_camera) {
            // Handle the camera action
        } else if (id == R.id.nav_gallery) {

        } else if (id == R.id.nav_slideshow) {

        } else if (id == R.id.nav_manage) {

        } else if (id == R.id.nav_share) {

        } else if (id == R.id.nav_send) {

        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }


    private void enableExpandableList() {

        prepareListData();
        listAdapter = new ExpandListAdapter(this, listDataHeader, listDataChild);
        // setting list adapter
        expListView.setAdapter(listAdapter);

        expListView.setOnGroupClickListener(new ExpandableListView.OnGroupClickListener() {

            @Override
            public boolean onGroupClick(ExpandableListView parent, View v,
                                        int groupPosition, long id) {


                if(listDataHeader.get(groupPosition).equals("Dashboard"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new Dashboard());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                    return  true;
                }
                return false;
            }
        });
        // Listview Group expanded listener
        expListView.setOnGroupExpandListener(new ExpandableListView.OnGroupExpandListener() {

            @Override
            public void onGroupExpand(int groupPosition) {

            }
        });

        // Listview Group collasped listener
        expListView.setOnGroupCollapseListener(new ExpandableListView.OnGroupCollapseListener() {

            @Override
            public void onGroupCollapse(int groupPosition) {


            }
        });

        // Listview on child click listener
        expListView.setOnChildClickListener(new ExpandableListView.OnChildClickListener() {

            @Override
            public boolean onChildClick(ExpandableListView parent, View v,
                                        int groupPosition, int childPosition, long id) {

                if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Enquiries"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new Enquiries());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }

                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Admission"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new Admission());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Staff Details"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new StaffDetails());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Fees"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new Fees());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }

                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Attendance"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new Attendance());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Test/Exam"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new TestExam());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Attendance Report"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new AttendanceReport());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Total Collection Report"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new CollectionReport());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Student Academic Report"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new StudAcademicReport());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Student Login Details"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new StudLoginDetails());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }

                if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Counseller Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new CounsellerMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }

                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Board Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new BoardMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Medium Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new MediumMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }

                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Class Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new ClassMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }

                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Batch Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new BatchMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Subject Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new SubjectMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }

                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Default Fee Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new DefaultFee());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Template Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new TemplateMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Expense Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new ExpenseMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Holiday Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new HolidayMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);

                }

                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("User Master"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new UserMaster());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Timetable"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new Timetable());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Student Homework"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new StudHomework());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Student Daily Attendance"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new DailyAttendance());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Student Admission List"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new StudAddmissionList());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Send Message"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new SendMessage());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Student Notification"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new StudNotification());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }
                else if(listDataChild.get(listDataHeader.get(groupPosition)).get(childPosition).equals("Upload Question Paper"))
                {
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                    ft.replace(R.id.frame_layout, new UploadQuestionPaper());
                    ft.commit();
                    drawer.closeDrawer(GravityCompat.START);
                }

                return false;
            }
        });
    }


    private void prepareListData() {

        listDataHeader = new ArrayList<String>();
        listDataChild = new HashMap<String, List<String>>();

        // Adding child data
        listDataHeader.add("Dashboard");
        listDataHeader.add("Quick Links");
        listDataHeader.add("Masters");
        listDataHeader.add("Timetable");
        listDataHeader.add("Data Management");

        // Adding child
        List<String> first=new ArrayList<>();
        first.add("Enquiries");
        first.add("Admission");
        first.add("Staff Details");
        first.add("Fees");
        first.add("Attendance");
        first.add("Test/Exam");
        first.add("Attendance Report");
        first.add("Total Collection Report");
        first.add("Student Academic Report");
        first.add("Student Login Details");

        List<String> second = new ArrayList<String>();
        second.add("Counseller Master");
        second.add("Board Master");
        second.add("Medium Master");
        second.add("Class Master");
        second.add("Batch Master");
        second.add("Subject Master");
        second.add("Default Fee Master");
        second.add("Template Master");
        second.add("Expense Master");
        second.add("Holiday Master");
        second.add("User Master");

        List<String> third = new ArrayList<String>();
        third.add("Timetable");

        List<String> forth = new ArrayList<String>();
        forth.add("Student Homework");
        forth.add("Student Daily Attendance");
        forth.add("Student Admission List");
        forth.add("Send Message");
        forth.add("Student Notification");
        forth.add("Upload Question Paper");
        forth.add("Change Password");

        listDataChild.put(listDataHeader.get(1), first); // Header, Child data
        listDataChild.put(listDataHeader.get(2), second); // Header, Child data
        listDataChild.put(listDataHeader.get(3), third);
        listDataChild.put(listDataHeader.get(4), forth);

    }


    private boolean isValidMobile(String phone) {
        return android.util.Patterns.PHONE.matcher(phone).matches();
    }


    private void addContactNo(final String contact_no) {

        class SendPostReqAsyncTask extends AsyncTask<String, Void, String> {
            @Override
            protected String doInBackground(String... params) {

                InputStream is = null;
                String result = null;

                List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();

                nameValuePairs.add(new BasicNameValuePair("contact_no", contact_no));

                try {
                    HttpClient httpClient = new DefaultHttpClient();

                    HttpPost httpPost = new HttpPost("https://sudhirclasses.tejitsolutions.com/webservices/add_contact_no.php");

                    httpPost.setEntity(new UrlEncodedFormEntity(nameValuePairs));

                    HttpResponse httpResponse = httpClient.execute(httpPost);

                    HttpEntity httpEntity = httpResponse.getEntity();
                    //   recyclerViewadapter.notifyDataSetChanged();


                    is = httpEntity.getContent();


                    BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"), 8);
                    StringBuilder sb = new StringBuilder();

                    String line = null;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line + "\n");
                    }
                    result = sb.toString();
                } catch (ClientProtocolException e) {
                    e.printStackTrace();
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return result;
            }

            @Override
            protected void onPostExecute(String result) {

                super.onPostExecute(result);
                String resp=result.trim();

                Toast.makeText(getApplicationContext(),resp,Toast.LENGTH_LONG).show();

            }
        }

        SendPostReqAsyncTask sendPostReqAsyncTask = new SendPostReqAsyncTask();

        sendPostReqAsyncTask.execute(contact);
    }


}
