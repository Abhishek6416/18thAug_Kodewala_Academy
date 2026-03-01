package com.mamaearth.user.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.mamaearth.user.entity.ProductEntity;

@Repository
public class ProductRepository {

    @Autowired
    private SessionFactory sessionFactory;

    // SAVE PRODUCT
    public void saveProduct(ProductEntity productEntity) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        session.save(productEntity);

        tx.commit();
        session.close();
    }

    // CHECK PRODUCT EXISTS BY NAME
    public boolean existsByProductName(String productName) {
        Session session = sessionFactory.openSession();

        Query<Long> query = session.createQuery(
                "SELECT COUNT(p) FROM ProductEntity p WHERE p.productName = :name",
                Long.class);

        query.setParameter("name", productName);

        Long count = query.uniqueResult();
        session.close();

        return count != null && count > 0;
    }

    // SEARCH PRODUCT BY NAME
    public List<ProductEntity> findByProductName(String productName) {
        Session session = sessionFactory.openSession();

        Query<ProductEntity> query = session.createQuery(
                "FROM ProductEntity p WHERE LOWER(p.productName) LIKE :name",
                ProductEntity.class);

        query.setParameter("name", "%" + productName.toLowerCase() + "%");

        List<ProductEntity> products = query.getResultList();
        session.close();

        return products;
    }
}
