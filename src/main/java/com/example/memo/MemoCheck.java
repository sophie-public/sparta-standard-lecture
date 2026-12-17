package com.example.memo;

import com.example.memo.service.MemoService;
import org.springframework.stereotype.Component;

@Component
public class MemoCheck {

    final MemoService service;

    public MemoCheck(MemoService service) {
        this.service = service;
        System.out.println("MemoCheck 생성");
    }
}
