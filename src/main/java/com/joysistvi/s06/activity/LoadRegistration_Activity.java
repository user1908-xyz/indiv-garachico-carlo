package com.joysistvi.s07.activity;

import java.util.Scanner;

public class LoadRegistration_Activity {

    static Scanner scanner = new Scanner(System.in);

    // Ask for a choice between 1 and max; repeat until valid
    static int askChoice(int max) {
        while (true) {
            System.out.print("Enter a choice: ");
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                if (choice >= 1 && choice <= max) {
                    return choice;
                }
            } else {
                scanner.next();
            }
            System.out.println("Invalid choice. Please try again.");
        }
    }

    public static void main(String[] args) {

        String[] categories = {"Go+", "Go", "GoEXTRA", "UNLI 5G", "ALLNET"};

        String[][] promos = {
                {"Go+99", "Go+129", "Go+149"},
                {"Go50", "Go90", "Go120"},
                {"GoEXTRA99", "GoEXTRA129", "GoEXTRA149"},
                {"UNLI 5G 99", "UNLI 5G 149", "UNLI 5G 199"},
                {"ALLNET99", "ALLNET149", "ALLNET199"}
        };

        // Sample promo details (only Go+99 is given in the activity)
        String[][] details = {
                {"Get 8 GB for all sites + 8GB", "Get 10 GB for all sites + 10GB", "Get 12 GB for all sites + 12GB"},
                {"Get 2 GB for all sites", "Get 5 GB for all sites", "Get 8 GB for all sites"},
                {"Get 8 GB for all sites + 1 GB for GoEXTRA", "Get 10 GB for all sites + 2 GB for GoEXTRA", "Get 12 GB for all sites + 3 GB for GoEXTRA"},
                {"Get unli 5G data for 7 days", "Get unli 5G data for 15 days", "Get unli 5G data for 30 days"},
                {"Get 10 GB data + unli all-net calls and texts", "Get 15 GB data + unli all-net calls and texts", "Get 20 GB data + unli all-net calls and texts"}
        };

        // 1. USSD code
        System.out.println("Dial *143# to access Globe Services");
        while (true) {
            System.out.print("Enter USSD Code: ");
            String code = scanner.nextLine().trim();
            if (code.equals("*143#")) {
                break;
            }
            System.out.println("Invalid USSD code. Please try again.");
        }

        // 2. Main menu
        System.out.println();
        System.out.println("        * Load Registration *");
        for (int i = 0; i < categories.length; i++) {
            System.out.println("    [" + (i + 1) + "] " + categories[i]);
        }
        int cat = askChoice(categories.length) - 1;

        // 3. Promo sub-menu
        System.out.println();
        System.out.println("        *** " + categories[cat] + " Promos ***");
        for (int i = 0; i < promos[cat].length; i++) {
            System.out.println("    [" + (i + 1) + "] " + promos[cat][i]);
        }
        int promo = askChoice(promos[cat].length) - 1;

        // 4. Promo details
        System.out.println();
        System.out.println("        *** " + promos[cat][promo] + " Promo ***");
        System.out.println("-> " + details[cat][promo]);
        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Exit");
        int action = askChoice(2);

        if (action == 1) {
            System.out.println();
            System.out.println("You are now subscribed to " + promos[cat][promo]);
        }

        scanner.close();
    }
}