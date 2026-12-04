package com.pluralsight.model;

import java.math.BigDecimal;

public class Topping {
    private String toppingName;
    private BigDecimal price4;
    private BigDecimal price8;
    private BigDecimal price12;
    private BigDecimal extraPrice4;
    private BigDecimal extraPrice8;
    private BigDecimal extraPrice12;
    private boolean isExtra;

    // Constructor for premium toppings
    public Topping(String toppingName, BigDecimal price4, BigDecimal price8, BigDecimal price12, BigDecimal extraPrice4, BigDecimal extraPrice8, BigDecimal extraPrice12) {
        this.toppingName = toppingName;
        this.price4 = price4;
        this.price8 = price8;
        this.price12 = price12;
        this.extraPrice4 = extraPrice4;
        this.extraPrice8 = extraPrice8;
        this.extraPrice12 = extraPrice12;
    }

    // Constructor for free toppings
    public Topping(String name) {
        this.toppingName = name;
    }

    // Create new topping from list for sandwich
    public Topping createTopping() {
        return new Topping(toppingName, price4, price8, price12, extraPrice4, extraPrice8, extraPrice12);
    }

    // Base prices for toppings
    public BigDecimal getPrice4() {
        return price4;
    }
    public BigDecimal getPrice8() {
        return price8;
    }
    public BigDecimal getPrice12() {
        return price12;
    }

    // Upcharges for extra toppings
    public BigDecimal getExtraPrice4() {
        return extraPrice4;
    }
    public BigDecimal getExtraPrice8() {
        return extraPrice8;
    }
    public BigDecimal getExtraPrice12() {
        return extraPrice12;
    }

    public boolean isExtra() {
        return isExtra;
    }
    public void setExtra(boolean extra) {
        isExtra = extra;
    }

    public void setToppingName(String toppingName) {
        this.toppingName = toppingName;
    }

    @Override
    public String toString() {
        return toppingName;
    }

}


