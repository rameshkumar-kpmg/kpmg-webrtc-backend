package com.webrtc.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.webrtc.dao.IWebRTCDao;
import com.webrtc.model.Room;
import com.webrtc.model.SignalMessage;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@Repository
public class WebRTCDaoImpl implements IWebRTCDao {
	
	@Autowired
	EntityManager entityManager;

	@Override
	public Room saveRooms(Room room) {
		return entityManager.merge(room);
	}

	@Override
	public Room findRoomsByEmail(String email) {

	    List<Room> list = entityManager.createQuery(
	            "from Room r where r.hostEmail = :email", Room.class)
	        .setParameter("email", email)
	        .getResultList();

	    return list.isEmpty() ? null : list.get(0);
	}

	@Override
	public SignalMessage saveSingleMessage(SignalMessage message) {
		return entityManager.merge(message);
	}

	@Override
	public List<SignalMessage> findSingleMessage(String meetingCode) {

	    return entityManager.createQuery(
	            "from SignalMessage s where s.roomId = :roomId",
	            SignalMessage.class)
	        .setParameter("roomId", meetingCode)
	        .getResultList();
	}
	
	@Override
	public SignalMessage findSingleMessageBy(String meetingCode, String userId) {

	    return entityManager.createQuery(
	            "from SignalMessage s where s.roomId = :roomId and s.sender = :userId",
	            SignalMessage.class)
	        .setParameter("roomId", meetingCode)
	        .setParameter("userId", userId)
	        .setMaxResults(1)
	        .getResultList().stream().findFirst().orElse(null);
	}
	
}
