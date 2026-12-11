package com.joysistvi.s12.activities.;

import java.util.Scanner;

public class LoadRegistrationCLI {

    static Scanner scanner = new Scanner(System.in);
    static boolean shouldExitProgram = false;

    public static void main(String[] args) {
        dialUssdCode();
        scanner.close();
    }

    // Displays USSD prompt and opens main menu only when *143# is entered
    public static void dialUssdCode() {
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine().trim();

        if (!ussdCode.equals("*143#")) {
            System.out.println("Invalid USSD code.");
            return;
        }

        promptMainMenu();
    }

    // Loops the main menu until the user subscribes or exits
    public static void promptMainMenu() {
        while (!shouldExitProgram) {
            clearScreen();
            System.out.println("- Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> goPlusPromo();
                case 2 -> goPromo();
                case 3 -> goExtraPromo();
                case 4 -> unli5GPromo();
                case 5 -> allNetPromo();
                case 0 -> shouldExitProgram = true;
                default -> {
                    System.out.println("Invalid choice. Please select 0 to 5.");
                    pauseBeforeContinue();
                }
            }
        }
    }

    public static void goPlusPromo() {
        while (!shouldExitProgram) {
            clearScreen();
            System.out.println("        *** Go+ Promos ***");
            System.out.println("    [1] Go+99");
            System.out.println("    [2] Go+129");
            System.out.println("    [3] Go+149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("Go+99", "Get 8 GB for all sites + 8GB");
                case 2 -> promoDetailsMenu("Go+129", "Selected Go+129 promo offer");
                case 3 -> promoDetailsMenu("Go+149", "Selected Go+149 promo offer");
                case 4 -> {
                    return;
                }
                case 0 -> shouldExitProgram = true;
                default -> {
                    System.out.println("Invalid choice. Please select 0 to 4.");
                    pauseBeforeContinue();
                }
            }
        }
    }

    public static void goPromo() {
        while (!shouldExitProgram) {
            clearScreen();
            System.out.println("        *** Go Promos ***");
            System.out.println("    [1] Go50");
            System.out.println("    [2] Go90");
            System.out.println("    [3] Go120");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("Go50", "Selected Go50 promo offer");
                case 2 -> promoDetailsMenu("Go90", "Selected Go90 promo offer");
                case 3 -> promoDetailsMenu("Go120", "Selected Go120 promo offer");
                case 4 -> {
                    return;
                }
                case 0 -> shouldExitProgram = true;
                default -> {
                    System.out.println("Invalid choice. Please select 0 to 4.");
                    pauseBeforeContinue();
                }
            }
        }
    }

    public static void goExtraPromo() {
        while (!shouldExitProgram) {
            clearScreen();
            System.out.println("        *** GoEXTRA Promos ***");
            System.out.println("    [1] GoEXTRA99");
            System.out.println("    [2] GoEXTRA129");
            System.out.println("    [3] GoEXTRA149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("GoEXTRA99", "Selected GoEXTRA99 promo offer");
                case 2 -> promoDetailsMenu("GoEXTRA129", "Selected GoEXTRA129 promo offer");
                case 3 -> promoDetailsMenu("GoEXTRA149", "Selected GoEXTRA149 promo offer");
                case 4 -> {
                    return;
                }
                case 0 -> shouldExitProgram = true;
                default -> {
                    System.out.println("Invalid choice. Please select 0 to 4.");
                    pauseBeforeContinue();
                }
            }
        }
    }

    public static void unli5GPromo() {
        while (!shouldExitProgram) {
            clearScreen();
            System.out.println("        *** UNLI 5G Promos ***");
            System.out.println("    [1] UNLI 5G 99");
            System.out.println("    [2] UNLI 5G 149");
            System.out.println("    [3] UNLI 5G 199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("UNLI 5G 99", "Selected UNLI 5G 99 promo offer");
                case 2 -> promoDetailsMenu("UNLI 5G 149", "Selected UNLI 5G 149 promo offer");
                case 3 -> promoDetailsMenu("UNLI 5G 199", "Selected UNLI 5G 199 promo offer");
                case 4 -> {
                    return;
                }
                case 0 -> shouldExitProgram = true;
                default -> {
                    System.out.println("Invalid choice. Please select 0 to 4.");
                    pauseBeforeContinue();
                }
            }
        }
    }

    public static void allNetPromo() {
        while (!shouldExitProgram) {
            clearScreen();
            System.out.println("        *** ALLNET Promos ***");
            System.out.println("    [1] ALLNET99");
            System.out.println("    [2] ALLNET149");
            System.out.println("    [3] ALLNET199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> promoDetailsMenu("ALLNET99", "Selected ALLNET99 promo offer");
                case 2 -> promoDetailsMenu("ALLNET149", "Selected ALLNET149 promo offer");
                case 3 -> promoDetailsMenu("ALLNET199", "Selected ALLNET199 promo offer");
                case 4 -> {
                    return;
                }
                case 0 -> shouldExitProgram = true;
                default -> {
                    System.out.println("Invalid choice. Please select 0 to 4.");
                    pauseBeforeContinue();
                }
            }
        }
    }

    public static void promoDetailsMenu(String promoName, String promoDescription) {
        while (!shouldExitProgram) {
            clearScreen();
            System.out.println("        *** " + promoName + " Promo ***");
            System.out.println("-> " + promoDescription);
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");

            int choice = getInput("Enter a choice: ");

            if (choice == 1) {
                System.out.println("\nYou are now subscribed to " + promoName);
                shouldExitProgram = true;
            } else if (choice == 2) {
                shouldExitProgram = true;
            } else {
                System.out.println("Invalid choice. Please select [1] Subscribe or [2] Exit.");
                pauseBeforeContinue();
            }
        }
    }

    // Keeps asking until the user enters a valid integer
    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Clears the terminal using ANSI escape codes
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void pauseBeforeContinue() {
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
}