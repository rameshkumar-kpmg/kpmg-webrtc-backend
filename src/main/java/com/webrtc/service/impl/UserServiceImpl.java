package com.webrtc.service.impl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webrtc.dao.IUserDao;
import com.webrtc.model.User;
import com.webrtc.model.dto.UserDto;
import com.webrtc.service.IUserService;

@Service
public class UserServiceImpl implements IUserService {


	@Autowired
	private IUserDao userDao;

	@Override
	public User saveUser(UserDto userDto) {
		User user = User.builder()
		        .email(userDto.getEmail())
		        .password(User.PASSWORD_ENCODER.encode(userDto.getPassword()))
		        .role("host")
		        .status(1)
		        .lastPasswordResetDate(LocalDateTime.now())
		        .build();
		return userDao.saveUser(user);
	}

	@Override
	public User findUserById(int id) {
		return userDao.findUserById(id);
	}

	@Override
	public User findUserByEmailId(String email) {
		return userDao.findUserByEmailId(email);
	}

	
}
