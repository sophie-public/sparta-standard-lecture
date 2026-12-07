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

    // lv. 2
    @ManyToOne
    // @JoinColumn(name = "memo_id")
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
