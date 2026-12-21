package com.example.memo.initializer;

import com.example.memo.domain.Memo;
import com.example.memo.domain.MemoComment;
import com.example.memo.repository.MemoCommentRepository;
import com.example.memo.repository.MemoRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class MemoDummyData implements CommandLineRunner {

    private final MemoRepository memoRepository;
    private final MemoCommentRepository memoCommentRepository;

    @PersistenceContext
    private EntityManager em;

    public MemoDummyData(MemoRepository memoRepository, MemoCommentRepository memoCommentRepository) {
        this.memoRepository = memoRepository;
        this.memoCommentRepository = memoCommentRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        Memo a = memoRepository.save(
                new Memo("매핑 실습 A", "Spring 공부"));
        Memo b = memoRepository.save(
                new Memo("매핑 실습 B", "JPA 공부"));

        MemoComment c = memoCommentRepository.save(
                new MemoComment("첫 번째 댓글", a));

        memoCommentRepository.save(
                new MemoComment("두 번째 댓글", a));
        memoCommentRepository.save(
                new MemoComment("세 번째 댓글", b));

        em.flush();
        Long memoId = a.getId();
        Long commentId = c.getId();
        em.clear();

        System.out.println("=== 댓글 조회 ===");
        MemoComment comment = memoCommentRepository
                .findById(commentId).orElseThrow();
        System.out.println("comment.getContent() = " + comment.getContent());

        System.out.println("=== 메모 조회 ===");

        System.out.println("=== getMemo() ===");
        Memo memo = comment.getMemo();

        System.out.println("=== getId() ===");
        System.out.println(memo.getId());

        System.out.println("=== getTitle() ===");
        System.out.println(memo.getTitle());

        System.out.println("=== getContent() ===");
        System.out.println(memo.getContent());

    }
}
