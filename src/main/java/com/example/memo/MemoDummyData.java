package com.example.memo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MemoDummyData implements CommandLineRunner {

    private final MemoRepository repository;

    public MemoDummyData(MemoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        for(int i=1; i<=60; i++) {
            repository.save(new Memo("Test " + i, "Test용 메모"));
        }
    }
}
