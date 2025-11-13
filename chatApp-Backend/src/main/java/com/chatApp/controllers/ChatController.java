package com.chatApp.controllers;

import com.chatApp.entities.Message;
import com.chatApp.entities.Room;
import com.chatApp.payload.MessageRequest;
import com.chatApp.repositories.RoomRepository;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;

@Controller
@CrossOrigin("http://localhost:3000")
public class ChatController {

    private RoomRepository roomRepository;

    public ChatController(RoomRepository roomRepository){
        this.roomRepository=roomRepository;
    }

    //for sending and receiving messages

    @MessageMapping("/sendMessage/{roomId}") // /app/sendMessage/roomId
    @SendTo("/topic/room/{roomId}") // client Subscribe
    public Message sendMessage(
            @DestinationVariable String roomId,
            @RequestBody MessageRequest request
    )
    {
       Room room= roomRepository.findByRoomId(request.getRoomId());

       Message message= new Message();
       message.setContent(request.getContent());
       message.setSender(request.getSender());
       message.setTimeStamp(LocalDateTime.now());

       if(room!= null){
           room.getMessage().add(message);
           roomRepository.save(room);
       }
       else {
           throw new RuntimeException("Room Not Found");
       }
       return message;
    }


}
