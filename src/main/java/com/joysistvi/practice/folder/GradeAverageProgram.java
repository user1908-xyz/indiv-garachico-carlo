package com.joysistvi.practice.folder;
import java.util.Scanner;

public class GradeAverageProgram {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("What is your English grade: ");
        double grade1 = scanner.nextInt();
        System.out.print("What is your Math grade   : ");
        double grade2 = scanner.nextInt();
        System.out.print("What is your Science grade: ");
        double grade3 = scanner.nextInt();
        System.out.print("What is you Computer grade: ");
        double grade4 = scanner.nextInt();

        double total = ((grade1 + grade2 + grade3 + grade4) / 4);
        System.out.println("Your average grade is   : " + total);

        if (total > 100 || total <= 0) {
            System.out.println("Invalid grade");
        } else if (total > 98 ){
            System.out.println("With Highest Honors.");
        } else if (total > 95){
            System.out.println("With High Honors.");
        } else if (total > 90){
            System.out.println("With Honors.");
        } else if (total > 75){
            System.out.println("Passed");
        } else {
            System.out.println("Failed");
        }
    }
}
