package com.pluralsight.model;

import java.math.BigDecimal;

public class Drink implements OrderHistory {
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
    public Drink() {}

    @Override
    public String toString() {
        return """
                ---DRINK---
                Flavor: %s
                Size: %s
                Price: $%.2f""".formatted(getFlavor(), getSize(), getPrice());
    }

    public BigDecimal getPrice() {
        if (getSize().equalsIgnoreCase("small")) {
            this.price = new BigDecimal("2.00");
        } else if (getSize().equalsIgnoreCase("medium")) {
            this.price = new BigDecimal("2.50");
        } else if (getSize().equalsIgnoreCase("large")) {
            this.price = new BigDecimal("3.00");
        } else {
            this.price = new BigDecimal("0.00");
        } return this.price;
    }
    public String getSize() {
        return drinkSize;
    }
    public String getFlavor() {
        return flavor;
    }
    public void setDrinkSize(String drinkSize) {
        this.drinkSize = drinkSize;
    }
    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }
}
