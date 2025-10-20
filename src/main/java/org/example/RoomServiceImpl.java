package org.example;

import org.example.rooms.Room;

public class RoomServiceImpl implements RoomService<Room> {
    @Override
    public void clean(Room room) {
        System.out.println("Комната " + room.getNumber() + " очищена");
    }

    @Override
    public void reserve(Room room) {
        if (room.isReserved()) {
            throw new RoomAlreadyReservedException("Комната " + room.getNumber() + " уже забронирована");
        }
        room.setReserved(true);
        System.out.println("Комната " + room.getNumber() + " забронирована");
    }

    @Override
    public void free(Room room) {
        room.setReserved(false);
        System.out.println("Комната " + room.getNumber() + " освобождена");
    }
}
