package com.tejgroups.SudhirClasses;

public class Name {
    private String name,file,desc,homework_status,remark,name1,file1,desc1,rough,p_name,p_rollno,p_gender;
    private String subject_student;
    private String number1_date;
    private String number2_totalMarks;
    private String number3_GainedMarks;
    private String number5;
    private String subject;
    private int status;
    private String chapter;
 
    public Name(String name, int status) {
        this.name = name;
        this.status = status;
    }
    public Name(String name,String file, int status) {
        this.name = name;
        this.file=file;
        this.status = status;
    }
    public Name(String name,String file,String desc, int status) {
        this.name = name;
        this.file=file;
        this.desc=desc;
        this.status = status;
    }

    public Name(String name,String file,String desc,String homework_status,String remark,String rough, int status) {
        this.name1 = name;
        this.file1=file;
        this.desc1=desc;
        this.homework_status=homework_status;
        this.remark=remark;
        this.rough=rough;
        this.status = status;
    }
    public Name(String subject_student,String number1_date, String number2_totalMarks, String number3_GainedMarks, String number5, int status) {
        this.subject_student = subject_student;
        this.number1_date = number1_date;
        this.number2_totalMarks = number2_totalMarks;
        this.number3_GainedMarks = number3_GainedMarks;
        this.number5 = number5;
        this.status = status;
    }

    public Name(String subject_student,String number1_date, String number2_totalMarks, String number3_GainedMarks, String number5, int status, String chapter) {
        this.subject_student = subject_student;
        this.number1_date = number1_date;
        this.number2_totalMarks = number2_totalMarks;
        this.number3_GainedMarks = number3_GainedMarks;
        this.number5 = number5;
        this.status = status;
        this.chapter = chapter;
    }

    public String getName() {
        return name;
    }
 
    public int getStatus() {
        return status;
    }

    public String getSubject_student() {
        return subject_student;
    }

    public String getNumber1_date() {
        return number1_date;
    }

    public String getNumber2_totalMarks() {
        return number2_totalMarks;
    }

    public String getNumber3_GainedMarks() {
        return number3_GainedMarks;
    }

    public String getNumber5() {
        return number5;
    }

    public String getFile() {
        return file;
    }

    public String getDesc() {
        return desc;
    }

    public String getRemark() {
        return remark;
    }

    public String getHomework_status() {
        return homework_status;
    }

    public String getName1() {
        return name1;
    }

    public String getFile1() {
        return file1;
    }

    public String getDesc1() {
        return desc1;
    }


    public String getChapter() {
        return chapter;
    }

    public void setChapter(String subject) {
        this.chapter = subject;
    }
}