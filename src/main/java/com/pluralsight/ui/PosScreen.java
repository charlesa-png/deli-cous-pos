package com.pluralsight.ui;

import com.pluralsight.menu.Chips;
import com.pluralsight.menu.Drink;
import com.pluralsight.menu.Meat;
import com.pluralsight.menu.Sandwich;
import com.pluralsight.order.Order;

import java.util.Objects;
import java.util.Scanner;

public class PosScreen {
    private Order order;
    private Scanner scanner;

    public PosScreen() {
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        showHomeScreen();
    }

    public void showHomeScreen() {
        boolean running = true;

        while (running) {
            System.out.println("\nWelcome to Ama's Deli-cous Deli!");
            System.out.println("What can we do you for?\n");
            System.out.println("[1] Start a new order\n[0] Exit\n");
            System.out.println("Your choice:\n");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> {
                    order = new Order();
                    showOrderScreen();
                }
                case "0" -> {
                    System.out.println("See you next time!\n");
                    running = false;
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
        }
    }

    public void showOrderScreen() {
        boolean ordering = true;
        while (ordering) {
            System.out.println("[1] Add Sandwich\n [2] Add Drink [3] Add Chips [4] Checkout [0] Cancel Order\n");
            System.out.println("\n Your choice: \n");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> {
                    Sandwich sandwich = buildSandwich();
                    order.addItem(sandwich);
                }
                case "2" -> {
                    Drink drink = addDrink();
                    order.addItem(drink);
                }
                case "3" -> {
                    Chips chips = addChips();
                    order.addItem(chips);
                }
                case "4" -> {
                    checkout();
                    ordering = false;
                }
                case "0" -> {
                    System.out.println("Order cancelled.\n");
                    ordering = false;
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
        }
    }

    public Sandwich buildSandwich() {
        Sandwich sandwich = (new Sandwich(selectSize(), selectBread(), askToasted()));
        addMeats(sandwich);
    return sandwich;
    }

    public Drink addDrink() {

    }

    public Chips addChips() {

    }

    public void checkout() {

    }

    //helper methods

    private String selectBread() {
        while(true) {
            System.out.println("Please select your bread:\n\t[1] White\n\t[2] Wheat\n\t[3] Rye\n\t[4] Wrap\n");

            String input = scanner.nextLine();
            switch (input) {
                case "1" -> {
                    return "White";
                }
                case "2" -> {
                    return "Wheat";
                }
                case "3" -> {
                    return "Rye";
                }
                case "4" -> {
                    return "Wrap";
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
            return input;
        }
    }

    private String selectSize() {
        while (true) {
            System.out.println("Please choose a sandwich size:\n\t[1] 4\"\n\t[2] 8\"\n\t[3] 12\"");

            String input = scanner.nextLine();
            switch (input) {
                case "1" -> {
                    return "4\"";
                }
                case "2" -> {
                    return "8\"";
                }
                case "3" -> {
                    return "12\"";
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
            return input;
        }
    }

    private void addMeats(Sandwich sandwich) {
        while (true) {
            System.out.println("Select a meat (or [0] to finish):\n" +
                    "  [1] Steak   [2] Ham     [3] Salami\n" +
                    "  [4] Roast Beef  [5] Chicken  [6] Bacon\n" +
                    "  [0] Done / No more meat\n");

            String input = scanner.nextLine();
            switch (input) {
                case "1" -> {
                    boolean askExtra = false;
                    if (sandwich.getSize().equalsIgnoreCase("4\"")) {
                        System.out.println("Would you like to add extra for $0.50? Enter [Y] Yes or [N] No\n");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else if (sandwich.getSize().equalsIgnoreCase("8\"")) {
                        System.out.println("Would you like to add extra for $1.00");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else {
                        System.out.println("Would you like to add extra for $1.50");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    }
                    sandwich.addTopping(new Meat("Steak", askExtra));
                }
                case "2" -> {
                    boolean askExtra = false;
                    if (sandwich.getSize().equalsIgnoreCase("4\"")) {
                        System.out.println("Would you like to add extra for $0.50? Enter [Y] Yes or [N] No\n");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else if (sandwich.getSize().equalsIgnoreCase("8\"")) {
                        System.out.println("Would you like to add extra for $1.00");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else {
                        System.out.println("Would you like to add extra for $1.50");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    }
                    sandwich.addTopping(new Meat("Ham", askExtra));
                }
                case "3" -> {
                    boolean askExtra = false;
                    if (sandwich.getSize().equalsIgnoreCase("4\"")) {
                        System.out.println("Would you like to add extra for $0.50? Enter [Y] Yes or [N] No\n");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else if (sandwich.getSize().equalsIgnoreCase("8\"")) {
                        System.out.println("Would you like to add extra for $1.00");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else {
                        System.out.println("Would you like to add extra for $1.50");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    }
                    sandwich.addTopping(new Meat("Salami", askExtra));
                }
                case "4" -> {
                    boolean askExtra = false;
                    if (sandwich.getSize().equalsIgnoreCase("4\"")) {
                        System.out.println("Would you like to add extra for $0.50? Enter [Y] Yes or [N] No\n");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else if (sandwich.getSize().equalsIgnoreCase("8\"")) {
                        System.out.println("Would you like to add extra for $1.00");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else {
                        System.out.println("Would you like to add extra for $1.50");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    }
                    sandwich.addTopping(new Meat("Roast Beef", askExtra));
                }
                case "5" -> {
                    boolean askExtra = false;
                    if (sandwich.getSize().equalsIgnoreCase("4\"")) {
                        System.out.println("Would you like to add extra for $0.50? Enter [Y] Yes or [N] No\n");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else if (sandwich.getSize().equalsIgnoreCase("8\"")) {
                        System.out.println("Would you like to add extra for $1.00");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else {
                        System.out.println("Would you like to add extra for $1.50");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    }
                    sandwich.addTopping(new Meat("Chicken", askExtra));
                }
                case "6" -> {
                    boolean askExtra = false;
                    if (sandwich.getSize().equalsIgnoreCase("4\"")) {
                        System.out.println("Would you like to add extra for $0.50? Enter [Y] Yes or [N] No\n");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else if (sandwich.getSize().equalsIgnoreCase("8\"")) {
                        System.out.println("Would you like to add extra for $1.00");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    } else {
                        System.out.println("Would you like to add extra for $1.50");

                        String choice = scanner.nextLine();
                        switch (choice.trim().toUpperCase()) {
                            case "Y", "YES" -> askExtra = true;
                            case "N", "NO" -> askExtra = false;
                            default -> System.out.println("Invalid entry, please try again.\n");
                        }
                    }
                    sandwich.addTopping(new Meat("Bacon", askExtra));
                }
                case "0" -> {
                    return;
                }
            }
        }
    }

    private boolean askToasted() {
        while (true) {
            System.out.println("Would you like it toasted?\nPlease enter [Y] Yes or [N] No\n");

            String option = scanner.nextLine();
            switch (option.trim().toUpperCase()) {
                case "Y", "YES" -> {
                    return true;
                }
                case "N", "NO" -> {
                    return false;
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
            return Boolean.valueOf(option);
        }
    }

    private void addCheeses(Sandwich sandwich) {

    }

    private void addRegularToppings() {

    }
}
