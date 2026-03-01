package com.amazon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.amazon.entity.UserEntity;
import com.amazon.repository.UserRepository;
import com.amazon.request.UserRequest;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // CREATE USER
    public String createUser(UserRequest userRequest) {

        System.out.println("UserService.createUser() ::::::::");

        UserEntity entity = new UserEntity();
        entity.setFirstName(userRequest.getFirstName());
        entity.setLastName(userRequest.getLastName());
        entity.setAddress(userRequest.getAddress());

        entity = userRepository.save(entity);
        int orderId = entity.getId();

        if (orderId > 0) {
            return "Order has been placed " + orderId;
        }
        return "Order not placed";
    }

    // PAGINATION METHOD (AS YOU MENTIONED)
    public Page<UserEntity> getUsersWithPagination(int pageNo, int pageSize) {

        Pageable pageable = PageRequest.of(pageNo, pageSize);

        Page<UserEntity> page = userRepository.findAll(pageable);

        System.out.println("Total Records: " + page.getTotalElements());
        System.out.println("Total Pages: " + page.getTotalPages());

        return page;
    }

    // METHOD TO GET RECORD DATA FROM PAGINATION
    public List<UserEntity> getAllUsers(int pageNo, int pageSize) {

        Page<UserEntity> page = getUsersWithPagination(pageNo, pageSize);

        return page.getContent(); // actual records
    }
}
