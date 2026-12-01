package com.pluralsight.model;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich{
    private String breadType;
    private String breadSize;
    private ArrayList<Topping> toppings;
    private boolean isToasted;
    private BigDecimal price;

    public Sandwich(String breadType, String size, ArrayList<Topping> toppings, boolean isToasted, BigDecimal price) {
        this.breadType = breadType;
        this.breadSize = size;
        this.toppings = toppings;
        this.isToasted = isToasted;
        this.price = price;
    }

    public Sandwich() {}

    public void addTopping(Topping topping){
        this.toppings.add(topping);
    }

    public String getBreadType() {
        return breadType;
    }

    public void setBreadType(String breadType) {
        this.breadType = breadType;
    }

    public String getSize() {
        return breadSize;
    }

    public void setSize(String size) {
        this.breadSize = size;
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
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
