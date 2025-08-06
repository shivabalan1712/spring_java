package org.example;

import org.example.config.Myconfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(Myconfiguration.class);
        Student st = context.getBean(Student.class); //Student st = new Student();
        System.out.println("Rollno :"+st.getRollno());
        st.writeExam();
    }
}
