package com.example.board.service;

import com.example.board.DTO.PostDTO;
import com.example.board.entity.PostEntity;
import com.example.board.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    // 게시글 전체 조회
    public List<PostEntity> getPostAll() {
        return postRepository.findAll();
    }

    // 게시글 저장
    public void savePost(PostDTO postDTO) {
        // 날짜를 YYYYMMDD 형태의 정수로 변환
        int dateInt = Integer.parseInt(
                LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE)
        );

        PostEntity postEntity = new PostEntity();
        postEntity.setTitle(postDTO.getTitle());
        postEntity.setContent(postDTO.getContent());
        postEntity.setUser_id(postDTO.getUser_id());
        postEntity.setBoard_id(postDTO.getBoard_id());

        // 초기값 세팅
        postEntity.setPost_date(dateInt);
        postEntity.setComment_cnt(0);
        postEntity.setHit_cnt(0);
        postEntity.setRecommend_cnt(0);

        postRepository.save(postEntity);
    }
}