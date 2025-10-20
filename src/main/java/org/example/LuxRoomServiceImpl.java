package org.example;

import org.example.rooms.*;

public class LuxRoomServiceImpl implements LuxRoomService<LuxRoom> {
    //private final RoomServiceImpl baseService = new RoomServiceImpl();
    // Можно еще так не передавая в параметры базовый сервис, еще как вариант просто override всех методов по новой сделать
    //private final RoomService<LuxRoom> baseService;
    // Так тоже вариант
    private final RoomService<Room> baseService;
    // Но в задании вроде нет конкретных требований, так что возьму вот эту реализацию, почему нет
    public LuxRoomServiceImpl(RoomService<Room> baseService) {
        this.baseService = baseService;
    }

    @Override
    public void clean(LuxRoom room) {
        baseService.clean(room);
    }

    @Override
    public void reserve(LuxRoom room) {
        baseService.reserve(room);
    }

    @Override
    public void free(LuxRoom room) {
        baseService.free(room);
    }

    @Override
    public void foodDelivery(LuxRoom room) {
        System.out.println("Доставка еды в люкс-комнату " + room.getNumber() + ".");
    }
}
