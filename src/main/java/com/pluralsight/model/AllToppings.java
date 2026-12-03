package com.pluralsight.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class AllToppings {
    private final List<Topping> meats = new ArrayList<>();
    private final List<Topping> cheeses = new ArrayList<>();
    private final List<Topping> regularToppings = new ArrayList<>();
    private final List<Topping> sauces = new ArrayList<>();
    private final List<Topping> sides = new ArrayList<>();

    public AllToppings() {

            // MEATS
            meats.add(new Topping("Steak",
                    new BigDecimal("1.00"), new BigDecimal("2.00"), new BigDecimal("3.00"),
                    new BigDecimal("0.50"), new BigDecimal("1.00"), new BigDecimal("1.50")));

            meats.add(new Topping("Ham",
                    new BigDecimal("1.00"), new BigDecimal("2.00"), new BigDecimal("3.00"),
                    new BigDecimal("0.50"), new BigDecimal("1.00"), new BigDecimal("1.50")));

            meats.add(new Topping("Salami",
                    new BigDecimal("1.00"), new BigDecimal("2.00"), new BigDecimal("3.00"),
                    new BigDecimal("0.50"), new BigDecimal("1.00"), new BigDecimal("1.50")));

            meats.add(new Topping("Roast Beef",
                    new BigDecimal("1.00"), new BigDecimal("2.00"), new BigDecimal("3.00"),
                    new BigDecimal("0.50"), new BigDecimal("1.00"), new BigDecimal("1.50")));

            meats.add(new Topping("Chicken",
                    new BigDecimal("1.00"), new BigDecimal("2.00"), new BigDecimal("3.00"),
                    new BigDecimal("0.50"), new BigDecimal("1.00"), new BigDecimal("1.50")));

            meats.add(new Topping("Bacon",
                    new BigDecimal("1.00"), new BigDecimal("2.00"), new BigDecimal("3.00"),
                    new BigDecimal("0.50"), new BigDecimal("1.00"), new BigDecimal("1.50")));

            // CHEESES
            cheeses.add(new Topping("American",
                    new BigDecimal("0.75"), new BigDecimal("1.50"), new BigDecimal("2.25"),
                    new BigDecimal("0.30"), new BigDecimal("0.60"), new BigDecimal("0.90")));

            cheeses.add(new Topping("Provolone",
                    new BigDecimal("0.75"), new BigDecimal("1.50"), new BigDecimal("2.25"),
                    new BigDecimal("0.30"), new BigDecimal("0.60"), new BigDecimal("0.90")));

            cheeses.add(new Topping("Cheddar",
                    new BigDecimal("0.75"), new BigDecimal("1.50"), new BigDecimal("2.25"),
                    new BigDecimal("0.30"), new BigDecimal("0.60"), new BigDecimal("0.90")));

            cheeses.add(new Topping("Swiss",
                    new BigDecimal("0.75"), new BigDecimal("1.50"), new BigDecimal("2.25"),
                    new BigDecimal("0.30"), new BigDecimal("0.60"), new BigDecimal("0.90")));

            // REGULAR TOPPINGS
            regularToppings.add(new Topping("Lettuce"));
            regularToppings.add(new Topping("Peppers"));
            regularToppings.add(new Topping("Onions"));
            regularToppings.add(new Topping("Tomatoes"));
            regularToppings.add(new Topping("Jalapenos"));
            regularToppings.add(new Topping("Cucumbers"));
            regularToppings.add(new Topping("Pickles"));
            regularToppings.add(new Topping("Guacamole"));
            regularToppings.add(new Topping("Mushrooms"));


            // SAUCES
            sauces.add(new Topping("Mayo"));
            sauces.add(new Topping("Mustard"));
            sauces.add(new Topping("Ketchup"));
            sauces.add(new Topping("Italian"));
            sauces.add(new Topping("Thousand Island"));
            sauces.add(new Topping("Vinaigrette"));

            // SIDES
            sides.add(new Topping("Au Jus"));
            sides.add(new Topping("Sauce"));

        }

    public List<Topping> getMeats() {
        return meats;
    }
    public List<Topping> getCheeses() {
        return cheeses;
    }
    public List<Topping> getRegularToppings() {
        return regularToppings;
    }
    public List<Topping> getSauces() {
        return sauces;
    }
    public List<Topping> getSides() {
        return sides;
    }
}
