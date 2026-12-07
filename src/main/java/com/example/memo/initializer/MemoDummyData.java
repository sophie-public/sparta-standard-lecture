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
    //**추가** @Transactional: LAZY 로딩 실습 중에도 영속성 컨텍스트를 유지하기 위해 사용.
    @Transactional
    public void run(String... args) throws Exception {

        Memo a = memoRepository.save(
                new Memo("매핑 실습 A", "Spring 공부"));
        Memo b = memoRepository.save(
                new Memo("매핑 실습 B", "JPA 공부"));

        // lv.1. No Mapping 실습
//        MemoComment c = memoCommentRepository.save(
//                new MemoComment("첫 번째 댓글", a.getId()));
//
//        memoCommentRepository.save(
//                new MemoComment("두 번째 댓글", a.getId()));
//        memoCommentRepository.save(
//                new MemoComment("세 번째 댓글", b.getId()));

        // lv. 2. ManyToOne 실습
        MemoComment c = memoCommentRepository.save(
                new MemoComment("첫 번째 댓글", a));

        memoCommentRepository.save(
                new MemoComment("두 번째 댓글", a));
        memoCommentRepository.save(
                new MemoComment("세 번째 댓글", b));

        // ** em.flush(): 저장한 데이터를 DB에 반영.
        em.flush();
        Long memoId = a.getId();
        Long commentId = c.getId();
        // ** em.clear(): 영속성 컨텍스트에서 관리 중인 객체를 모두 분리하여 다시 조회할 때 실제 SELECT가 실행되도록 함.
        em.clear();

        // 조회 실습
        System.out.println("=== 댓글 조회 ===");
        MemoComment comment = memoCommentRepository
                .findById(commentId).orElseThrow();
        System.out.println("comment.getContent() = " + comment.getContent());

        System.out.println("=== 메모 조회 ===");
        //System.out.println(comment.getMemo().getTitle());
        // lv 1.
        //Memo memo = memoRepository.findById(comment.getMemoId()).orElseThrow();
        // System.out.println(memo.getTitle());
        // lv.2, lv.4
        //System.out.println(comment.getMemo().getTitle());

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

/*
query test

    select id, title, content
    from memo
    where id = 1;

    select id, content, memo_id
    from memo_comment
    where memo_id = 1;

    select m.*, c.*
    from memo m
    left join memo_comment c
    on m.id = c.memo_id
    where m.id = 1;


    // fk 없이 테스트
    INSERT INTO memo_comment (content, memo_id)
    VALUES ('새로운 댓글', 999);

    // fk 추가 -> 오류남
    ALTER TABLE memo_comment
    ADD CONSTRAINT fk_memo_comment
    FOREIGN KEY (memo_id) REFERENCES memo(id);


    // fk 추가하려면 , delete 때릴것. (참조 제대로 안걸린애)
    DELETE FROM memo_comment
    WHERE memo_id = 999;

    // 그다음에 다시 fk 추가
    // 그리고 fk 추가한 상태에서  999 insert 재시도
    INSERT INTO memo_comment (content, memo_id)
    VALUES ('새로운 댓글', 999);
    // 오류 확인

    // 댓글이 달려있는 1번 메모 삭제 테스트
    DELETE FROM memo WHERE id = 1;
    // 오류 확인해보기

 */

/* lv.4
         Hibernate:
            select
                mc1_0.id,
                mc1_0.content,
                m1_0.id,
                m1_0.content,
                m1_0.title
            from
                memo_comment mc1_0
            left join
                memo m1_0
                    on m1_0.id=mc1_0.memo_id
            where
                mc1_0.id=?
 */

/* v5.0 EXPLAIN ANALYZE
    EXPLAIN ANALYZE
    SELECT m.id, m.title, c.content
    FROM memo m
    LEFT JOIN memo_comment c ON m.id = c.memo_id
    WHERE m.id = 1;
 */