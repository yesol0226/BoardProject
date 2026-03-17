package com.example.board.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

//Get 생성자와 Set 생성자를 한방에 처리
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor //기본생성자 없이 생성자를 생성한다.
@Builder
@Entity(name = "board") //

public class BoardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    //
    private  String title;
    private  String description;
    private  int createDate;

}

