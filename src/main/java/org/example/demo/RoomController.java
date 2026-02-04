package org.example.demo;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/room")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService){
        this.roomService = roomService;
    }

    @PostMapping
    public Room createRoom(@RequestParam String userA, @RequestParam String userB){
        return roomService.createRoom(userA, userB);
    }

    @GetMapping("/{roomId}/phase")
    public GamePhase getPhase(@PathVariable String roomId) {
        return roomService.getPhase(roomId);
    }

    @PostMapping("/{roomId}/next")
    public GamePhase nextPhase(@PathVariable String roomId){
        return roomService.nextPhase(roomId);
    }

    @PostMapping("/{roomId}/write")
        public void writeMessage(@PathVariable String roomId, @RequestParam String user, @RequestParam String message){
            roomService.writeMessage(roomId, user, message);
        }

    @PostMapping("/{roomId}/respond")
    public void writeResponse(@PathVariable String roomId, @RequestParam String user, @RequestParam String message){
        roomService.writeResponse(roomId, user, message);
    }
}


