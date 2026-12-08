package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {
    public static void main(String[] args) {

        String message = "Java is fun to learn";

        // contains(): checks if "fun" appears anywhere in the string
        System.out.println("contains(): " + message.contains("fun"));            // true

        // endsWith(): checks if the string ends with "learn"
        System.out.println("endsWith(): " + message.endsWith("learn"));          // true

        // startsWith(): checks if the string begins with "Python"
        System.out.println("startsWith(): " + message.startsWith("Python"));     // false

        // indexOf(): finds where "is" first appears (index starts at 0)
        System.out.println("indexOf(): " + message.indexOf("is"));               // 5

        // trim(): removes spaces at the beginning and end
        String spaced = "   Hello World   ";
        System.out.println("trim(): " + spaced.trim() + " ");                   // [Hello World]

        // replace(): swaps "fun" with "easy"
        System.out.println("replace() " + message.replace("fun", "easy"));   // Java is easy to learn

        // toCharArray(): splits a string into its characters, in the original order
        char[] letters = "Java".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));        // [J, a, v, a]

        // String.valueOf(): converts a number into a String
        int number = 2026;
        String numberText = String.valueOf(number);
        System.out.println("valueOf(): " + numberText);                          // 2026
    }
}