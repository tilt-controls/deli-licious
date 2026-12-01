package com.pluralsight.model;

import java.math.BigDecimal;

public class Drink {
    private String drinkSize;
    private String flavor;
    private BigDecimal price;

    public Drink(String size, String flavor) {
        this.drinkSize = size;
        this.flavor = flavor;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getSize() {
        return drinkSize;
    }

    public void setSize(String size) {
        this.drinkSize = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }
}
