package com.expirytracker.ExpiryTracker.service;

import java.util.List;

import com.expirytracker.ExpiryTracker.model.User;

public interface UserService {
	
	User createUser(User user);
	List<User> getAllUsers();
	User getUserById(Long id);
	User updateUser(User user,Long id);
	void deleteUser(Long id);
}
