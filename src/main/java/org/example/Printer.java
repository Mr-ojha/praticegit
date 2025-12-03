package org.example;

public class Printer {

    public <P> void print(P si){
        System.out.println(si);
    }

    public static void main(String[] args) {
        Printer p = new Printer();
        p.print(100);
        p.print("Arun");
        p.print(5.59);
    }
}
