package com.joysistvi.s09.discussion;

public class MultiDimensionalArray {

    public static void main(String[] args) {

       int[][] numbers = { {1, 2, 3, 4, 5}, {6, 7, 8, 9, 10}, {2, 4, 6, 8, 10} };

        String[][] planets = {
                {"Mercury", "Venus", "Earth", "Mars"},
                {"Jupiter", "Saturn", "Uranus", "Neptune"}
        };

        System.out.println(planets[0][1]);

        System.out.println(planets[0].length);
        System.out.println(numbers[0].length);

       /* for (int row = 0; row < planets.length; row++){ // outer loop
            for (int column = 0; column < planets[row].length; column++) {
                //
                System.out.println(planets[row][column]);
            }

            System.out.println(); */

            // Traversing multi dimensional array
            for (String[] row : planets){
                for (String column : row){
                    System.out.println(column);
                }
                System.out.println();
            }
        }
    }

