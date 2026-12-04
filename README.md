# Deli-cous POS

A console-based Point of Sale (POS) application built for Ama's Deli-cous Deli.

## Description of the Project

This object-oriented console application simulates a POS system for a Deli or sandwich shop. 
It is composed of many different classes that rely on one another to make the POS functional.
The customer is able to make their own sandwich, order a premade or signature sandwich and customize the toppings. 
The program also accurately calculates price and saves the receipt to the dedicated receipt folder.

## Class Diagram

![Class Diagram](images/deli-cous.drawio.png)

## Features

- **Order Management:** Start a new order, add multiple items (`Sandwich`, `Drink`, `Chips`), review the current cart, add more items during checkout, or cancel an order completely.
- **Custom Sandwich Builder:**
    * Choose a sandwich size (`4"`, `8"`, `12"`), bread type (`White`, `Wheat`, `Rye`, `Wrap`), and whether to toast or not.
    * Add premium toppings (**Meats** and **Cheeses** with extra-portion pricing based on sandwich size) and included **Regular Toppings** and **Sauces**.
- **Drinks & Chips:** Choose a drink size (`Small`, `Medium`, `Large`) and flavor, as well as chip varieties with the correct pricing.
- **Automated Receipt Generation:** Confirmed orders write a formatted receipt to `receipts/yyyyMMdd-HHmmss.txt`.

## User Stories

- As a cashier, I want a Home Screen to start a new order or exit the application.
- As a customer, I want to build a custom sandwich with bread, size, toppings, and toasting so I can add it to my order.
- As a customer, I want to be able to add drinks and chips to my order.
- As a cashier, I want to review the order summary and total cost at checkout while preventing empty orders.
- As a store owner, I want confirmed orders to be saved as timestamped receipt files so we have a record of every sale.


## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/Main.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'Main.main()'.

### Data and configuration

- - `receipts/` : where `.txt` receipt files (`yyyyMMdd-HHmmss.txt`) are stored.

## Technologies Used

- Java 17
- IntelliJ IDEA

## Demo

![Main menu](images/menu.png)

![One feature in action](images/feat.gif)

## A piece of code I am proud of

```java
private void addMeats(Sandwich sandwich) {
  ...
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
                  ...
        }
```
I'm so proud of my add meat method because it used to be a huge block of code that had about 6 repeating huge blocks, 
and I struggled with condensing it until I got something that worked.


## Future Work

- I think I'd like to add more drink options like different soda's, and juices, as well as flavored lemonades and iced tea's.

## Resources

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- W3 Schools

## Author

- **Amanda Charles**

## Thanks

- Thank you to Raymond for answering my questions
- Everyone for their time and attention
