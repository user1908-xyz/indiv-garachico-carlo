package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    // Show whole numbers without ".0" (80.0 -> 80), keep decimals otherwise
    static String fmt(double g) {
        return g == Math.rint(g) ? String.valueOf((long) g) : String.valueOf(g);
    }

    // Print a border line like +-----+-----+
    static void border(int[] widths) {
        StringBuilder sb = new StringBuilder("+");
        for (int w : widths) {
            sb.append("-".repeat(w + 2)).append("+");
        }
        System.out.println(sb);
    }

    // Print a row of cells like | a | b |
    static void row(String[] cells, int[] widths) {
        StringBuilder sb = new StringBuilder("|");
        for (int i = 0; i < cells.length; i++) {
            sb.append(" ").append(String.format("%-" + widths[i] + "s", cells[i])).append(" |");
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter number of subjects: ");
        int subjects = Integer.parseInt(scanner.nextLine().trim());

        // Arrays sized from user input
        String[] subjectNames = new String[subjects];
        String[] studentNames = new String[students];
        double[][] grades = new double[students][subjects];
        double[] averages = new double[students];

        System.out.println();
        System.out.println("Enter subject names:");
        for (int j = 0; j < subjects; j++) {
            System.out.print("Subject " + (j + 1) + ": ");
            subjectNames[j] = scanner.nextLine().trim();
        }

        for (int i = 0; i < students; i++) {
            System.out.println();
            System.out.print("Name of Student " + (i + 1) + ": ");
            studentNames[i] = scanner.nextLine().trim();

            System.out.println("Enter grades for each subject:");
            double total = 0;
            for (int j = 0; j < subjects; j++) {
                System.out.print(subjectNames[j] + ": ");
                grades[i][j] = Double.parseDouble(scanner.nextLine().trim());
                total += grades[i][j];
            }
            averages[i] = total / subjects;
        }

        // Build table cells and column widths
        int cols = subjects + 2;
        String[][] cells = new String[students + 1][cols];
        cells[0][0] = "Student";
        for (int j = 0; j < subjects; j++) {
            cells[0][j + 1] = subjectNames[j];
        }
        cells[0][cols - 1] = "Average";

        for (int i = 0; i < students; i++) {
            cells[i + 1][0] = studentNames[i];
            for (int j = 0; j < subjects; j++) {
                cells[i + 1][j + 1] = fmt(grades[i][j]);
            }
            cells[i + 1][cols - 1] = String.format("%.2f", averages[i]);
        }

        int[] widths = new int[cols];
        for (String[] r : cells) {
            for (int c = 0; c < cols; c++) {
                widths[c] = Math.max(widths[c], r[c].length());
            }
        }

        System.out.println();
        System.out.println("Grades Report");
        border(widths);
        row(cells[0], widths);
        border(widths);
        for (int i = 1; i <= students; i++) {
            row(cells[i], widths);
        }
        border(widths);

        scanner.close();
    }
}