package com.pluralsight;

import com.pluralsight.model.Drink;
import com.pluralsight.model.Order;
import com.pluralsight.ui.UserInterface;

public class App {
    public static void main(String[] args) {
        UserInterface ui = new UserInterface();

        ui.runHomeScreen();

//        Drink drink = new Drink("small", "dr pepper");
//        System.out.println("drink price: " + drink.getPrice());
//        Order order = new Order();
//        order.addDrink(drink);
//        System.out.println("Total: " + order.calculateTotal());
    }
}
