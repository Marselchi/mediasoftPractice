package org.example;

import org.example.rooms.LuxRoom;

public interface LuxRoomService<T extends LuxRoom> extends RoomService<T> {
    void foodDelivery(T room);
}
