package com.webrtc.service;

import java.util.List;
import java.util.Map;

import com.webrtc.model.User;
import com.webrtc.model.dto.UserDto;


public interface IUserService {
	
	public User saveUser(UserDto user);
	
	public User findUserById(int id);
	
	public User findUserByEmailId(String email);	
}
