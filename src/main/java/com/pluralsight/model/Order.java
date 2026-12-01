package com.pluralsight.model;

import java.util.ArrayList;

public class Order {
    private ArrayList<Drink> drinks = new ArrayList<>();
    private ArrayList<Sandwich> sandwiches = new ArrayList<>();
    private ArrayList<Chips> chips = new ArrayList<>();

    public Order() {
    }

    public void addDrink(Drink drink){
        this.drinks.add(drink);
    }

    public void  addSandwich(Sandwich sandwich){
        this.sandwiches.add(sandwich);
    }

    public void addChips(Chips chips){
        this.chips.add(chips);
    }
}
