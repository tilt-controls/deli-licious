package com.pluralsight.model;

import java.math.BigDecimal;

public class Drink {
    private String drinkSize;
    private String flavor;
    private BigDecimal price;

    public Drink(String size, String flavor) {
        this.drinkSize = size;
        this.flavor = flavor;

        if (size.equalsIgnoreCase("small")) {
            this.price = new BigDecimal("2.00");
        } else if (size.equalsIgnoreCase("medium")) {
            this.price = new BigDecimal("2.50");
        } else if (size.equalsIgnoreCase("large")) {
            this.price = new BigDecimal("3.00");
        } else {
            throw new IllegalArgumentException("Invalid drink size");
        }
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
