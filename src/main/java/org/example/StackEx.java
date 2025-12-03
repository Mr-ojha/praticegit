package org.example;

import java.util.Stack;

public class StackEx {
    static void main(String[] args) {
        Stack<Integer> Intstack = new Stack<>();
        Intstack.push(45);
        Intstack.push(59);
        Intstack.push(41);
        Intstack.push(56);
        Intstack.push(34);
        Intstack.push(76);

        System.out.println(Intstack);
        //System.out.println(Intstack.pop());
       // System.out.println(Intstack);
        System.out.println(Intstack.search(59));
        System.out.println(Intstack.indexOf(59));
        System.out.println(Intstack.get(1));
    }
}
