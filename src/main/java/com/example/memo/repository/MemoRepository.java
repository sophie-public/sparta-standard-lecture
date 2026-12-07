package com.example.memo.repository;

import com.example.memo.domain.Memo;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemoRepository extends JpaRepository<Memo, Long> {

    List<Memo> findByTitleContaining(
            String keyword,
            Pageable pageable
    );

}
