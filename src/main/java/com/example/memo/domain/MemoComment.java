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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "memo_id")
    private Memo memo;

    protected MemoComment() {}

    public MemoComment(String content, Memo memo) {
        this.memo = memo;
        this.content = content;
    }
}
