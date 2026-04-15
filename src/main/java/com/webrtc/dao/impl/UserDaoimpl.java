package com.webrtc.dao.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.webrtc.dao.IUserDao;
import com.webrtc.model.User;

@Repository
@Transactional
public class UserDaoimpl implements IUserDao {
	
	@Autowired
	EntityManager entityManager;

	@Override
	public User saveUser(User user) {
		return entityManager.merge(user);
	}

	@Override
	public User findUserById(int id) {
		return entityManager.find(User.class, id);
	}

	@Override
	public User findUserByEmailId(String username) {
	    try {
	        return entityManager
	                .createQuery(
	                        "SELECT u FROM User u WHERE u.email = :username",
	                        User.class)
	                .setParameter("username", username)
	                .getSingleResult();

	    } catch (NoResultException e) {
	        return null;
	    } catch (Exception e) {
	        e.printStackTrace(); // optional logging
	        return null;
	    }
	}
}
