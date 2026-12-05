package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {

        // Logical AND
        int age = 20;
        boolean hasValidID = true;
        boolean isAllowed = age >= 18 && hasValidID;


        // Logical OR
        boolean isWeekend = true;
        boolean isHoliday = false;
        boolean noClasses = isWeekend || isHoliday;


        // Ternary: pass or fail
        int score = 85;
        String result = score >= 75 ? "Passed" : "Failed";

        // Ternary: Larger of two numbers
        int num = 45;
        int num2 = 30;
        int larger = num > num2 ? num : num2;

        // Display out
        System.out.println("=========================================");
        System.out.println("    LOGICAL & TERNARY OPERATORS ACTIVITY ");
        System.out.println("=========================================");
        System.out.println("Allowed to enter event : " + isAllowed);
        System.out.println("No classes today       : " + noClasses);
        System.out.println("Exam Result            : " + result);
        System.out.println("Larger Number          : " + larger);
        System.out.println("=========================================");
    }
}
