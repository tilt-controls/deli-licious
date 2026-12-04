package com.pluralsight.ui;
import com.pluralsight.data.ReceiptWriter;
import com.pluralsight.model.*;
import java.math.BigDecimal;
import java.util.*;

public class UserInterface {
    static Scanner scanner = new Scanner(System.in);
    static AllToppings allToppings = new AllToppings();
    static ReceiptWriter receiptWriter = new ReceiptWriter();

    public UserInterface() {
    }

    // MAIN MENUS
    public void runHomeScreen() {
        int command;
        do {
            System.out.println();
            System.out.println("=== Home ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            command = promptForInt("Enter a command: ");

            switch (command) {
                case 1 -> runOrderScreen();

                case 0 -> System.out.println("Good Bye!");

                default -> System.out.println("Unknown Command! Try again.");
            }
        } while (command!=0);
    }
    public void runOrderScreen() {
        int command;
        Order order = new Order();
        List<OrderHistory> orderHistory = new ArrayList<>();
        do {
            System.out.println();
            System.out.println("=== Order ===");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            order.displayOrder();
            command = promptForInt("Enter a command: ");

            switch (command) {
                case 1 -> runSandwichScreen(order, orderHistory);

                case 2 -> runDrinkScreen(order, orderHistory);

                case 3-> runChipsScreen(order, orderHistory);

                case 4 -> {
                    boolean checkoutCompleted = runCheckoutScreen(order, orderHistory);
                    if (checkoutCompleted) {
                        command = 0;
                    }
                }

                case 0 -> {
                    System.out.println("Good Bye!");
                    return;
                }

                default -> System.out.println("Unknown Command! Try again.");
            }
        } while (command!=0);
    }

    // SANDWICH SCREEN OPTIONS
    public void runSandwichSizeScreen(Sandwich sandwich) {
        int command;
        do {
            System.out.println();
            System.out.println("=== Size ===");
            System.out.println("1) 4\"");
            System.out.println("2) 8\"");
            System.out.println("3) 12\"");
            command = promptForInt("Enter command number: ");

         switch (command) {
            case 1 -> sandwich.setSize(4);
            case 2 -> sandwich.setSize(8);
            case 3 -> sandwich.setSize(12);
            default -> System.out.println("Unknown Command! Try again.");

        } } while (command < 1 || command > 3);
    }
    public void runBreadScreen(Sandwich sandwich) {
        int command;
        do {
            System.out.println();
            System.out.println("=== Bread ===");
            System.out.println("1) White");
            System.out.println("2) Wheat");
            System.out.println("3) Rye");
            System.out.println("4) Wrap");
            command = promptForInt("Enter number: ");

        switch (command) {
            case 1 -> sandwich.setBreadType("White");
            case 2 -> sandwich.setBreadType("Wheat");
            case 3 -> sandwich.setBreadType("Rye");
            case 4 -> sandwich.setBreadType("Wrap");
            default -> System.out.println("Unknown Command! Try again.");}

        } while (command < 1 || command > 4);
    }
    public void runMeatsScreen(Sandwich sandwich) {
        boolean isExtra;
        int command;
        do {
            System.out.println();
            System.out.println("=== Meats ===");
            System.out.println("1) Steak");
            System.out.println("2) Ham");
            System.out.println("3) Salami");
            System.out.println("4) Roast Beef");
            System.out.println("5) Chicken");
            System.out.println("6) Bacon");
            System.out.println("0) Continue to Cheeses");
            command = promptForInt("Enter number: ");

            // Uses list to create new topping for sandwich
            if (command >= 1 && command <= 6) {
            Topping selectedTopping = allToppings.getMeats().get(command-1);
            Topping sandwichTopping = selectedTopping.createTopping();
            sandwich.addTopping(sandwichTopping);

            isExtra = promptForBoolean("Would you like extra? (y/n): ");
            sandwichTopping.setExtra(isExtra);
            } else if (command!=0) {
                System.out.println("Unknown Command! Try again.");
            }

        } while (command!=0);
    }
    public void runCheeseScreen(Sandwich sandwich) {
        boolean isExtra;
        int command;
        do {
            System.out.println();
            System.out.println("=== Cheeses ===");
            System.out.println("1) American");
            System.out.println("2) Provolone");
            System.out.println("3) Cheddar");
            System.out.println("4) Swiss");
            System.out.println("0) Continue to Toppings");
            command = promptForInt("Enter number: ");
            if (command >= 1 && command <= 4) {

                // Add topping
                Topping selectedTopping = allToppings.getCheeses().get(command - 1);
                Topping sandwichTopping = selectedTopping.createTopping();
                sandwich.addTopping(sandwichTopping);

                isExtra = promptForBoolean("Would you like extra? (y/n): ");
                sandwichTopping.setExtra(isExtra);

            } else if (command!=0) {
                System.out.println("Unknown Command! Try again.");
            }
        } while (command!=0);
    }
    public void runRegularToppingsScreen(Sandwich sandwich) {
        int command;
        do {
            System.out.println();
            System.out.println("=== Regular Toppings ===");
            System.out.println("1) Lettuce");
            System.out.println("2) Peppers");
            System.out.println("3) Onions");
            System.out.println("4) Tomatoes");
            System.out.println("5) Jalapenos");
            System.out.println("6) Cucumbers");
            System.out.println("7) Pickles");
            System.out.println("8) Guacamole");
            System.out.println("9) Mushrooms");
            System.out.println("0) Continue to Sauces");
            command = promptForInt("Enter number: ");

            if (command >= 1 && command <= 9) {
                sandwich.addTopping(allToppings.getRegularToppings().get(command-1));
            } else if (command!=0) {
                System.out.println("Unknown Command! Try again.");
            }

        } while (command != 0);
    }
    public void runSaucesScreen(Sandwich sandwich) {
        int command;
        do {
            System.out.println();
            System.out.println("=== Sauces ===");
            System.out.println("1) Mayo");
            System.out.println("2) Mustard");
            System.out.println("3) Ketchup");
            System.out.println("4) Italian");
            System.out.println("5) Thousand Island");
            System.out.println("6) Vinaigrette");
            System.out.println("0) Continue to Toasted Options");

            command = promptForInt("Enter number: ");

            if (command >= 1 && command <= 6) {
                sandwich.addTopping(allToppings.getSauces().get(command-1));
            } else if (command!=0) {
                System.out.println("Unknown Command! Try again.");
            }
        } while (command != 0);
    }
    public void runToastedScreen(Sandwich sandwich) {
        System.out.println();
        System.out.println("=== Toasted ===");
        boolean isToasted = promptForBoolean("Would you like the sandwich toasted? (y/n): ");
        sandwich.setToasted(isToasted);
        System.out.println("One question left!");
        System.out.println();
    }
    public void runSidesScreen(Sandwich sandwich) {
        int command;
        do {
            System.out.println("=== Sides ===");
            System.out.println("1) Au Jus");
            System.out.println("2) Sauce");
            System.out.println("0) Finalize Sandwich");
            command = promptForInt("Enter number: ");

            if (command >= 1 && command <= 2) {
                sandwich.addSide(allToppings.getSides().get(command-1));
            } else if (command!=0) {
                System.out.println("Unknown Command! Try again.");
            }
        } while (command!=0);
    }

    // ORDER ITEMS
    public void runSandwichScreen(Order order, List<OrderHistory> orderHistory) {
        Sandwich sandwich = new Sandwich();

        // Sandwich size
        runSandwichSizeScreen(sandwich);

        // Sandwich bread
        runBreadScreen(sandwich);

        // Sandwich meat
        runMeatsScreen(sandwich);

        // Sandwich cheese
        runCheeseScreen(sandwich);

        // Sandwich toppings
        runRegularToppingsScreen(sandwich);

        // Sandwich sauces
        runSaucesScreen(sandwich);

        // Sandwich toasted
        runToastedScreen(sandwich);

        // Sandwich sides
        runSidesScreen(sandwich);
        order.addSandwich(sandwich);
        orderHistory.add(sandwich);
    }
    public void runDrinkScreen(Order order, List<OrderHistory> orderHistory) {
        int command;
        do {
            System.out.println();
            System.out.println("=== Flavors ===");
            System.out.println("1) Coke");
            System.out.println("2) Sprite");
            System.out.println("3) Dr. Pepper");
            System.out.println("4) Rootbeer");
            System.out.println("5) Blue Powerade");
            command = promptForInt("Enter number: ");

            if (command >= 1 && command <= 5) {
                Drink drink = new Drink();

                switch (command) {
                    case 1 -> drink.setFlavor("Coke");
                    case 2 -> drink.setFlavor("Sprite");
                    case 3 -> drink.setFlavor("Dr. Pepper");
                    case 4 -> drink.setFlavor("Rootbeer");
                    case 5 -> drink.setFlavor("Blue Powerade");
                }
                System.out.println("=== Size ===");
                System.out.println("1) Small");
                System.out.println("2) Medium");
                System.out.println("3) Large");
                command = promptForInt("Enter number: ");

                if (command >= 1 && command <= 3) {
                    switch (command) {
                        case 1 -> drink.setDrinkSize("Small");
                        case 2 -> drink.setDrinkSize("Medium");
                        case 3 -> drink.setDrinkSize("Large");
                    }
                }

                order.addDrink(drink);
                orderHistory.add(drink);
                System.out.println("Drink added successfully!");
                pressEnterToContinue();
            } else{
                System.out.println("Invalid command! Try again.");
            }
        } while (command < 1 || command > 3);



    }
    public void runChipsScreen(Order order, List<OrderHistory> orderHistory) {
        int command;
        do {
            System.out.println();
            System.out.println("=== Chips ===");
            System.out.println("1) Doritos");
            System.out.println("2) Lays");
            System.out.println("3) Cheetos");
            command = promptForInt("Enter number: ");

            if (command >= 1 && command <= 3) {
                Chips chips = new Chips();

                switch (command) {
                    case 1 -> chips.setChipType("Doritos");
                    case 2 -> chips.setChipType("Lays");
                    case 3 -> chips.setChipType("Cheetos");
                }
                order.addChips(chips);
                orderHistory.add(chips);
                System.out.println("Chips added successfully!");
                pressEnterToContinue();
            } else{
            System.out.println("Invalid command! Try again.");
        }
            } while (command < 1 || command > 3);

    }

    // FINALIZE ORDER
    public boolean runCheckoutScreen(Order order, List<OrderHistory> orderHistory) {
        if (order.isEmpty()) {
            System.out.println("There is no order! Returning to menu....");
            return false;
        }

        // Display order items
        System.out.println();
        System.out.println("=== Checkout ===");
        order.displayOrder();
        System.out.println("TOTAL: $" + order.calculateTotal());

        // Ask if order should be saved
        boolean confirmOrCancel = promptForBoolean("Confirm or Cancel? (y/n): ");
        if (confirmOrCancel) {
            receiptWriter.saveReceipt(order);
            System.out.println("Confirmed!");
        } else {
            System.out.println("Cancelled!");
        }

        pressEnterToContinue();
        return true;
    }

    // MISCELLANEOUS
    public static int promptForInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
    public static String promptForString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("This can't be blank.");
            } else if (input.contains("|")) {
                System.out.println("Please don't use the | character.");
            } else {
                return input;
            }
        }
    }
    public static boolean promptForBoolean(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("y")) {
                return true;
            }
            else if (input.equalsIgnoreCase("n")){
                return false;
            }
            else if (input.isEmpty()) {
                System.out.println("This can't be blank.");
            } else if (input.contains("|")) {
                System.out.println("Please don't use the | character.");
            }  else {
                System.out.println("Invalid input! Enter y or n.");
            }
        }
    }
    public static void pressEnterToContinue() {
        System.out.println();
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
}
