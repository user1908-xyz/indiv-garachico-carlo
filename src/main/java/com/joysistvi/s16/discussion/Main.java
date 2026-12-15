package com.joysistvi.s16.discussion;

public class Main {
    // Enum inside class
    enum Role{
        TRAINEE,
        TRAINER,
        ADMIN
    }
    public static void main(String[] args) {

        // Invoke enum values
        // Loop through enum

        for (Role role : Role.values()){
            System.out.println(role);
        }


//        System.out.println(Day.FRIDAY);
//        System.out.println(Role.TRAINEE);
    }
}
