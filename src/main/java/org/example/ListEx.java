package org.example;

import java.util.*;

public class ListEx {

    public static void main(String[] args){

       List<String> list2 = new ArrayList<>();
        list2.add("Math");
        list2.add("Physics");
        list2.add("Chemistry");
        list2.add("EVS");
        list2.add("Hindi");
      //  new ListEx().printList(list2);
        list2.sort(null);
        System.out.println(list2);

        Collections.reverse(list2);
        System.out.println(list2);
        }

        void printList(List<String> list){
            Iterator<String> data = list.listIterator();
            while (data.hasNext()){
                System.out.println(data.next());
        }

    }
}
