package com.pluralsight.ui;

import com.pluralsight.menu.Sandwich;
import com.pluralsight.order.Order;

import java.util.Scanner;

public class PosScreen {
    private Order order;
    Scanner scanner = new Scanner(System.in);

    public PosScreen() {

    }

    public void start(){

    }

    public void showHomeScreen(){
        System.out.println("\nWelcome to Ama's Deli-cous Deli!");
        System.out.println("What can we do you for?\n");
        System.out.println("[1] Start a new order\n[0] Exit\n");
        System.out.println("Your choice:\n");

        int choice = scanner.nextInt();
        switch (choice){
            case 1 -> showOrderScreen();
            case 2 -> System.out.println("See you next time!\n");
            default -> System.out.println("Invalid option, please try again.\n");
        }
    }

    public void showOrderScreen(){
        System.out.println("[1] Add Sandwich\n [2] Add Drink [3] Add Chips [4] Checkout [0] Cancel Order\n");
        System.out.println("\n Your choice: \n");
        int choice = scanner.nextInt();
        switch (choice){
            case 1 -> buildSandwich();
            case 2 -> addDrink();
            case 3 -> addChips();
            case 4 -> checkout();
            case 0 -> {
                System.out.println("Order cancelled.\n");
                showHomeScreen();
            }
            default -> System.out.println("Invalid option, please try again.\n");
        }
    }

    public Sandwich buildSandwich(){
        Sandwich newSandwich;
        System.out.println("Please select your bread:\n\t[1]White\n\t[2]Wheat\n\t[3]Rye\n\t[4]Wrap\n");

        int choice = scanner.nextInt();
        switch ()

    }

    public Drink addDrink(){

    }

    public Chips addChips(){

    }

    public void checkout(){

    }
}
