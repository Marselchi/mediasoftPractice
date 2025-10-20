package org.example;


import org.example.rooms.*;

public class Main {
    public static void main(String[] args) {
        //Room room = new Room(111, Prices.STANDARD.getPrice()); блаблабла абстракт нельзя
        // технически можно new() {}, но это уже анонимный наследник, а если блокать полностью то это через
        // приватные конструкторы и я сомневаюсь что это было целью
        EconomyRoom economy = new EconomyRoom(101, Prices.ECONOMY.getPrice());
        StandardRoom standard = new StandardRoom(202, Prices.STANDARD.getPrice());
        LuxRoom lux = new LuxRoom(303, Prices.LUX.getPrice());
        UltraLuxRoom ultraLux = new UltraLuxRoom(404, Prices.ULTRA_LUX.getPrice());

        //RoomService
        RoomService<Room> roomService = new RoomServiceImpl();

        roomService.clean(economy);
        roomService.reserve(economy);
        roomService.reserve(standard);
        roomService.free(standard);
        try {
            roomService.reserve(economy); // Исключение на уже забронироованную
        } catch (RoomAlreadyReservedException e) {
            System.out.println(e.getMessage());
        }

        //LuxRoomService
        LuxRoomService<LuxRoom> luxService = new LuxRoomServiceImpl(roomService);

        luxService.clean(lux);
        luxService.reserve(lux);
        luxService.foodDelivery(lux);

        luxService.clean(ultraLux);
        luxService.reserve(ultraLux);
        luxService.foodDelivery(ultraLux);

        //luxService.foodDelivery(economy); мистер компилятор кричит что не наследник
    }
}