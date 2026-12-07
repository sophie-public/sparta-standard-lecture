package com.example.memo.domain;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
public class MemoComment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;
    // lv. 1
    // private Long memoId;

    // lv. 4-1
    //@ManyToOne(fetch = FetchType.EAGER)
    //      1. fetch default(EAGER)
    //      2. 이렇게 조회하면 left join처리됨.
    //          -> left join: MemoComment는있는데 거기에 memo_id는 null인상태도 조회가능.
    // @JoinColumn(name = "memo_id")
    // lv. 4-2
    //@ManyToOne(fetch = FetchType.EAGER, optional = false)
    //  - 위처럼 조회날리면 join으로 처리됨
    //  - leftjoin이 아님. memoComment의 memo_id는 null일수없음.
    //  * optional = false : 연관된 Memo가 반드시 존재해야 한다는 객체 매핑 설정
    //@JoinColumn(name = "memo_id", nullable = false)
    //  * nullable = false : DB의 memo_id 컬럼에 NOT NULL 제약조건을 설정
    // lv. 4-3
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "memo_id")
    private Memo memo;

    protected MemoComment() {}

    // lv.1
    //    public MemoComment(String content, Long memoId) {
    //        this.content = content;
    //        this.memoId = memoId;
    //    }

    // lv.2
    public MemoComment(String content, Memo memo) {
        this.memo = memo;
        this.content = content;
    }
}
