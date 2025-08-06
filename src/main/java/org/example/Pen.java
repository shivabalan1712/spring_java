package org.example;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@Primary
public class Pen implements Writer{
    public Pen(){
        System.out.println("Pen const");
    }

    public void write() {
        System.out.println("Writing using pen");
    }
}
