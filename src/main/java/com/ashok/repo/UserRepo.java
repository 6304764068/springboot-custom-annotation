package com.ashok.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashok.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
	
	

}
