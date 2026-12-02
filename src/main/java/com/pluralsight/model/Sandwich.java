package com.pluralsight.model;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich{
    private String breadType;
    private int size;
    private ArrayList<Topping> toppings;
    private boolean isToasted;
    private BigDecimal price;
    private ArrayList<Topping> sides;


    public Sandwich(String breadType, int size, ArrayList<Topping> toppings, boolean isToasted, BigDecimal price) {
        this.breadType = breadType;
        this.size = size;
        this.toppings = toppings;
        this.isToasted = isToasted;
        this.price = price;
        this.sides = new ArrayList<>();
    }

    public Sandwich() {
        this.toppings = new ArrayList<>();
        this.sides = new ArrayList<>();
    }

    public BigDecimal calculateTotal(Sandwich sandwich){
        BigDecimal sandwichPrice = BigDecimal.ZERO;
        if (sandwich.getSize() == 4) {
            sandwichPrice = new BigDecimal("5.50");
        } else if (sandwich.getSize() == 8) {
            sandwichPrice = new BigDecimal("7.00");
        } else {
            sandwichPrice = new BigDecimal("8.50");
        }
        return sandwichPrice.add(calculateMeatAndCheese(sandwich));
    }
    public BigDecimal calculateMeatAndCheese(Sandwich sandwich){
        BigDecimal total = BigDecimal.ZERO;
        for (Topping topping : sandwich.getToppings()) {
            if (topping.getPrice4() == null) {
                continue;
            }
            if (sandwich.getSize() == 4) {
                if (topping.isExtra()) {
                    total = total.add(topping.getPrice4().add(topping.getExtraPrice4()));
                } else {
                    total = total.add(topping.getPrice4());
                }
            } else if (sandwich.getSize() == 8) {
                if  (topping.isExtra()) {
                    total = total.add(topping.getPrice8().add(topping.getExtraPrice8()));
                } else {
                    total = total.add(topping.getPrice8());
                }
            } else if (sandwich.getSize() == 12) {
                if  (topping.isExtra()) {
                    total = total.add(topping.getPrice12().add(topping.getExtraPrice12()));
                } else  {
                    total = total.add(topping.getPrice12());
                }
            }
        } return total;
    }


    public void addTopping(Topping topping){
        this.toppings.add(topping);
    }

    public String getBreadType() {
        return breadType;
    }

    public void setBreadType(String breadType) {
        this.breadType = breadType;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(ArrayList<Topping> toppings) {
        this.toppings = toppings;
    }

    public boolean isToasted() {
        return isToasted;
    }

    public void setToasted(boolean toasted) {
        isToasted = toasted;
    }

    public BigDecimal getPrice() {
        return calculateTotal(this);
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void addSide(Topping topping){
        this.sides.add(topping);
    }


    @Override
    public String toString() {
        return """
            ---SANDWICH---
            Bread: %s
            Size: %d"
            Toasted: %s
            Toppings: %s
            Sides: %s
            Price: $%.2f""".formatted(
                breadType,
                size,
                isToasted ? "Yes" : "No",
                toppings,
                sides,
                getPrice()
        );
    }
}
