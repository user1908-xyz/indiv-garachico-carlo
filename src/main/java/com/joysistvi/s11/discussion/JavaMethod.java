package com.joysistvi.s11.discussion;

public class JavaMethod {

    public static void main(String[] args) {
        // Method invocation
        greet("Winter");
        sum(50, 100, 150);
    }

    // Does a task and gives nothing back
    // Method greet()
    static void greet(String name){
        print(name);
    }

    static void print(String wordToPrint){
        System.out.println(wordToPrint);
    }

    // Does a task and gives a value back
    static int sum(int a, int b, int c){
        return a + b + c;
    }
}
