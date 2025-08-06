package org.example;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
//@Primary
public class Pencil implements Writer{
    public Pencil(){
        System.out.println("Pencil const");
    }

    public void write(){
        System.out.println("Writing using pencil");
    }
}
