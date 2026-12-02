package com.pluralsight.ui;
import com.pluralsight.model.*;

import java.math.BigDecimal;
import java.util.*;

public class UserInterface {
    static Scanner scanner = new Scanner(System.in);

    public UserInterface() {
    }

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
                case 1 -> addSandwich(order);

                case 2 -> addDrink(order);

                case 3-> addChips(order);

                case 4 -> checkout();

                case 0 -> System.out.println("Good Bye!");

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
            default -> System.out.println("Unknown Command! Try again.");
        }} while (command < 1 || command > 4);
    }
    public void runMeatsAndCheeseScreen(Sandwich sandwich) {
        AllToppings allToppings = new AllToppings();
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
            command = promptForInt("Enter number: ");
            isExtra = promptForBoolean("Would you like extra? (y/n): ");
            switch (command) {
                case 1 -> sandwich.addTopping(allToppings.getMeats().get(0));
                case 2 -> sandwich.addTopping(allToppings.getMeats().get(1));
                case 3 -> sandwich.addTopping(allToppings.getMeats().get(2));
                case 4 -> sandwich.addTopping(allToppings.getMeats().get(3));
                case 5 -> sandwich.addTopping(allToppings.getMeats().get(4));
                case 6 -> sandwich.addTopping(allToppings.getMeats().get(5));
                default -> System.out.println("Unknown Command! Try again.");
            }
        } while (command < 1 || command > 6);
    }
//    public void runToppingScreen(Sandwich sandwich) {
//        int command;
//        do {
//            System.out.println();
//            System.out.println("=== Meat ===");
//            System.out.println("1) Steak");
//            System.out.println("2) Ham");
//            System.out.println("3) Salami");
//            System.out.println("4) Roast Beef");
//            System.out.println("5) Chicken");
//            System.out.println("6) Bacon");
//            command = promptForInt("Enter number: ");
//
//            boolean extraMeat = promptForBoolean("Would you like extra meat? (y/n): ");
//
//        switch (command) {
//        }}
//    }


    public void addSandwich(Order order) {
        Sandwich sandwich = new Sandwich();
        runSandwichSizeScreen(sandwich);
        runBreadScreen(sandwich);
        pressEnterToContinue();
    }

    public void addDrink(Order order) {
        String drinkSize = promptForString("Drink size: ");
        while (!drinkSize.equalsIgnoreCase("small") && !drinkSize.equalsIgnoreCase("medium") && !drinkSize.equalsIgnoreCase("large")) {
                System.out.println("Invalid drink size! Try again.");
                drinkSize = promptForString("Drink size: ");
        }
        String drinkFlavor = promptForString("Drink flavor: ");
        Drink drink = new Drink(drinkSize, drinkFlavor);
        order.addDrink(drink);
        System.out.println("Drink added successfully!");
        pressEnterToContinue();
    }

    public void addChips(Order order) {
        String chipType = promptForString("Chips type: ");
        Chips chips = new Chips(chipType, new BigDecimal("1.50"));
        order.addChips(chips);
        pressEnterToContinue();
    }

    public void checkout() {
        System.out.println("TODO: Checkout");
        pressEnterToContinue();
    }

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
            if (input.isEmpty()) {
                System.out.println("This can't be blank.");
            } else if (input.contains("|")) {
                System.out.println("Please don't use the | character.");
            } else {
                return false;
            }
        }
    }
    public static void pressEnterToContinue() {
        System.out.println();
        System.out.print("Press Enter to go back to the menu...");
        scanner.nextLine();
    }
}
