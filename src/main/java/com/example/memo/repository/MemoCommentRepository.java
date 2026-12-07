package com.example.memo.repository;

import com.example.memo.domain.MemoComment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemoCommentRepository extends JpaRepository<MemoComment, Long> {
}
