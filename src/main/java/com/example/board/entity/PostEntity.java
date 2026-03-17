package com.example.board.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Post")

public class PostEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String title;
    private String content;
    private Long user_id;
    private Integer comment_cnt;
    private Integer post_date;
    private Integer hit_cnt;
    private Integer recommend_cnt;
    private Long board_id;

}
