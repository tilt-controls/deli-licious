package com.pluralsight.model;

import java.math.BigDecimal;

public class Topping {
    private String toppingType;
    private String toppingName;
    private BigDecimal price;

    public Topping(String toppingType, String toppingName, BigDecimal price) {
        this.toppingType = toppingType;
        this.toppingName = toppingName;
        this.price = price;
    }

    public String getToppingType() {
        return toppingType;
    }

    public void setToppingType(String toppingType) {
        this.toppingType = toppingType;
    }

    public String getToppingName() {
        return toppingName;
    }

    public void setToppingName(String toppingName) {
        this.toppingName = toppingName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
