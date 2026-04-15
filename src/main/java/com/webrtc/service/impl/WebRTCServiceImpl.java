package com.webrtc.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webrtc.dao.IWebRTCDao;
import com.webrtc.model.Room;
import com.webrtc.model.SignalMessage;
import com.webrtc.service.IWebRTCService;

@Service
public class WebRTCServiceImpl implements IWebRTCService {
	
	@Autowired
	IWebRTCDao webRTCDao;

	@Override
	public Room saveRooms(Room room) {
		return webRTCDao.saveRooms(room);
	}

	@Override
	public Room findRoomsByEmail(String email) {
		return webRTCDao.findRoomsByEmail(email);
	}

	@Override
	public SignalMessage saveSingleMessage(SignalMessage message) {
		return webRTCDao.saveSingleMessage(message);
	}

	@Override
	public List<SignalMessage> findSingleMessage(String meetingCode) {
		return webRTCDao.findSingleMessage(meetingCode);
	}

	@Override
	public SignalMessage findSingleMessageBy(String meetingCode, String userId) {
		return webRTCDao.findSingleMessageBy(meetingCode, userId);
	}

}
