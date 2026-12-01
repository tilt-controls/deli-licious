package com.pluralsight.model;

import java.math.BigDecimal;

public class Chips {
    private String chipType;
    private BigDecimal price;

    public Chips(String type, BigDecimal price) {
        this.chipType = type;
        this.price = price;
    }

    @Override
    public String toString() {
        return """
               ===CHIPS===
               Chips: %s
               Price: %.2f""".formatted(chipType, price);
    }

    public String getType() {
        return chipType;
    }

    public void setType(String type) {
        this.chipType = type;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
