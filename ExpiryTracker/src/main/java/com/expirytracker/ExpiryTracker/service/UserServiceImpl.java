package com.expirytracker.ExpiryTracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expirytracker.ExpiryTracker.model.User;
import com.expirytracker.ExpiryTracker.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	UserRepository userRepository;
	
	@Override
	public User createUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User getUserById(Long id) {
		return userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
	}

	@Override
	public User updateUser(User user, Long id) {
		User existingUser = userRepository.findById(id)
	            .orElseThrow(() ->
	                new RuntimeException("User not found"));
		existingUser.setName(user.getName());
		existingUser.setPhone(user.getPhone());
		existingUser.setCity(user.getCity());
		existingUser.setEmail(user.getEmail());
		
		return userRepository.save(existingUser);
	}

	@Override
	public void deleteUser(Long id) {
		userRepository.deleteById(id);
		
	}

}
