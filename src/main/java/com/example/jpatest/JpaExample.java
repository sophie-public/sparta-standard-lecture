package com.example.jpatest;

import com.example.memo.domain.Memo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class JpaExample {
    public static void main(String[] args) {

        StandardServiceRegistry registry =
                new StandardServiceRegistryBuilder()
                        .applySetting("hibernate.connection.driver_class", "org.h2.Driver")
                        .applySetting("hibernate.connection.url", "jdbc:h2:mem:jpa_example")
                        .applySetting("hibernate.connection.username", "sa")
                        .applySetting("hibernate.connection.password", "")
                        .applySetting("hibernate.hbm2ddl.auto", "create-drop")
                        .applySetting("hibernate.show_sql", "true")
                        .build();

        try {

            Metadata metadata = new MetadataSources(registry)
                    .addAnnotatedClass(Memo.class)
                    .buildMetadata();

            var mapping = metadata.getEntityBinding(Memo.class.getName());
            System.out.println(mapping.getTable().getName());
            System.out.println(mapping.getIdentifierProperty().getName());

            try (EntityManagerFactory factory =
                         metadata.buildSessionFactory();
                EntityManager entityManager =
                        factory.createEntityManager()) {
                EntityTransaction tx = entityManager.getTransaction();
                tx.begin();

                Memo memo = new Memo("Spring 공부", "EntityManager 써보기");

                try {
                    entityManager.persist(memo);
                    tx.commit();
                } catch (RuntimeException e) {
                    if (tx.isActive()) {
                        tx.rollback();
                    }
                    throw e;
                }

                Long id = memo.getId();
                entityManager.clear();

                Memo found = entityManager.find(Memo.class, id);
                System.out.println(found.getId());
                System.out.println(found.getTitle());
                System.out.println(found.getContent());

            }

        } finally {
            StandardServiceRegistryBuilder.destroy(registry);
        }

    }
}
