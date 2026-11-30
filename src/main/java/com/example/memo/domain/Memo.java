package com.example.memo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;

@Entity
// 설명: JPA에서 DB 테이블과 매핑해서 관리할 클래스임을 나타내는 부분임.
@Getter // class, getter
public class Memo {
    // 설명: 아래의 3개 필드들은, DB의 memo 테이블과 컬럼이 서로 대응하도록 되어있습니다.
    // 설명2: @Id -> DB의 기본 키에 대응할 필드를 지정하는 annotation.
    // 설명3: @GeneratedValue(strategy = GenerationType.IDENTITY)
    //      새 메모를 저장할 때, DB가 생성한 ID를 사용하도록 함.
    // 설명4: 우리가 JDBC를 그냥 사용했을 때에는 개발자가 ResultSet의 각 컬럼을 읽어서
    //      만약 반환하려고하면, 객체에 값을 넣는 코드를 일일이 작성했었는데...
    //      지금우리는 객체-DB 테이블이 어떻게 대응할지 이미 정해져있어요. 그래서 그 작업을
    //      대신해주는 친구가 있습니다.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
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

/* ORM (Object Relational Mapping)
- Java객체와 관계형 DB의 테이블을 매핑하는 방식입니다.
- Memo 객체를 저장할 때는 객체의 데이터를 테이블의 행으로 저장
- 메모를 조회할 때는 DB에서 읽은 데이터를 Memo 객체로 만들어줌.
 */