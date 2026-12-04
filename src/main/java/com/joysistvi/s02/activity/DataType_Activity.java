package com.joysistvi.s02.activity;

public class DataType_Activity {

    public static void main(String[] args) {

        boolean isFun = true;
        byte age = 20;
        short yearLevel = 2;
        int enrollment = 1500;
        long population = 8000000000L;
        float bodyTemp = 36.6F;
        double pi = 3.14159265359;
        char section = 'A';
        String name = "Juan Dela Cruz";

        System.out.println("==========================================");
        System.out.println("       JAVA DATA TYPES ACTIVITY");
        System.out.println("==========================================");
        System.out.printf("Student Name (String)   : %s%n", name);
        System.out.printf("Section (char)          : %c%n" , section);
        System.out.printf("Student Age (age)      : %d%n", age);
        System.out.printf("Year Level (short)      : %d%n", yearLevel);
        System.out.printf("Enrollment Count (int)  : %d%n", enrollment);
        System.out.printf("World Population (long) : %d%n", population);
        System.out.printf("Body Temperature (float): %.1f °C%n", bodyTemp);
        System.out.printf("Exact Pi (double)       : %.11f%n", pi);
        System.out.printf("Is Java Fun? (boolean)  : %b%n", isFun);
        System.out.println("==========================================");
    }
}
