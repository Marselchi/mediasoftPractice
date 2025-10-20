package org.example.rooms;

//Можно было все такие одностроковые классы в один файл но буду придерживаться номальной структуры
public abstract class ProRoom extends Room {
    public ProRoom(int number, int pricePerNight) {
        super(number, pricePerNight);
    }
}