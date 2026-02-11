package com.sparta.memo.controller;

import com.sparta.memo.dto.MemoRequestDto;
import com.sparta.memo.dto.MemoResponseDto;
import com.sparta.memo.entity.Memo;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    @PutMapping("/{id}")
    public Long updateMemo(@PathVariable Long id, @RequestBody MemoRequestDto requestDto) {
        if (!memoList.containsKey(id))
            throw new RuntimeException("메모가 존재하지 않습니다!");
        Memo memo = memoList.get(id);
        memo.update(requestDto);
        return memo.getId();
    }

    @DeleteMapping("/{id}")
    public Long deleteMemo(@PathVariable Long id) {
        if (!memoList.containsKey(id))
            throw new RuntimeException("메모가 존재하지 않습니다!");
        return memoList.remove(id).getId();
    }
}
