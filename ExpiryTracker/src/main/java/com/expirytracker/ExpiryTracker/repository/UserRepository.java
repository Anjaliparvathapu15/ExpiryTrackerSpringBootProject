package com.expirytracker.ExpiryTracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.expirytracker.ExpiryTracker.model.User;
@Repository
public interface UserRepository extends JpaRepository<User,Long>{
	
	 boolean existsByEmail(String email);

}
