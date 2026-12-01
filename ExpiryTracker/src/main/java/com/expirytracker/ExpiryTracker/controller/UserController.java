package com.expirytracker.ExpiryTracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expirytracker.ExpiryTracker.model.User;
import com.expirytracker.ExpiryTracker.service.UserService;

@RestController
@RequestMapping("/User")
public class UserController {
	@Autowired
	UserService userService;

	// Create User
	@PostMapping
	public User createUser(@RequestBody User user) {

		return userService.createUser(user);
	}

	// Get All Users
	@GetMapping
	public List<User> getAllUsers() {

		return userService.getAllUsers();
	}

	// Get User By ID
	@GetMapping("/{id}")
	public User getUserById(@PathVariable Long id) {

		return userService.getUserById(id);
	}

	// Update User
	@PutMapping("/{id}")
	public User updateUser(@RequestBody User user, @PathVariable Long id) {

		return userService.updateUser(user, id);
	}

	// Delete User
	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable Long id) {

		userService.deleteUser(id);

		return "User deleted successfully";
	}

}
