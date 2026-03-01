package com.flipkart.user.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.flipkart.user.entity.UserEntity;

@Repository
public class UserRepository {
	
	@Autowired
	SessionFactory sessionFactory;
	
	
	public void saveUser(UserEntity userEntity) {
		
		
		System.out.println("UserRepository.saveUser():::::saving started");
		
		Session session=sessionFactory.openSession();
		
		Transaction transaction=session.beginTransaction();
		
		session.save(userEntity);
		transaction.commit();
		session.close();
		
		System.out.println("User saved:::::::::");
		
	}

}
