package org.example.demo;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class RoomService {

    private final Map<String, Room> rooms = new HashMap<>();

    public Room createRoom(String userA, String userB){
        Room room = new Room(userA, userB);
        rooms.put(room.getRoomId(), room);
        return room;
    }

    public Room findRoom(String roomId){
        Room room = rooms.get(roomId);
        if(room == null){
            throw new IllegalArgumentException("Room not found");
        }
        return room;
    }

    // Get the phase of a specific room
    public GamePhase getPhase(String roomId) {
        return findRoom(roomId).getPhase();
    }

    public GamePhase nextPhase(String roomId) {
        Room room = findRoom(roomId);
        room.nextPhase();
        return room.getPhase();
    }

    public void writeMessage(String roomId, String user, String message){
        Room room = findRoom(roomId);
        room.writeMessage(user,message);
    }

    public void writeResponse(String roomId, String user, String message){
        Room room = findRoom(roomId);
        room.writeResponse(user,message);
    }

}
