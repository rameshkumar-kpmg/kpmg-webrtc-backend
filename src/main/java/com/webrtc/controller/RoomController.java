package com.webrtc.controller;

import java.time.LocalDateTime;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.webrtc.model.Room;
import com.webrtc.security.JwtTokenUtil;
import com.webrtc.service.IWebRTCService;

import lombok.extern.log4j.Log4j2;

@RestController
@RequestMapping("/rooms")
@Log4j2
public class RoomController {
	
	@Autowired
	private IWebRTCService webRTCService;
	
	
	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	@PostMapping("/create")
	public Map<String, String> createRoom(@RequestHeader("Authorization") String authHeader) {	
		String token = authHeader.startsWith("Bearer ")
		            ? authHeader.substring(7)
		            : authHeader;
		String email=jwtTokenUtil.getEmailFromToken(token);
		String roomCode = UUID.randomUUID().toString();
        Room room=webRTCService.findRoomsByEmail(email);
        log.info("Created Room Api called");
    	if(room==null) {
    		Room rooms=Room.builder()
    				.hostEmail(email)
    				.roomCode(roomCode)
    				.createdAt(LocalDateTime.now())
    				.build();
    		webRTCService.saveRooms(rooms);
    	}else {
    		room.setRoomCode(roomCode);
    		room.setCreatedAt(LocalDateTime.now());
    		webRTCService.saveRooms(room);
    	}
    	
         Map<String, String> res = new HashMap<>();
         res.put("roomCode", roomCode);

        return res;
    }
}
