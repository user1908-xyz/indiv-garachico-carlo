package com.joysistvi.s04;

public class TernaryOperator {

    public static void main(String[] args) {
        // syntax ternary operator
        // (condition) ? true block : false block;
        // Find the maximum of two numbers

    // Program that identify grades

        int grade = 75;
        String remark  = "";

        if (grade >= 90 && grade <= 100){ // 90 - 100
            remark = "A";
        } else if (grade >= 80 && grade <= 89) { // 80 - 89
            remark = "B";
        } else if (grade >= 75 && grade <= 79){ // 70 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }
        System.out.println("Remark: " + remark);





        /* int num = 12, num2 = 24;

        int max = (num > num2) ? num : num2;
        System.out.println(max);

        int x = 0;

        String result = (x > 0) ? "Positive" : "Negative";

        System.out.println(result + "Number"); */
    }
}
