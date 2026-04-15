package com.webrtc.dao;

import com.webrtc.model.User;

public interface IUserDao {
	
    public User saveUser(User user);
	
	public User findUserById(int id);
	
	public User findUserByEmailId(String email);

}
