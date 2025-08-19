package com.sunbeam.daos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sunbeam.entities.UserEntity;

public interface UserDao extends JpaRepository<UserEntity, Long>{
	
	Optional<UserEntity> findByEmail(String email);

} 
