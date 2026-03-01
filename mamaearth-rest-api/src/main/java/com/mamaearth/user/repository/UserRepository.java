package com.mamaearth.user.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.mamaearth.user.entity.UserEntity;

@Repository
public class UserRepository {

    @Autowired
    private SessionFactory sessionFactory;

    // SAVE USER
    public void saveUser(UserEntity userEntity) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(userEntity);
        tx.commit();
        session.close();
    }

    // FETCH USER BY USERNAME
    public UserEntity findByUsername(String username) {
        Session session = sessionFactory.openSession();

        Query<UserEntity> query = session.createQuery(
                "FROM UserEntity WHERE username = :username",
                UserEntity.class);

        query.setParameter("username", username);

        UserEntity user = query.uniqueResult();
        session.close();
        return user;
    }
}
