package com.sparta.memo.dto;

import com.sparta.memo.entity.Memo;
import lombok.Getter;

@Getter
public class MemoResponseDto {
    private Long id;
    private String username;
    private String contents;

    public MemoResponseDto(Memo put) {
        this.id = put.getId();
        this.contents = put.getContents();
        this.username = put.getUsername();
    }
}
