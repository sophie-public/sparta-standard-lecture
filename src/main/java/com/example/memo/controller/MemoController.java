package com.example.memo.controller;

import com.example.memo.repository.MemoRepository;
import com.example.memo.dto.MemoRequest;
import com.example.memo.dto.MemoResponse;
import com.example.memo.service.MemoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/memos")
public class MemoController {

    private final MemoRepository repository;
    private final MemoService service;

    public MemoController(
            MemoRepository repository,
            MemoService service) {

        this.repository = repository;
        this.service = service;
        System.out.println("MemoController 생성");
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemoResponse create(
            @Valid @RequestBody MemoRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<MemoResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public MemoResponse findOne(@PathVariable Long id){
        return service.findOne(id);
    }

    @PutMapping("/{id}")
    @Transactional
    public MemoResponse update(
            @PathVariable Long id,
            @Valid @RequestBody MemoRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/search/in-memory")
    public List<MemoResponse> search(
            @RequestParam(name = "keyword") String keyword) {
        return service.searchInMemory(keyword);
    }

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
