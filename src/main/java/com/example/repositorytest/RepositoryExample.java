package com.example.repositorytest;

import com.example.memo.domain.Memo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class RepositoryExample {
    public static void main(String[] args) {
        // 1. Hibernate 초기화
        StandardServiceRegistry registry =
                new StandardServiceRegistryBuilder()
                        .applySetting("hibernate.connection.driver_class", "org.h2.Driver")
                        .applySetting("hibernate.connection.url", "jdbc:h2:mem:repository_example;DB_CLOSE_DELAY=-1")
                        .applySetting("hibernate.connection.username", "sa")
                        .applySetting("hibernate.connection.password", "")
                        .applySetting("hibernate.hbm2ddl.auto", "create-drop")
                        .applySetting("hibernate.show_sql", "true")
                        .build();

        try {
            Metadata metadata = new MetadataSources(registry)
                    .addAnnotatedClass(Memo.class)
                    .addAnnotatedClass(User.class)
                    .buildMetadata();

            try (EntityManagerFactory factory =
                         metadata.buildSessionFactory()) {

                // 2. Repository 객체 생성
                ManualMemoRepository memoRepository =
                        new ManualMemoRepository(factory);
                ManualUserRepository userRepository =
                        new ManualUserRepository(factory);

                // 3. 메모와 회원 저장
                Memo memo = memoRepository.save(
                        new Memo("Spring 공부", "EntityManager 사용해보기"));
                User user = userRepository.save(new User("홍길동"));

                // 4. 메모와 회원 조회
                Long memoId = memo.getId();
                Long userId = user.getId();

                Memo foundMemo =
                        memoRepository.findById(memoId);
                User foundUser =
                        userRepository.findById(userId);

                if (foundMemo != null) {
                    System.out.println(foundMemo.getId());
                    System.out.println(foundMemo.getTitle());
                    System.out.println(foundMemo.getContent());
                }

                if (foundUser != null) {
                    System.out.println(foundUser.getId());
                    System.out.println(foundUser.getName());
                }

                // 5. 메모와 회원 삭제
                memoRepository.deleteById(memoId);
                userRepository.deleteById(userId);

                System.out.println("메모 삭제 확인: "
                        + (memoRepository.findById(memoId) == null));
                System.out.println("회원 삭제 확인: "
                        + (userRepository.findById(userId) == null));
            }
        } finally {
            StandardServiceRegistryBuilder.destroy(registry);
        }


    }
}
