package com.example.repositorytest;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.util.Optional;

public class ManualUserRepository {

    private final EntityManagerFactory factory;

    public ManualUserRepository(EntityManagerFactory factory) {
        this.factory = factory;
    }

    public User save(User user) {
        try (EntityManager entityManager = factory.createEntityManager()) {
            EntityTransaction tx = entityManager.getTransaction();
            tx.begin();

            try {
                entityManager.persist(user);
                tx.commit();
                return user;
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        }
    }

    public User findById(Long id) {
        try (EntityManager entityManager = factory.createEntityManager()) {
            return entityManager.find(User.class, id);
        }
    }

    public void deleteById(Long id) {
        try (EntityManager entityManager = factory.createEntityManager()) {
            EntityTransaction tx = entityManager.getTransaction();
            tx.begin();

            try {
                User user = entityManager.find(User.class, id);

                if (user != null) {
                    entityManager.remove(user);
                }

                tx.commit();
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        }
    }
}
