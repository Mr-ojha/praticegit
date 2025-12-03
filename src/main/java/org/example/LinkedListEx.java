package org.example;

import java.util.LinkedList;

public class LinkedListEx {

   public static void main(String[] args) {

       LinkedList<String> linkedlistNum = new LinkedList<>();
       linkedlistNum.add("Sonu");
       linkedlistNum.add("Monu");
       linkedlistNum.add("Dhiru");
       linkedlistNum.add("Parsh");
       linkedlistNum.add("Chomu");
       linkedlistNum.add("Ranjha");

       System.out.println(linkedlistNum);
       linkedlistNum.add(2,"Chandani");
       System.out.println(linkedlistNum);
    }
}
