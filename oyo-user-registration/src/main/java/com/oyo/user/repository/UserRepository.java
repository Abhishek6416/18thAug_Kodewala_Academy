package com.oyo.user.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.oyo.user.entity.UserEntity;

@Repository
public class UserRepository {
	
	@Autowired
	SessionFactory sessionFactory;
	
	
	public void saveUser(UserEntity userEntity) {
		
		
		System.out.println("UserRepository.saveUser()::::::Repository started");
		
		Session session=sessionFactory.openSession();
		
		Transaction transaction=session.beginTransaction();
		
		session.save(userEntity);
		transaction.commit();
		session.close();
		
		System.out.println("UserRepository.saveUser()::::DATA SAVED");
	}
	


    // READ - BY ID
    public UserEntity getUserById(String id) {
        Session session = sessionFactory.openSession();
        UserEntity user = session.get(UserEntity.class, id);
        session.close();
        return user;
    }

    // READ - ALL
    public List<UserEntity> getAllUsers() {
        Session session = sessionFactory.openSession();
        List<UserEntity> users = session.createQuery("from UserEntity", UserEntity.class).list();
        session.close();
        return users;
    }

    // UPDATE
    public void updateUser(UserEntity userEntity) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        session.update(userEntity);
        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteUser(String id) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        UserEntity user = session.get(UserEntity.class, id);
        if (user != null) {
            session.delete(user);
        }
        tx.commit();
        session.close();

}
}