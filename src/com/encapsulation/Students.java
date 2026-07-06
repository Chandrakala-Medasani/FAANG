package com.encapsulation;

public class Students {

    private int Student_ID;
    private String Student_Name;
    private int Marks;

    public int getStudent_ID() {
        return Student_ID;
    }

    public void setStudent_ID(int student_ID) {
        Student_ID = student_ID;
    }

    public String getStudent_Name() {
        return Student_Name;
    }

    public void setStudent_Name(String student_Name) {
        Student_Name = student_Name;
    }

    public int getMarks() {
        return Marks;
    }

    public void setMarks(int marks) {
        if(marks>=0 && marks<=100)
            Marks = marks;
    }

    public void display(){
        System.out.println(Student_ID+" "+Student_Name+" "+Marks);
    }
}
