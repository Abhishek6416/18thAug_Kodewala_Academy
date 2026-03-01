package com.amazon.profile.repository;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.amazon.profile.entity.ProfileEntity;


@Repository
public class ProfileRepository {
	
	@Autowired
	SessionFactory sessionFactory;
	
	public int saveProfile(ProfileEntity profileEntity) {
		
		System.out.println("ProfileRepository.saveProfile()::::::Started");
		
		
		Session session = sessionFactory.openSession();
		
		Transaction txn = session.beginTransaction();
		Integer response = (Integer) session.save(profileEntity);
		
		
		txn.commit();
		System.out.println("ProfileRepository.saveProfile()::::::::::::::::::::: END");
		
	return response;
	}
	

}
