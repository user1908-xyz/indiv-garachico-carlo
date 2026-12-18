package com.joysistvi.s17.activity;

import java.util.ArrayList;
import java.util.Scanner;

public class TodoManager {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> tasks = new ArrayList<>();

    // Keeps asking until the user enters a valid integer
    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }

    public static void showMenu() {
        System.out.println("--- Todo Manager Menu ---");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Remove a task");
        System.out.println("5. Clear all tasks");
        System.out.println("0. Exit");
    }

    public static void addTask() {
        System.out.print("Enter task: ");
        String task = scanner.nextLine();
        tasks.add(task);
        System.out.println("Task added.");
    }

    public static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public static void updateTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        int number = getInput("Enter task number to update: ");
        if (number >= 1 && number <= tasks.size()) {
            System.out.print("Enter new task: ");
            String newTask = scanner.nextLine();
            tasks.set(number - 1, newTask);
            System.out.println("Task updated.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public static void removeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        int number = getInput("Enter task number to remove: ");
        if (number >= 1 && number <= tasks.size()) {
            tasks.remove(number - 1);
            System.out.println("Task removed.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public static void clearTasks() {
        tasks.clear();
        System.out.println("All tasks cleared.");
    }

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = getInput("Enter your choice: ");

            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> updateTask();
                case 4 -> removeTask();
                case 5 -> clearTasks();
                case 0 -> {
                    System.out.println("Exiting TodoManager. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }

            if (running) {
                System.out.println();
            }
        }
    }
}