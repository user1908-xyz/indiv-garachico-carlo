package com.joysistvi.s12.discussion;

import org.w3c.dom.ls.LSOutput;

public class VariableScope {
    // Why use instance Variable?
    // Instance variables are used in OOP to represent attributes of an object.

    String name; // Instance variable.
    static int age = 10;

    public static void main(String[] args) {
        float grade = 100.0f; // local variable
        // Instantiation Syntax
        // ClassName objectName = new Constructor();
        VariableScope obj = new VariableScope();
        obj.name = "Winter";
        System.out.println(obj.name);

        System.out.println(age);
    }

    static void printAge(){
        float temp = 38.5f; // local variable
        VariableScope obj = new VariableScope();
        obj.name = "Fall";
        System.out.println(obj.name);
        System.out.println(age);
    }

    void blockScope() {
        int year = 2026;
        int age = 26;

        if (year == 2026) {
            age++;
        } else if (year == 2027) {
            age = 27;
        }

        System.out.println(age);
    }

}