package com.pluralsight.model;

import java.math.BigDecimal;

public class Chips implements OrderHistory{
    private String chipType;
    private final BigDecimal price = new BigDecimal("1.50");

    public Chips(String chipType) {
        this.chipType = chipType;
    }
    public Chips() {}

    public void setChipType(String chipType) {
        this.chipType = chipType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return """
               ---CHIPS---
               Chips: %s
               Price: $%.2f""".formatted(chipType, price);
    }
}
