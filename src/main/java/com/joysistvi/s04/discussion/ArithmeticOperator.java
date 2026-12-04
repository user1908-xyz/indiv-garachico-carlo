package com.joysistvi.s04.discussion;

public class ArithmeticOperator {

    public static void main(String[] args) {
        // + - * / %

        int x = 20;
        int y = 45;
        int sum = x + y;

        System.out.println("The sum of two numbers is " + sum);

        System.out.println(x + y);
        System.out.println(x - y);
        System.out.println(x * y);
        System.out.println(y / x);
        System.out.println( y % x);


        /*
            %s - String
            %d - Integer
            %f - Float
         */
        String name = "Winter";
        int age = 35;
        float grade = 70.56565f;

        System.out.printf("Hi %s, age %d, grade: %.2f", name, age, grade);

    }
}
