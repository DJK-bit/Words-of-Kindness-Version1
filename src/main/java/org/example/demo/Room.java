package org.example.demo;
import java.util.UUID;

public class Room {

    private final String roomID;
    private final String userA;
    private final String userB;

    private GamePhase phase;

    private String messageFromUserA;
    private String messageFromUserB;

    private String responseFromUserA;
    private String responseFromUserB;

    public void writeResponse(String user, String message){
        if(phase != GamePhase.RESPONDING ){
            throw new IllegalStateException("Need to be in responding phase");
        }
        if(user.equals(userA)){
            responseFromUserA = message;
            System.out.println(user+" wrote: "+responseFromUserA);
        }
        else if(user.equals(userB)){
            responseFromUserB = message;
            System.out.println(user+" wrote: "+responseFromUserB);
        }
        else{
            throw new IllegalStateException("Not userA or userB");
        }
        if(responseFromUserA != null && responseFromUserB != null){
            nextPhase();
        }
    }

    public void writeMessage(String user, String message){
        if(phase != GamePhase.WRITING ){
            throw new IllegalStateException("Need to be in writing phase");
        }
        if(user.equals(userA)){
            messageFromUserA = message;
            System.out.println(user+" wrote: "+messageFromUserA);
        }
        else if(user.equals(userB)){
            messageFromUserB = message;
            System.out.println(user+" wrote: "+messageFromUserB);
        }
        else{
            throw new IllegalStateException("Not userA or userB");
        }

        if(messageFromUserA != null && messageFromUserB != null){
            nextPhase();
        }
    }
    public Room(String userA, String userB){
        this.roomID = UUID.randomUUID().toString();
        this.userA = userA;
        this.userB = userB;
        this.phase = GamePhase.WRITING;
    }

    public void nextPhase(){
        switch (phase){
//            case WAITING:
//                phase = GamePhase.WRITING;
//                break;

            case WRITING:
                phase = GamePhase.RESPONDING;
                break;

            case RESPONDING:
                phase = GamePhase.END;
                break;

            case END:
                break;
        }
    }

    public GamePhase getPhase() {
        return phase;
    }

    public String getRoomId(){
        return roomID;
    }
}
