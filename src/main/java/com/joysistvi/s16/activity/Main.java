package com.joysistvi.s16.activity;

public class Main {

    public static void main(String[] args) {

        // Pen is abstract, so "new Pen(...)" does not compile:
        // an abstract class cannot be instantiated directly.
        // Only its child classes (Ballpen, Marker, Pencil) can create objects.

        Ballpen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
        Marker marker = new Marker("Pentel", "Red", 35.0, true);
        Pencil pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");

        System.out.println("=== testPen(): Ballpen ===");
        testPen(ballpen);

        System.out.println();
        System.out.println("=== testPen(): Marker ===");
        testPen(marker);

        System.out.println();
        System.out.println("=== testPen(): Pencil ===");
        testPen(pencil);

        System.out.println();
        System.out.println("=== testRefillable() ===");
        testRefillable(ballpen);
        testRefillable(marker);
        testRefillable(pencil);

        System.out.println();
        System.out.println("=== testClickable() ===");
        testClickable(ballpen);
        // testClickable(marker) and testClickable(pencil) would cause a compile-time
        // error: Marker and Pencil do not implement Clickable.

        System.out.println();
        System.out.println("=== Overloaded write() methods ===");
        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);
        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
    }

    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.prepareToWrite();
        pen.store();
    }

    public static void testRefillable(Refillable refillable) {
        refillable.refill();
        System.out.println("Maximum refills: " + Refillable.MAX_REFILLS);
    }

    public static void testClickable(Clickable clickable) {
        clickable.click();
    }
}