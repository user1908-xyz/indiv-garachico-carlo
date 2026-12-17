package com.joysistvi.practice.folder;
import java.util.Scanner;

public class ConditionalStatements {

    public static void main(String[] args) {

//        boolean isTall = true;
//        if(isTall){
//            System.out.println("Yes you are tall");
//        }

//        /* Equals function = used since relational operator "==" does not compares two strings
//           String x = "Hello";
//
//           if(x.equals("Hello")){
//                System.out.prinln("Hi);
//           }

//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter your age: ");
//        int age = scanner.nextInt();
//
//        if (age <= 18){
//            System.out.println("You are underage, access denied.");
//
//        } else {
//            System.out.println("Access approved.");
//        }

        int age = 18;
        boolean isVerified = true;

        if (age >= 18 && isVerified){
            System.out.println("You are 18 and verified");
        } else if (age >= 18 && !isVerified){
            System.out.println("You are 18 but not verified.");
        } else {
            System.out.println("Access denied. ");
        }
        
    }
}
