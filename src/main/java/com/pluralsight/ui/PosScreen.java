package com.pluralsight.ui;

import com.pluralsight.menu.*;
import com.pluralsight.order.Order;
import com.pluralsight.order.ReceiptFileManager;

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

            String choice = scanner.nextLine().trim();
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
            System.out.println("\n Your choice:\n");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    Sandwich sandwich = buildSandwich();
                    order.addItem(sandwich);
                }
                case "2" -> {
                    Drink drink = addDrink();
                    if (drink != null) {
                        order.addItem(drink);
                    }
                }
                case "3" -> {
                    Chips chips = addChips();
                    if (chips != null) {
                        order.addItem(chips);
                    }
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
        String bread = selectBread();
        String size = selectSize();
        Sandwich sandwich = (new Sandwich(bread, size, false));
        addMeats(sandwich);
        addCheeses(sandwich);
        addRegularToppings(sandwich);
        addSauces(sandwich);
        sandwich.setToasted(askToasted());
    return sandwich;
    }

    public Drink addDrink() {
        while(true) {
            System.out.println("Would you like to add a drink?\n\t[Y] Yes\n\t[N] No\n");
            String option = scanner.nextLine().trim().toUpperCase();
            switch (option) {
                case "Y", "YES" -> {
                    return chooseDrink();
                }
                case "N", "NO" -> {
                    return null;
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
        }
    }

    public Chips addChips() {
        while (true) {
            System.out.println("Would you like to add chips ($1.50)?\n\t[Y] Yes\n\t[N] No\n");
            String option = scanner.nextLine().trim().toUpperCase();
            switch (option) {
                case "Y", "YES" -> {
                    return chooseChips();
                }
                case "N", "NO" -> {
                    return null;
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
        }
    }

    public void checkout() {
        if (order == null || !order.isValidOrder()) {
            System.out.println("Your order is empty. Please add at least one item before checking out.\n");
            return;
        }

        System.out.println("\n=== Order Checkout ===");
        System.out.println(order);
        System.out.println("Total: $" + order.getTotal());

        while (true) {
            System.out.println("\n[1] Confirm Order\n[0] Cancel Order\n");
            System.out.println("Your choice:\n");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    ReceiptFileManager receiptFileManager = new ReceiptFileManager();
                    receiptFileManager.saveReceipt(order);
                    System.out.println("Order confirmed! Receipt saved.\n");
                    order = null;
                    return;
                }
                case "0" -> {
                    System.out.println("Order cancelled.\n");
                    order = null;
                    return;
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
        }
    }

    //helper methods

    private String selectBread() {
        while(true) {
            System.out.println("Please select your bread:\n\t[1] White\n\t[2] Wheat\n\t[3] Rye\n\t[4] Wrap\n");
            System.out.println("Your choice:\n");

            String input = scanner.nextLine().trim();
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
        }
    }

    private String selectSize() {
        while (true) {
            System.out.println("Please choose a sandwich size:\n\t[1] 4\"\n\t[2] 8\"\n\t[3] 12\"\n");
            System.out.println("Your choice:\n");

            String input = scanner.nextLine().trim();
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
        }
    }

    private void addMeats(Sandwich sandwich) {
        while (true) {
            System.out.println("Select a meat (or [0] to finish):\n" +
                    "  [1] Steak   [2] Ham     [3] Salami\n" +
                    "  [4] Roast Beef  [5] Chicken  [6] Bacon\n" +
                    "  [0] Done / No more meat\n");

            String input = scanner.nextLine().trim();
            String meatName = switch (input) {
                case "1" -> "Steak";
                case "2" -> "Ham";
                case "3" -> "Salami";
                case "4" -> "Roast Beef";
                case "5" -> "Chicken";
                case "6" -> "Bacon";
                case "0" -> null;
                default -> {
                    System.out.println("Invalid entry, please try again.\n");
                    yield "";
                }
            };

            if (meatName == null) {
                return;
            }
            if (meatName.isEmpty()) {
                continue;
            }

            String extraPrice = switch (sandwich.getSize()) {
                case "4\"" -> "$0.50";
                case "8\"" -> "$1.00";
                default -> "$1.50";
            };

            boolean extra = false;
            while (true) {
                System.out.println("Would you like to add extra for " + extraPrice + "? Enter [Y] Yes or [N] No\n");
                System.out.println("Your choice:");

                String choice = scanner.nextLine().trim().toUpperCase();
                if (choice.equals("Y") || choice.equals("YES")) {
                    extra = true;
                    break;
                } else if (choice.equals("N") || choice.equals("NO")) {
                    break;
                } else {
                    System.out.println("Invalid entry, please try again.\n");
                }
            }

            sandwich.addTopping(new Meat(meatName, extra));
        }
    }



    private void addCheeses(Sandwich sandwich) {
        while (true) {
            System.out.println("Select a cheese (or [0] to finish):\n" +
                    "  [1] American    [2] Provolone\n" +
                    "  [3] Cheddar     [4] Swiss\n" +
                    "  [0] Done / No cheese\n");

            String input = scanner.nextLine().trim();
            String cheeseName = switch (input) {
                case "1" -> "American";
                case "2" -> "Provolone";
                case "3" -> "Cheddar";
                case "4" -> "Swiss";
                case "0" -> null;
                default -> {
                    System.out.println("Invalid entry, please try again.\n");
                    yield "";
                }
            };

            if (cheeseName == null) {
                return;
            }
            if (cheeseName.isEmpty()) {
                continue;
            }

            String extraPrice = switch (sandwich.getSize()) {
                case "4\"" -> "$0.30";
                case "8\"" -> "$0.60";
                default -> "$0.90";
            };

            boolean extra = false;
            while (true) {
                System.out.println("Would you like to add extra for " + extraPrice + "? Enter [Y] Yes or [N] No\n");
                System.out.println("Your choice:");
                String choice = scanner.nextLine().trim().toUpperCase();
                if (choice.equals("Y") || choice.equals("YES")) {
                    extra = true;
                    break;
                } else if (choice.equals("N") || choice.equals("NO")) {
                    break;
                } else {
                    System.out.println("Invalid entry, please try again.\n");
                }
            }

            sandwich.addTopping(new Cheese(cheeseName, extra));
        }
    }

    private void addRegularToppings(Sandwich sandwich) {
        while (true) {
            System.out.println("Select a regular topping (or [0] to finish):\n" +
                    "  [1] Lettuce     [2] Peppers     [3] Onions\n" +
                    "  [4] Tomatoes    [5] Jalapeños   [6] Cucumbers\n" +
                    "  [7] Pickles     [8] Guacamole   [9] Mushrooms\n" +
                    "  [0] Done / No toppings\n");

            String input = scanner.nextLine().trim();
            String toppingName = switch (input) {
                case "1" -> "Lettuce";
                case "2" -> "Peppers";
                case "3" -> "Onions";
                case "4" -> "Tomatoes";
                case "5" -> "Jalapeños";
                case "6" -> "Cucumbers";
                case "7" -> "Pickles";
                case "8" -> "Guacamole";
                case "9" -> "Mushrooms";
                case "0" -> null;
                default -> {
                    System.out.println("Invalid entry, please try again.\n");
                    yield "";
                }
            };

            if (toppingName == null) {
                return;
            }
            if (toppingName.isEmpty()) {
                continue;
            }

            sandwich.addTopping(new RegularTopping(toppingName));
        }
    }

    private void addSauces(Sandwich sandwich){
        while (true) {
            System.out.println("Select a sauce (or [0] to finish):\n" +
                    "  [1] Mayo             [2] Mustard          [3] Ketchup\n" +
                    "  [4] Italian          [5] Thousand Island  [6] Vinaigrette\n" +
                    "  [7] Ranch\n" +
                    "  [0] Done / No sauces\n");

            String input = scanner.nextLine().trim();
            String sauceName = switch (input) {
                case "1" -> "Mayo";
                case "2" -> "Mustard";
                case "3" -> "Ketchup";
                case "4" -> "Italian";
                case "5" -> "Thousand Island";
                case "6" -> "Vinaigrette";
                case "7" -> "Ranch";
                case "0" -> null;
                default -> {
                    System.out.println("Invalid entry, please try again.\n");
                    yield "";
                }
            };

            if (sauceName == null) {
                return;
            }
            if (sauceName.isEmpty()) {
                continue;
            }

            sandwich.addTopping(new Sauce(sauceName));
        }
    }

    private boolean askToasted() {
        while (true) {
            System.out.println("Would you like it toasted?\nPlease enter [Y] Yes or [N] No\n");

            String option = scanner.nextLine().trim().toUpperCase();
            switch (option) {
                case "Y", "YES" -> {
                    return true;
                }
                case "N", "NO" -> {
                    return false;
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
        }
    }

    private Drink chooseDrink(){
        String size;
        while (true) {
            System.out.println("Select a size:\n\t[1] Small\n\t[2] Medium\n\t[3] Large\n");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    size = "Small";
                }
                case "2" -> {
                    size = "Medium";
                }
                case "3" -> {
                    size = "Large";
                }
                default -> {
                    System.out.println("Invalid entry, please try again.\n");
                    continue;
                }
            }
            break;
        }

        while (true) {
            System.out.println("Select a drink:\n" +
                    "  [1] Cola      [2] Lemonade\n" +
                    "  [3] Iced Tea  [4] Water\n" +
                    "  [0] Done / Cancel\n");
            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> {
                    return new Drink(size, "Cola");
                }
                case "2" -> {
                    return new Drink(size, "Lemonade");
                }
                case "3" -> {
                    return new Drink(size, "Iced Tea");
                }
                case "4" -> {
                    return new Drink(size, "Water");
                }
                case "0" -> {
                    return null;
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
        }
    }

    private Chips chooseChips() {
        while (true) {
            System.out.println("Select a chip flavor:\n" +
                    "  [1] Classic          [2] BBQ\n" +
                    "  [3] Sour Cream       [4] Salt and Vinegar\n" +
                    "  [0] Cancel\n");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    return new Chips("Classic");
                }
                case "2" -> {
                    return new Chips("BBQ");
                }
                case "3" -> {
                    return new Chips("Sour Cream");
                }
                case "4" -> {
                    return new Chips("Salt and Vinegar");
                }
                case "0" -> {
                    return null;
                }
                default -> System.out.println("Invalid entry, please try again.\n");
            }
        }
    }
}

