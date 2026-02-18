package com.sparta.memo.service;

import com.sparta.memo.dto.MemoRequestDto;
import com.sparta.memo.dto.MemoResponseDto;
import com.sparta.memo.entity.Memo;
import com.sparta.memo.repository.MemoRepository;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class MemoService {

    private final JdbcTemplate jdbcTemplate;

    public MemoService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public MemoResponseDto createMemo(MemoRequestDto requestDto) {
        // RequestDto -> Entity
        Memo memo = new Memo(requestDto);
        MemoRepository repository = new MemoRepository(jdbcTemplate);
        Memo saveMemo = repository.save(memo);
        return new MemoResponseDto(saveMemo);
    }

    public List<MemoResponseDto> getMemoList() {
        MemoRepository repository = new MemoRepository(jdbcTemplate);
        List<Memo> memoList = repository.findAll();
        return memoList.stream().map(MemoResponseDto::new).toList();
    }

    public Long update(Long id, MemoRequestDto requestDto) {
        MemoRepository repository = new MemoRepository(jdbcTemplate);
        return repository.update(id, requestDto);

    }


    public Long delete(Long id) {
        MemoRepository repository = new MemoRepository(jdbcTemplate);
        return repository.delete(id);
        // 해당 메모가 DB에 존재하는지 확인
    }


}
