package com.pluralsight.model;

import java.math.BigDecimal;

public class Chips implements OrderHistory{
    private final String chipType;
    private final BigDecimal price;

    public Chips(String type, BigDecimal price) {
        this.chipType = type;
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return """
               ---CHIPS---
               Chips: %s
               Price: %.2f""".formatted(chipType, price);
    }
}
