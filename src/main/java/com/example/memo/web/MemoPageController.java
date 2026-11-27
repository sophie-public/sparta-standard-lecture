package com.example.memo.web;

import com.example.memo.MemoRepository;
import com.example.memo.MemoResponse;
import com.example.memo.service.MemoService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
@RequestMapping("/memos-page")
public class MemoPageController {

    private final MemoRepository repository;
    //3-3-1. MemoService 주입
    private final MemoService service;

    // 3-3-1. 생성자 주입 (service)
    public MemoPageController(
            MemoRepository repository,
            MemoService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping
    public String showMemos(Model model) {
        // View의 이름으로, templates/memos.html을 사용해서 화면을 만듦.
        List<MemoResponse> memos = repository.findAll().stream().map(MemoResponse::from).toList();
        model.addAttribute("memos", memos);

        return "memos";
    }

    // 3-2-2. search 메서드 변경
    @GetMapping("/search")
    public String search(
            @RequestParam(name = "keyword") String keyword,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            Model model
    ) {

        if (page < 0 || size < 1) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "page는 0 이상, size는 1 이상이어야 합니다."
            );
        }
        // 3-2-2. 주석처리 및 service호출로 바꾸기.
        List<MemoResponse> memos = service.search(keyword, page, size);
        /*
                int searchSize = Math.min(size, 50);

                // size -> searchSize
                PageRequest pageRequest = PageRequest.of(
                        page, searchSize, Sort.by("id").ascending()
                );

                List<MemoResponse> memos = repository.findByTitleContaining(keyword, pageRequest)
                        .stream()
                        .map(MemoResponse::from)
                        .toList();
        */
        model.addAttribute("memos", memos);
        model.addAttribute("keyword", keyword);
        model.addAttribute("page", page);
        model.addAttribute("size", size);

        return "memos";
    }
}
