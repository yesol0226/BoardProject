package com.example.board.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

//수정: "Comment" -> "User" (또는 "Users", DB 테이블명과 매칭 고려)
@Entity(name = "User")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String Userid;
    private String Password;
    private String email;
    private String nickname;
    private int signupdate;
    private int lastlogin;
}