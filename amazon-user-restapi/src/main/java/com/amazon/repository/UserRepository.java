package com.amazon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.amazon.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Integer>{

}
