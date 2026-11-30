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
        // 1. Hibernate 설정
        // application.properties의 H2설정과 비슷한 역할을 함.
        // 우리는 지금 이 main코드에서 딱 EntityManager를 써보는걸 할거니까 일단 이 코드에서 로드해오자.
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

            // Memo의 매핑 정보를 읽어오기
            // .addAnnotatedClass -> Hibernate가 관리할 엔티티를 딱 지정하기 (Memo.class)
            // buildMetadata() -> Memo클래스에 선언된 매핑 정보를 읽어서,
            //                    Hibernate가 사용할 정보로 만들어버리기..
            Metadata metadata = new MetadataSources(registry)
                    .addAnnotatedClass(Memo.class)
                    .buildMetadata();

            var mapping = metadata.getEntityBinding(Memo.class.getName());
            System.out.println(mapping.getTable().getName()); // Memo
            System.out.println(mapping.getIdentifierProperty().getName()); // id

            // EntityManager를 생성
            try (EntityManagerFactory factory =
                         metadata.buildSessionFactory(); // Hibernate 사용할 준비.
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

                // 메모 조회
                Long id = memo.getId();
                entityManager.clear(); // EntityManager가 현재 관리중인 객체 분리
                // 하나의 코드에서 지금 은 insert -> select하는데 insert가 과거에 되었다고 치고
                // 객체랑 db랑 분리를 해놓자. 그다음에 조회를해야 이게 우리가 만든애가 조회된게아니고
                // 실제 db에서 가져왔구나~ 인지할수 있으니까.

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
