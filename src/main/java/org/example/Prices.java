package org.example;

public enum Prices {
    ECONOMY(500),
    STANDARD(1000),
    LUX(2000),
    ULTRA_LUX(3000);

    private final int price;

    Prices(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
