package com.example.memo.initializer;

import com.example.memo.repository.MemoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MemoDummyData implements CommandLineRunner {

    private final MemoRepository repository;

    public MemoDummyData(MemoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
//        for(int i=1; i<=60; i++) {
//            repository.save(new Memo("Test " + i, "Test용 메모"));
//        }
    }
}
