package org.example.studentregistrationform;

public class StudentModel {

    String name;
    String rollno;
    String course;

    public StudentModel(String name, String rollno, String course) {
        this.name = name;
        this.rollno = rollno;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public String getRollno() {
        return rollno;
    }

    public String getCourse() {
        return course;
    }
}
