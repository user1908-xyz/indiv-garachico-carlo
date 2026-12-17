package com.joysistvi.practice.folder;
import java.util.Scanner;

public class UserInputAndArithmeticOperators {
    public static void main(String[] args) {

        /* import specific class
            import packagename.classname;

            import whole package
            import packagename.*;
            asterisk means all

            java.util.scanner
            class in java.util that handles user input

            String x;
            Scanner s = new Scanner(System.in);   this means instantiation/Declaring new scanner
            x = s.nextLine();

            User inputs
            nextLine()              nextByte()
            nextInt()               nextBoolean()
            nextShort()             nextDouble()
            nextLong()              nextFloat()
         */

//        int x;
//
//        Scanner scan = new Scanner(System.in);
//
//        System.out.println("Enter number: ");
//        x = scan.nextInt();
//
//        System.out.print("You are number " + x);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = scanner.nextInt();

        if (age >= 18){
            System.out.println("You have access");
        } else {
            System.out.println("You can't enter the premises");
        }




    }
}
