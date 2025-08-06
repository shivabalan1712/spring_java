package org.example;

public class Pencil implements Writer{
    public Pencil(){
        System.out.println("Pencil const");
    }

    public void write(){
        System.out.println("Writing using pencil");
    }
}
