package com.webrtc.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.webrtc.exception.BadUserRequest;
import com.webrtc.model.SignalMessage;
import com.webrtc.model.dto.SignalMessageDto;
import com.webrtc.service.IWebRTCService;

import lombok.extern.log4j.Log4j2;

@Controller
@Log4j2
public class SignalController {

	@Autowired
	private SimpMessagingTemplate template;

	@Autowired
	private IWebRTCService webRTCService;

	@Autowired
	ObjectMapper mapper;

	@MessageMapping("/signal")
	public void signal(SignalMessageDto msg) {
		log.info("User joined status Api called : {}", msg.toString());
		if (!msg.getSender().equalsIgnoreCase("host")) {
			SignalMessage singleMessage = webRTCService.findSingleMessageBy(msg.getRoomId(), msg.getSender());
			if (singleMessage == null) {
				singleMessage = mapper.convertValue(msg, SignalMessage.class);
				singleMessage.setCreatedAt(LocalDateTime.now());
				singleMessage.setStatus(msg.getType());
				webRTCService.saveSingleMessage(singleMessage);
			} else {
				singleMessage.setCreatedAt(LocalDateTime.now());
				singleMessage.setStatus(msg.getType());
				singleMessage.setType(msg.getType());
				webRTCService.saveSingleMessage(singleMessage);
			}
		}
		// broadcast to room
		template.convertAndSend("/topic/room/" + msg.getRoomId(), msg);
	}

	@GetMapping("/signal-message")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getMessage(@RequestParam String meetingCode,
			@RequestParam String userId) {

		Map<String, Object> response = new HashMap<>();

		List<SignalMessage> message = webRTCService.findSingleMessage(meetingCode);
        response.put("data", message);
		response.put("status", "OK");
		response.put("code", "200");
		response.put("message", "Your record has been fetch successfully.");
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}