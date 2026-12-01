package com.pluralsight.model;

import java.math.BigDecimal;

public class Drink {
    private String drinkSize;
    private String flavor;
    private BigDecimal price;

    public Drink(String size, String flavor) {
        this.drinkSize = size.trim();
        this.flavor = flavor.trim();

        if (size.equalsIgnoreCase("small")) {
            this.price = new BigDecimal("2.00");
        } else if (size.equalsIgnoreCase("medium")) {
            this.price = new BigDecimal("2.50");
        } else if (size.equalsIgnoreCase("large")) {
            this.price = new BigDecimal("3.00");
        } else {
            this.price = new BigDecimal("0.00");
        }
    }

    @Override
    public String toString() {
        return """
                ===DRINK===
                Drink: %s
                Size: %s
                Price: %.2f
                ===========""".formatted(getFlavor(), getSize(), getPrice());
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
