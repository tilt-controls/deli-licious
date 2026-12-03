package com.pluralsight.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Topping {
    private String toppingName;
    private BigDecimal price4;
    private BigDecimal price8;
    private BigDecimal price12;
    private BigDecimal extraPrice4;
    private BigDecimal extraPrice8;
    private BigDecimal extraPrice12;
    private boolean isExtra;

    public Topping(String toppingName, BigDecimal price4, BigDecimal price8, BigDecimal price12, BigDecimal extraPrice4, BigDecimal extraPrice8, BigDecimal extraPrice12) {
        this.toppingName = toppingName;
        this.price4 = price4;
        this.price8 = price8;
        this.price12 = price12;
        this.extraPrice4 = extraPrice4;
        this.extraPrice8 = extraPrice8;
        this.extraPrice12 = extraPrice12;
    }

    public Topping createTopping(Topping topping) {
        return new Topping(toppingName, price4, price8, price12, extraPrice4, extraPrice8, extraPrice12);
    }

    public boolean isExtra() {
        return isExtra;
    }

    public void setExtra(boolean extra) {
        isExtra = extra;
    }

    public Topping(String name) {
        this.toppingName = name;
    }

    public String getToppingName() {
        return toppingName;
    }

    public BigDecimal getPrice4() {
        return price4;
    }

    public BigDecimal getPrice8() {
        return price8;
    }

    public BigDecimal getPrice12() {
        return price12;
    }

    public BigDecimal getExtraPrice4() {
        return extraPrice4;
    }

    public BigDecimal getExtraPrice8() {
        return extraPrice8;
    }

    public BigDecimal getExtraPrice12() {
        return extraPrice12;
    }

    @Override
    public String toString() {
        return toppingName;
    }

}


