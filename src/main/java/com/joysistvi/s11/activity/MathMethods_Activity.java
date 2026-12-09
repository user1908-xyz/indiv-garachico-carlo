package com.joysistvi.s11.activity;

public class MathMethods_Activity {

    public static void main(String[] args) {

        // 1. Math.abs(): returns the positive (absolute) value of a number.
        //    Example: the distance from zero of -25 is 25.
        int absResult = Math.abs(-25);
        System.out.println("Math.abs(-25): " + absResult);

        // 2. Math.max(): returns the greater of two values.
        //    Example: 40 is greater than 17.
        int maxResult = Math.max(17, 40);
        System.out.println("Math.max(17, 40): " + maxResult);

        // 3. Math.min(): returns the smaller of two values.
        //    Example: 17 is smaller than 40.
        int minResult = Math.min(17, 40);
        System.out.println("Math.min(17, 40): " + minResult);

        // 4. Math.pow(): raises a number to a power (base^exponent).
        //    Example: 2 raised to the 5th power is 32.
        double powResult = Math.pow(2, 5);
        System.out.println("Math.pow(2, 5): " + powResult);

        // 5. Math.sqrt(): returns the square root of a number.
        //    Example: the square root of 81 is 9.
        double sqrtResult = Math.sqrt(81);
        System.out.println("Math.sqrt(81): " + sqrtResult);

        // 6. Math.round(): rounds to the nearest whole number (.5 and up goes up).
        //    Example: 7.6 rounds to 8.
        long roundResult = Math.round(7.6);
        System.out.println("Math.round(7.6): " + roundResult);

        // 7. Math.ceil(): always rounds UP to the next whole number.
        //    Example: 7.1 becomes 8.0 even though it is close to 7.
        double ceilResult = Math.ceil(7.1);
        System.out.println("Math.ceil(7.1): " + ceilResult);

        // 8. Math.floor(): always rounds DOWN to the previous whole number.
        //    Example: 7.9 becomes 7.0 even though it is close to 8.
        double floorResult = Math.floor(7.9);
        System.out.println("Math.floor(7.9): " + floorResult);

        // 9. Math.random(): returns a random double from 0.0 up to (but not including) 1.0.
        //    The value changes every time the program runs.
        double randomResult = Math.random();
        System.out.println("Math.random(): " + randomResult);

        // 10. Math.exp(): returns e raised to a power (e^x), where e is about 2.71828.
        //     Example: e^2 is about 7.389.
        double expResult = Math.exp(2);
        System.out.println("Math.exp(2): " + expResult);
    }
}
