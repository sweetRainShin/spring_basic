package com.sparta.memo.controller;

import com.sparta.memo.dto.MemoRequestDto;
import com.sparta.memo.dto.MemoResponseDto;
import com.sparta.memo.entity.Memo;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/memos")
public class MemoController {

    private final Map<Long, Memo> memoList = new HashMap<>();

    @GetMapping("")
    public List<MemoResponseDto> getDtoList() {
        return memoList.values().stream().map(MemoResponseDto::new).toList();
    }

    @PostMapping("")
    public MemoResponseDto createDto(@RequestBody MemoRequestDto requestDto) {
        Memo memo = new Memo(requestDto);
        Long maxId = memoList.isEmpty() ? 1L : Collections.max(memoList.keySet()) + 1L;
        memo.setId(maxId);
        memoList.put(memo.getId(), memo);
        return new MemoResponseDto(memo);
    }
}
