package com.example.board.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostDTO {
    private Long id;
    private String title;
    private String content;
    private Long user_id;
    private Integer comment_cnt;
    private Integer post_date;
    private Integer hit_cnt;
    private Integer recommend_cnt;
    private Long board_id;
}