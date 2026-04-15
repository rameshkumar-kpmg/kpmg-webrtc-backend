package com.webrtc.service;

import java.util.List;

import com.webrtc.model.Room;
import com.webrtc.model.SignalMessage;

public interface IWebRTCService {
	
	 public Room saveRooms(Room room);
	 public Room findRoomsByEmail(String email);
	 public SignalMessage saveSingleMessage(SignalMessage message);
	 public List<SignalMessage> findSingleMessage(String meetingCode);
	 public SignalMessage findSingleMessageBy(String meetingCode,String userId);

}
