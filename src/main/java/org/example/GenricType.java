package org.example;

public class GenricType {
   public static void main(String[] args) {
        Box<Integer> b1 = new Box<>();
        Box<String> b2 = new Box<>();

        b1.setValue(100);
        b2.setValue("Aniket");

       System.out.println(b1.getValue());
       System.out.println(b2.getValue());
    }
}
