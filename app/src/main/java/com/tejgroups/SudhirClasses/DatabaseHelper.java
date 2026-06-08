package com.tejgroups.SudhirClasses;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Created by Belal on 1/27/2017.
 */
public class DatabaseHelper extends SQLiteOpenHelper {
 
    //Constants for Database name, table name, and column names
    public static final String DB_NAME = "NamesDB";
    public static final String TABLE_NAME = "names4";
    public static final String TABLE_NAME_TESTMARK = "testmarks4";
    public static final String TABLE_NAME_FEES = "fee4";
    public static final String TABLE_NAME_EXAM_TIME = "exam_timetable4";
    public static final String TABLE_NAME_TIMETABLE = "timetable2";
    public static final String TABLE_NAME_QUES_PAPER = "question_paper2";
    public static final String TABLE_NAME_NEW_HOMEWORK = "new_homework2";
    public static final String TABLE_NAME_HOMEWORK_REMARK = "homework_remark2";
    public static final String TABLE_NAME_PROFILE = "profile";

    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_STATUS = "status";

    public static final String COLUMN_TESTMARK1 = "subject_student";
    public static final String COLUMN_TESTMARK2 = "number1_date";
    public static final String COLUMN_TESTMARK3 = "number2_totalMarks";
    public static final String COLUMN_TESTMARK4 = "number3_GainedMarks";
    public static final String COLUMN_TESTMARK5 = "number5";
    public static final String COLUMN_TESTMARK6 = "chapter";

    public static final String COLUMN_FEES1 = "date_fees";
    public static final String COLUMN_FEES2 = "total_amt";
    public static final String COLUMN_FEES3 = "discount1";
    public static final String COLUMN_FEES4 = "paid_amt";
    public static final String COLUMN_FEES5 = "rem";

    public static final String COLUMN_EXAM_TEST1 = "sub_name";
    public static final String COLUMN_EXAM_TEST2 = "test_date";
    public static final String COLUMN_EXAM_TEST3 = "max_marks";
    public static final String COLUMN_EXAM_TEST4 = "cut_of_marks";

    public static final String COLUMN_TIMETABLE1 = "f_date";
    public static final String COLUMN_TIMETABLE2 = "t_date";
    public static final String COLUMN_TIMETABLE3 = "teacher";
    public static final String COLUMN_TIMETABLE4 = "sub";
    public static final String COLUMN_TIMETABLE5 = "mon";
    public static final String COLUMN_TIMETABLE6 = "tues";
    public static final String COLUMN_TIMETABLE7 = "wed";
    public static final String COLUMN_TIMETABLE8 = "thur";
    public static final String COLUMN_TIMETABLE9 = "fri";
    public static final String COLUMN_TIMETABLE10 = "sat";
    public static final String COLUMN_TIMETABLE11 = "sun";

    public static final String COLUMN_QUES_PAPER1 = "file_path";
    public static final String COLUMN_QUES_PAPER2 = "title";

    public static final String COLUMN_NEW_HOMEWORK1 = "homework_file_path";
    public static final String COLUMN_NEW_HOMEWORK2 = "subject_name";
    public static final String COLUMN_NEW_HOMEWORK3 = "description";

    public static final String COLUMN_HOMEWORK_REMARK1 = "homework_file_path1";
    public static final String COLUMN_HOMEWORK_REMARK2 = "subject_name";
    public static final String COLUMN_HOMEWORK_REMARK3 = "description";
    public static final String COLUMN_HOMEWORK_REMARK4 = "homework_status";
    public static final String COLUMN_HOMEWORK_REMARK5 = "remark";

    public static final String COLUMN_PROFILE1 = "p_roll_no";
    public static final String COLUMN_PROFILE2 = "p_name";
    public static final String COLUMN_PROFILE3 = "p_gender";
    public static final String COLUMN_PROFILE4 = "p_dob";

    //database version
    private static final int DB_VERSION = 5;

   private static final String sql = "CREATE TABLE " + TABLE_NAME
            + "(" + COLUMN_ID +
            " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_NAME +
            " VARCHAR, " + COLUMN_STATUS +
            " TINYINT);";

   private static final String sql1 = "CREATE TABLE " + TABLE_NAME_TESTMARK
            + "(" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_TESTMARK1 + " VARCHAR, "
            + COLUMN_TESTMARK2 + " VARCHAR, "
            + COLUMN_TESTMARK3 + " VARCHAR, "
            + COLUMN_TESTMARK4 + " VARCHAR, "
            + COLUMN_TESTMARK5 + " VARCHAR, "
            + COLUMN_TESTMARK6 + " VARCHAR, "
            + COLUMN_STATUS + " TINYINT);";


   private static final String sql2 = "CREATE TABLE " + TABLE_NAME_FEES
            + "(" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_FEES1 + " VARCHAR, "
            + COLUMN_FEES2 + " VARCHAR, "
            + COLUMN_FEES3 + " VARCHAR, "
            + COLUMN_FEES4 + " VARCHAR, "
            + COLUMN_FEES5 + " VARCHAR, "
            + COLUMN_STATUS + " TINYINT);";

   private static final String sql3 = "CREATE TABLE " + TABLE_NAME_EXAM_TIME
            + "(" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_EXAM_TEST1 + " VARCHAR, "
            + COLUMN_EXAM_TEST2 + " VARCHAR, "
            + COLUMN_EXAM_TEST3 + " VARCHAR, "
            + COLUMN_EXAM_TEST4 + " VARCHAR, "
            + COLUMN_STATUS + " TINYINT);";

   private static final String sql4 = "CREATE TABLE " + TABLE_NAME_TIMETABLE
            + "(" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_TIMETABLE1 + " VARCHAR, "
            + COLUMN_TIMETABLE2 + " VARCHAR, "
            + COLUMN_TIMETABLE3 + " VARCHAR, "
            + COLUMN_TIMETABLE4 + " VARCHAR, "
            + COLUMN_TIMETABLE5 + " VARCHAR, "
            + COLUMN_TIMETABLE6 + " VARCHAR, "
            + COLUMN_TIMETABLE7 + " VARCHAR, "
            + COLUMN_TIMETABLE8 + " VARCHAR, "
            + COLUMN_TIMETABLE9 + " VARCHAR, "
            + COLUMN_TIMETABLE10 + " VARCHAR, "
            + COLUMN_TIMETABLE11 + " VARCHAR, "
            + COLUMN_STATUS + " TINYINT);";

   private static final String sql5 = "CREATE TABLE " + TABLE_NAME_QUES_PAPER
            + "(" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_QUES_PAPER1 + " VARCHAR, "
            + COLUMN_QUES_PAPER2 + " VARCHAR, "
            + COLUMN_STATUS + " TINYINT);";

   private static final String sql6 = "CREATE TABLE " + TABLE_NAME_NEW_HOMEWORK
            + "(" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_NEW_HOMEWORK1 + " VARCHAR, "
            + COLUMN_NEW_HOMEWORK2 + " VARCHAR, "
            + COLUMN_NEW_HOMEWORK3 + " VARCHAR, "
            + COLUMN_STATUS + " TINYINT);";

   private static final String sql7 = "CREATE TABLE " + TABLE_NAME_HOMEWORK_REMARK
            + "(" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_HOMEWORK_REMARK1 + " VARCHAR, "
            + COLUMN_HOMEWORK_REMARK2 + " VARCHAR, "
            + COLUMN_HOMEWORK_REMARK3 + " VARCHAR, "
            + COLUMN_HOMEWORK_REMARK4+ " VARCHAR, "
            + COLUMN_HOMEWORK_REMARK5 + " VARCHAR, "
            + COLUMN_STATUS + " TINYINT);";

   private static final String sql8 = "CREATE TABLE " + TABLE_NAME_PROFILE
            + "(" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_PROFILE1 + " VARCHAR, "
            + COLUMN_PROFILE2 + " VARCHAR, "
            + COLUMN_PROFILE3 + " VARCHAR, "
            + COLUMN_PROFILE4+ " VARCHAR, "
            + COLUMN_STATUS + " TINYINT);";

    //Constructor 
    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }
 
    //creating the database 
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(sql);
        db.execSQL(sql1);
        db.execSQL(sql2);
        db.execSQL(sql3);
        db.execSQL(sql4);
        db.execSQL(sql5);
        db.execSQL(sql6);
        db.execSQL(sql7);
        db.execSQL(sql8);
    }
 
    //upgrading the database 
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        String sql = "DROP TABLE IF EXISTS Persons";
        db.execSQL(sql);
        onCreate(db);
    }
 
    /*
    * This method is taking two arguments
    * first one is the name that is to be saved
    * second one is the status
    * 0 means the name is synced with the server
    * 1 means the name is not synced with the server
    * */
   public boolean addName(String name, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
 
        contentValues.put(COLUMN_NAME, name);
        contentValues.put(COLUMN_STATUS, status);

        db.insert(TABLE_NAME, null, contentValues);
        db.close();
        return true;
   }

   public boolean addTestmarks(String subject_student, String number1_date,String number2_totalMarks, String number3_GainedMarks, String number5, int status, String chapter) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(COLUMN_TESTMARK1, subject_student);
        contentValues.put(COLUMN_TESTMARK2, number1_date);
        contentValues.put(COLUMN_TESTMARK3, number2_totalMarks);
        contentValues.put(COLUMN_TESTMARK4, number3_GainedMarks);
        contentValues.put(COLUMN_TESTMARK5, number5);
        contentValues.put(COLUMN_STATUS, status);
        contentValues.put(COLUMN_TESTMARK6, chapter);

        db.insert(TABLE_NAME_TESTMARK, null, contentValues);
        db.close();
        return true;
   }

   public boolean addFees(String date_fees, String total_amt,String discount1, String paid_amt, String rem, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(COLUMN_FEES1, date_fees);
        contentValues.put(COLUMN_FEES2, total_amt);
        contentValues.put(COLUMN_FEES3, discount1);
        contentValues.put(COLUMN_FEES4, paid_amt);
        contentValues.put(COLUMN_FEES5, rem);
        contentValues.put(COLUMN_STATUS, status);

        db.insert(TABLE_NAME_FEES, null, contentValues);
        db.close();
        return true;
   }

   public boolean addExamTime(String sub_name, String test_date,String max_marks, String cut_of_marks, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(COLUMN_EXAM_TEST1, sub_name);
        contentValues.put(COLUMN_EXAM_TEST2, test_date);
        contentValues.put(COLUMN_EXAM_TEST3, max_marks);
        contentValues.put(COLUMN_EXAM_TEST4, cut_of_marks);
        contentValues.put(COLUMN_STATUS, status);

        db.insert(TABLE_NAME_EXAM_TIME, null, contentValues);
        db.close();
        return true;
   }

   public boolean addTimetable(String f_date,String t_date,String teacher,String sub,String mon,String tues,String wed,String thur,String fri,String sat,String sun, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(COLUMN_TIMETABLE1, f_date);
        contentValues.put(COLUMN_TIMETABLE2, t_date);
        contentValues.put(COLUMN_TIMETABLE3, teacher);
        contentValues.put(COLUMN_TIMETABLE4, sub);
        contentValues.put(COLUMN_TIMETABLE5, mon);
        contentValues.put(COLUMN_TIMETABLE6, tues);
        contentValues.put(COLUMN_TIMETABLE7, wed);
        contentValues.put(COLUMN_TIMETABLE8, thur);
        contentValues.put(COLUMN_TIMETABLE9, fri);
        contentValues.put(COLUMN_TIMETABLE10, sat);
        contentValues.put(COLUMN_TIMETABLE11, sun);
        contentValues.put(COLUMN_STATUS, status);

        db.insert(TABLE_NAME_TIMETABLE, null, contentValues);
        db.close();
        return true;
   }

    public boolean addQuesPaper(String title, String filepath, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(COLUMN_QUES_PAPER1, title);
        contentValues.put(COLUMN_QUES_PAPER2, filepath);
        contentValues.put(COLUMN_STATUS, status);

        db.insert(TABLE_NAME_QUES_PAPER, null, contentValues);
        db.close();
        return true;
    }

    public boolean addNewHomework(String sub_name, String filepath,String desc, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(COLUMN_NEW_HOMEWORK1, sub_name);
        contentValues.put(COLUMN_NEW_HOMEWORK2, filepath);
        contentValues.put(COLUMN_NEW_HOMEWORK3, desc);
        contentValues.put(COLUMN_STATUS, status);

        db.insert(TABLE_NAME_NEW_HOMEWORK, null, contentValues);
        db.close();
        return true;
    }

    public boolean addHomeworkRemark(String sub_name, String filepath,String desc,String homework_status,String remark, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(COLUMN_HOMEWORK_REMARK1, sub_name);
        contentValues.put(COLUMN_HOMEWORK_REMARK2, filepath);
        contentValues.put(COLUMN_HOMEWORK_REMARK3, desc);
        contentValues.put(COLUMN_HOMEWORK_REMARK4, homework_status);
        contentValues.put(COLUMN_HOMEWORK_REMARK5, remark);
        contentValues.put(COLUMN_STATUS, status);

        db.insert(TABLE_NAME_HOMEWORK_REMARK, null, contentValues);
        db.close();
        return true;
    }

    public boolean addProfile(String rollno, String name,String gender,String dob, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(COLUMN_PROFILE1, rollno);
        contentValues.put(COLUMN_PROFILE2, name);
        contentValues.put(COLUMN_PROFILE3, gender);
        contentValues.put(COLUMN_PROFILE4, dob);
        contentValues.put(COLUMN_STATUS, status);

        db.insert(TABLE_NAME_PROFILE, null, contentValues);
        db.close();
        return true;
    }

    /*
    * This method taking two arguments
    * first one is the id of the name for which
    * we have to update the sync status 
    * and the second one is the status that will be changed
    * */
    public boolean updateNameStatus(int id, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_STATUS, status);
        db.update(TABLE_NAME, contentValues, COLUMN_ID + "=" + id, null);
        db.close();
        return true;
    }
    /*
    * this method will give us all the name stored in sqlite 
    * */
    public Cursor getNames() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME + " ORDER BY " + COLUMN_ID + " ASC;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }

    public Cursor getTestMarks() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME_TESTMARK + " ORDER BY " + COLUMN_ID + " ASC;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }

    public Cursor getFees() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME_FEES + " ORDER BY " + COLUMN_ID + " ASC;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }

    public Cursor getExamTime() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME_EXAM_TIME + " ORDER BY " + COLUMN_ID + " ASC;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }
    public Cursor getTimetable() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME_TIMETABLE + " ORDER BY " + COLUMN_ID + " ASC;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }
    public Cursor getQuesPaper() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME_QUES_PAPER + " ORDER BY " + COLUMN_ID + " ASC;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }
    public Cursor getNewHomework() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME_NEW_HOMEWORK + " ORDER BY " + COLUMN_ID + " ASC;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }
    public Cursor getHomeworkRemark() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME_HOMEWORK_REMARK + " ORDER BY " + COLUMN_ID + " ASC;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }
    public Cursor getProfile() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME_PROFILE + " ORDER BY " + COLUMN_ID + " ASC;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }


    public void DeleteNames() {
        SQLiteDatabase db = this.getWritableDatabase(); // helper is object extends SQLiteOpenHelper
        db.delete(TABLE_NAME, null, null);
    }
    public void DeleteTestmarks() {
        SQLiteDatabase db = this.getWritableDatabase(); // helper is object extends SQLiteOpenHelper
        db.delete(TABLE_NAME_TESTMARK, null, null);
    }

    public void DeleteFees() {
        SQLiteDatabase db = this.getWritableDatabase(); // helper is object extends SQLiteOpenHelper
        db.delete(TABLE_NAME_FEES, null, null);
    }
    public void DeleteExamTime() {
        SQLiteDatabase db = this.getWritableDatabase(); // helper is object extends SQLiteOpenHelper
        db.delete(TABLE_NAME_EXAM_TIME, null, null);
    }
    public void DeleteTimetable() {
        SQLiteDatabase db = this.getWritableDatabase(); // helper is object extends SQLiteOpenHelper
        db.delete(TABLE_NAME_EXAM_TIME, null, null);
    }
    public void DeleteQuesPaper() {
        SQLiteDatabase db = this.getWritableDatabase(); // helper is object extends SQLiteOpenHelper
        db.delete(TABLE_NAME_QUES_PAPER, null, null);
    }
    public void DeleteNewHomework() {
        SQLiteDatabase db = this.getWritableDatabase(); // helper is object extends SQLiteOpenHelper
        db.delete(TABLE_NAME_NEW_HOMEWORK, null, null);
    }
    public void DeleteHomeworkRemark() {
        SQLiteDatabase db = this.getWritableDatabase(); // helper is object extends SQLiteOpenHelper
        db.delete(TABLE_NAME_HOMEWORK_REMARK, null, null);
    }
    public void DeleteProfile() {
        SQLiteDatabase db = this.getWritableDatabase(); // helper is object extends SQLiteOpenHelper
        db.delete(TABLE_NAME_PROFILE, null, null);
    }
    /*
    * this method is for getting all the unsynced name
    * so that we can sync it with database 
    * */
    public Cursor getUnsyncedNames() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_STATUS + " = 0;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }
    public Cursor getUnsyncedTestMarks() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM " + TABLE_NAME_TESTMARK + " WHERE " + COLUMN_STATUS + " = 0;";
        Cursor c = db.rawQuery(sql, null);
        return c;
    }
}