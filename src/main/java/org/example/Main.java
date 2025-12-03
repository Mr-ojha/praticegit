package org.example;

import java.util.ArrayList;

class IntWrapper{
    public int num;

    public void setNum(int num) {
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    public IntWrapper(int num) {
        this.num = num;
    }
}

public class Main {
    public static void main() {

   ArrayList<IntWrapper> listNumber = new ArrayList<>();
   listNumber.add(new IntWrapper(25));
        System.out.println(listNumber.get(0).getNum());

    }
}
