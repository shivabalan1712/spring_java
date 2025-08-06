package org.example;

public class Student {

    private int rollno; //0
    private Writer writer; //null

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public Writer getWriter() {
        return writer;
    }

    public void setWriter(Writer writer) {
        this.writer = writer;
    }

    public Student(){
        System.out.println("Student const");
    }
    public void show(){
        System.out.println("In show method");
    }
    public void writeExam(){
        writer.write();
    }
}
