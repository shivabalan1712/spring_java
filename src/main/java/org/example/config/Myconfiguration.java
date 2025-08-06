package org.example.config;

import org.example.Pen;
import org.example.Pencil;
import org.example.Student;
import org.example.Writer;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class Myconfiguration {

    @Bean
    public Student student(@Qualifier("pen") Writer writer){
        Student st = new Student();
        st.setRollno(19);
        st.setWriter(writer);
        return st;
    }

    @Bean
    @Primary
    public Pencil pencil(){
        return new Pencil();
    }

    @Bean
    @Primary
    public Pen pen(){
        return new Pen();
    }
}
