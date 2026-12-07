package com.example.memo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MemoRequest(
        @NotBlank(message = "제목을 입력해주세요.")
        @Size(max = 50, message = "제목은 최대 50글자까지 가능합니다.")
        String title,
        String content
) {

}
