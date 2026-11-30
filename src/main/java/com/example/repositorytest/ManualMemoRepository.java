package com.example.repositorytest;

import com.example.memo.domain.Memo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.util.Optional;

public class ManualMemoRepository {

    private final EntityManagerFactory factory;

    public ManualMemoRepository(EntityManagerFactory factory) {
        this.factory = factory;
    }

    public Memo save(Memo memo) {
        try (EntityManager entityManager = factory.createEntityManager()) {
            EntityTransaction tx = entityManager.getTransaction();
            tx.begin();

            try {
                entityManager.persist(memo);
                tx.commit();
                return memo;
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        }
    }

    public Memo findById(Long id) {
        try (EntityManager entityManager = factory.createEntityManager()) {
            return entityManager.find(Memo.class, id);
        }
    }

    public void deleteById(Long id) {
        try (EntityManager entityManager = factory.createEntityManager()) {
            EntityTransaction tx = entityManager.getTransaction();
            tx.begin();

            try {
                Memo memo = entityManager.find(Memo.class, id);

                if (memo != null) {
                    entityManager.remove(memo);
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
