package com.example.memo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;

@Entity
@Getter // class, getter
public class Memo {
    // id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // DB의 pk야.
    private String title;
    private String content;

    protected Memo() {}
    public Memo(String title, String content) {
        validateTitle(title);
        this.title = title;
        this.content = content;
    }

    public void update(String title, String content) {
        validateTitle(title);
        this.title = title;
        this.content = content;
    }

    // 5-2-1. Memo클래스에서 요구사항 구현
    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("제목을 입력해주세요.");
        }

        if (title.length() > 50) {
            throw new IllegalArgumentException("제목은 최대 50글자까지 가능합니다.");
        }
    }

}
