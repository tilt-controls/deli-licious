package com.pluralsight;

import com.pluralsight.model.Drink;
import com.pluralsight.model.Order;
import com.pluralsight.ui.UserInterface;

public class App {
    public static void main(String[] args) {
        UserInterface ui = new UserInterface();

        ui.runHomeScreen();
    }
}
