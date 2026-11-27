package com.example.memo.api;

import com.example.memo.Memo;
import com.example.memo.MemoRepository;
import com.example.memo.MemoRequest;
import com.example.memo.MemoResponse;
import com.example.memo.service.MemoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/memos")
public class MemoController {

    private final MemoRepository repository;
    // 3-2-1. 서비스 추가
    private final MemoService service;

    // 생성자 주입
    // 3-2-1. 서비스 주입
    public MemoController(
            MemoRepository repository,
            MemoService service) {

        this.repository = repository;
        this.service = service;
    }

    // CRUD
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    // 생성 성공시 : 201 Created 반환
    public MemoResponse create(
            @Valid @RequestBody MemoRequest request) {
        // 3-4-2. 나머지 CRUD -> service로 변경
        return service.create(request);
    }

    // read
    // 3-4-2. findAll -> service로 이관
    @GetMapping
    public List<MemoResponse> findAll() {
        return service.findAll();
    }

    // 1-read
    @GetMapping("/{id}")
    public MemoResponse findOne(@PathVariable Long id){
        return service.findOne(id);
    }

    // update
    // 2번 메모를 가져와서 내가 json에 써놓은 title과 content로 바꿔줘.
    @PutMapping("/{id}")
    @Transactional
    public MemoResponse update(
            @PathVariable Long id,
            @Valid @RequestBody MemoRequest request) {
        return service.update(id, request);
    }

    // delete
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    // 204 No content
    public void delete(@PathVariable Long id) {
        // 일단 db에 존재하는지 확인
        service.delete(id);
    }


    @GetMapping("/search/in-memory")
    public List<MemoResponse> search(
            @RequestParam(name = "keyword") String keyword) {
        return service.searchInMemory(keyword);
    }

    // 3-2-2. search 메서드 변경하기
    @GetMapping("/search/db")
    public List<MemoResponse> search(
            @RequestParam(name = "keyword") String keyword,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {

        if (page < 0 || size < 1) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "page는 0 이상, size는 1 이상이어야 합니다."
            );
        }

        return service.search(keyword, page, size);
    }
}
