package com.pluralsight.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Drink> drinks = new ArrayList<>();
    private List<Sandwich> sandwiches = new ArrayList<>();
    private List<Chips> chips = new ArrayList<>();
    private BigDecimal total;

    public Order() {
    }

    public void displayOrder() {
        System.out.println("===Your Items===");
        sandwiches.forEach(System.out::println);
        chips.forEach(System.out::println);
        drinks.forEach(System.out::println);
    }

    public BigDecimal getTotal() {
        return total;
    }
    public BigDecimal calculateTotal() {
        BigDecimal drinksTotal = drinks.stream()
                .map(Drink::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal sandwichTotal = sandwiches.stream()
                .map(Sandwich::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal chipsTotal = chips.stream()
                .map(Chips::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return drinksTotal.add(sandwichTotal.add(chipsTotal));
    }

    public void addDrink(Drink drink){
        this.drinks.add(drink);
    }
    public void addSandwich(Sandwich sandwich){
        this.sandwiches.add(sandwich);
    }
    public void addChips(Chips chips){
        this.chips.add(chips);
    }

    public List<Drink> getDrinks() {
        return drinks;
    }
    public List<Sandwich> getSandwiches() {
        return sandwiches;
    }
    public List<Chips> getChips() {
        return chips;
    }

    public boolean isEmpty() {
        return drinks.isEmpty() && sandwiches.isEmpty() && chips.isEmpty();
    }
}
