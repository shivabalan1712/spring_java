package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
    @Autowired
    public Student(@Qualifier("pencil") Writer writer) {
        this.writer = writer;
    }

    @Value("22")
    private int rollno; //0
//    @Autowired
//    @Qualifier("pen")
    private Writer writer; //new Pen()

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public Writer getWriter() {
        return writer;
    }

//    @Autowired
//    @Qualifier("pencil")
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
