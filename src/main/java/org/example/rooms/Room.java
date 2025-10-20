package org.example.rooms;

import java.util.Random;
//Запрет на создание абстрактом
public abstract class Room {
    private final int number;
    private final int maxPeople;
    private final int pricePerNight;
    private boolean isReserved;

    public Room(int number, int pricePerNight) {
        this.number = number;
        this.pricePerNight = pricePerNight;
        this.maxPeople = new Random().nextInt(4) + 1;
        this.isReserved = false;
    }

    public int getNumber() {
        return number;
    }

    public int getMaxPeople() {
        return maxPeople;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public boolean isReserved() {
        return isReserved;
    }

    public void setReserved(boolean reserved) {
        isReserved = reserved;
    }
}