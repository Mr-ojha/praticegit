package org.example;

import java.util.*;

public class ArrayListEx {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many Number Do you want to Enter : ");
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            al.add(sc.nextInt());
        }
        System.out.println(al);

        List<Integer> list = Arrays.asList(10,20,10,30,40,20);
        Set<Integer> set = new HashSet<>(list);
        System.out.println(set);

    }
}
