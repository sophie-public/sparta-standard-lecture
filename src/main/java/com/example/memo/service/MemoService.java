package com.example.memo.service;

import com.example.memo.domain.Memo;
import com.example.memo.repository.MemoRepository;
import com.example.memo.dto.MemoRequest;
import com.example.memo.dto.MemoResponse;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MemoService {

    private final MemoRepository repository;

    public MemoService(MemoRepository repository) {
        this.repository = repository;
        System.out.println("MemoService 생성");
    }

    @Transactional
    public List<MemoResponse> search(
        String keyword, int page, int size
    ) {
        int searchSize = Math.min(size, 30);

        PageRequest pageRequest = PageRequest.of(
                page, searchSize, Sort.by("id").ascending()
        );

        return repository.findByTitleContaining(keyword, pageRequest)
                .stream()
                .map(MemoResponse::from)
                .toList();

    }

    public List<MemoResponse> findAll() {
        return repository.findAll().stream()
                .map(MemoResponse::from)
                .toList();
    }

    public MemoResponse findOne(Long id) {
        Memo memo = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "메모가 없습니다."
                        )

                );

        return MemoResponse.from(memo);
    }

    @Transactional
    public MemoResponse update(Long id, MemoRequest request) {
        Memo memo = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "그런 id의 메모는 없습니다."));

        memo.update(request.title(), request.content());
        return MemoResponse.from(memo);
    }

    public MemoResponse create(MemoRequest request) {
        return MemoResponse.from(repository.save(new Memo(request.title(), request.content())));
    }

    public List<MemoResponse> searchInMemory(String keyword) {
        return repository.findAll().stream()
                .filter(memo -> memo.getTitle() != null
                && memo.getTitle().contains(keyword))
                .map(MemoResponse::from)
                .toList();
    }

    private void extracted(Long id) {
        if(!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "삭제하는데 메모가없대.");
        }
    }

    @Transactional
    public void delete(Long id) {
        extracted(id);
        repository.deleteById(id);
    }
}
