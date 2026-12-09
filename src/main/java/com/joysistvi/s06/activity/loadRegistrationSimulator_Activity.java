package com.joysistvi.s06.activity;

import java.util.Scanner;

public class loadRegistrationSimulator_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Dial the USSD Code (loop until *143# is entered)
        String ussdCode;
        while (true) {
            System.out.println("Dial *143# to access Globe Services");
            System.out.print("Enter USSD Code: ");
            ussdCode = scanner.nextLine().trim();

            if (ussdCode.equals("*143#")) {
                break;
            }
            System.out.println("Invalid USSD code. Please dial *143#.\n");
        }

        // 2. Main Menu: Load Registration
        int mainChoice = 0;
        while (true) {
            System.out.println("\n- Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.print("Enter a choice: ");
            mainChoice = readInt(scanner);

            if (mainChoice >= 1 && mainChoice <= 5) {
                break;
            }
            System.out.println("Invalid choice. Please select 1 to 5.");
        }

        // 3. Promo Menus (Sub-menus)
        String selectedPromo = "";
        String promoDescription = "";

        while (selectedPromo.isEmpty()) {
            System.out.println();
            int subChoice;

            switch (mainChoice) {
                case 1 -> {
                    System.out.println("        *** Go+ Promos ***");
                    System.out.println("    [1] Go+99");
                    System.out.println("    [2] Go+129");
                    System.out.println("    [3] Go+149");
                    System.out.print("Enter a choice: ");
                    subChoice = readInt(scanner);

                    switch (subChoice) {
                        case 1 -> {
                            selectedPromo = "Go+99";
                            promoDescription = "Get 8 GB for all sites + 8GB";
                        }
                        case 2 -> {
                            selectedPromo = "Go+129";
                            promoDescription = "Get 8 GB for all sites + unli all-net texts + 8GB";
                        }
                        case 3 -> {
                            selectedPromo = "Go+149";
                            promoDescription = "Get 8 GB for all sites + unli all-net calls and texts + 8GB";
                        }
                        default -> System.out.println("Invalid choice. Please select 1 to 3.");
                    }
                }
                case 2 -> {
                    System.out.println("        *** Go Promos ***");
                    System.out.println("    [1] Go50");
                    System.out.println("    [2] Go90");
                    System.out.println("    [3] Go120");
                    System.out.print("Enter a choice: ");
                    subChoice = readInt(scanner);

                    switch (subChoice) {
                        case 1 -> {
                            selectedPromo = "Go50";
                            promoDescription = "Get 5 GB for all sites for 3 days";
                        }
                        case 2 -> {
                            selectedPromo = "Go90";
                            promoDescription = "Get 8 GB for all sites for 7 days";
                        }
                        case 3 -> {
                            selectedPromo = "Go120";
                            promoDescription = "Get 10 GB for all sites for 7 days";
                        }
                        default -> System.out.println("Invalid choice. Please select 1 to 3.");
                    }
                }
                case 3 -> {
                    System.out.println("        *** GoEXTRA Promos ***");
                    System.out.println("    [1] GoEXTRA99");
                    System.out.println("    [2] GoEXTRA129");
                    System.out.println("    [3] GoEXTRA149");
                    System.out.print("Enter a choice: ");
                    subChoice = readInt(scanner);

                    switch (subChoice) {
                        case 1 -> {
                            selectedPromo = "GoEXTRA99";
                            promoDescription = "Get 8 GB data + unli all-net calls & texts";
                        }
                        case 2 -> {
                            selectedPromo = "GoEXTRA129";
                            promoDescription = "Get 10 GB data + unli all-net calls & texts";
                        }
                        case 3 -> {
                            selectedPromo = "GoEXTRA149";
                            promoDescription = "Get 12 GB data + unli all-net calls & texts";
                        }
                        default -> System.out.println("Invalid choice. Please select 1 to 3.");
                    }
                }
                case 4 -> {
                    System.out.println("        *** UNLI 5G Promos ***");
                    System.out.println("    [1] UNLI 5G 99");
                    System.out.println("    [2] UNLI 5G 149");
                    System.out.println("    [3] UNLI 5G 199");
                    System.out.print("Enter a choice: ");
                    subChoice = readInt(scanner);

                    switch (subChoice) {
                        case 1 -> {
                            selectedPromo = "UNLI 5G 99";
                            promoDescription = "Unli 5G data + all-net texts";
                        }
                        case 2 -> {
                            selectedPromo = "UNLI 5G 149";
                            promoDescription = "Unli 5G data + unli all-net calls & texts";
                        }
                        case 3 -> {
                            selectedPromo = "UNLI 5G 199";
                            promoDescription = "Unli 5G data + unli all-net calls & texts for 7 days";
                        }
                        default -> System.out.println("Invalid choice. Please select 1 to 3.");
                    }
                }
                case 5 -> {
                    System.out.println("        *** ALLNET Promos ***");
                    System.out.println("    [1] ALLNET99");
                    System.out.println("    [2] ALLNET149");
                    System.out.println("    [3] ALLNET199");
                    System.out.print("Enter a choice: ");
                    subChoice = readInt(scanner);

                    switch (subChoice) {
                        case 1 -> {
                            selectedPromo = "ALLNET99";
                            promoDescription = "Unli all-net calls and texts";
                        }
                        case 2 -> {
                            selectedPromo = "ALLNET149";
                            promoDescription = "Unli all-net calls and texts + data";
                        }
                        case 3 -> {
                            selectedPromo = "ALLNET199";
                            promoDescription = "Unli all-net calls and texts + extra data";
                        }
                        default -> System.out.println("Invalid choice. Please select 1 to 3.");
                    }
                }
                default -> {
                    // Unreachable due to mainChoice validation
                }
            }
        }

        // 4. Promo Details Menu
        while (true) {
            System.out.println("\n        *** " + selectedPromo + " Promo ***");
            System.out.println("-> " + promoDescription);
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");
            System.out.print("Enter a choice: ");
            int actionChoice = readInt(scanner);

            if (actionChoice == 1) {
                System.out.println("\nYou are now subscribed to " + selectedPromo);
                break;
            } else if (actionChoice == 2) {
                System.out.println("\nExiting program.");
                break;
            } else {
                System.out.println("Invalid choice. Please select [1] Subscribe or [2] Exit.");
            }
        }

        scanner.close();
    }

    // Safely reads an integer from Scanner and returns -1 on non-integer input
    private static int readInt(Scanner scanner) {
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}