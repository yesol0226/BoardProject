package com.example.board.service;

import com.example.board.DTO.BoardDTO;
import com.example.board.entity.BoardEntity;
import com.example.board.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Service
@RequiredArgsConstructor

public class BoardService {

    private final BoardRepository boardRepository;

    public List<BoardEntity> getBoardAll(){

        return boardRepository.findAll();
    }



    public void saveBoard (BoardDTO value){
        int dateInt = Integer.parseInt(
                LocalDate.now()
                        .format(DateTimeFormatter.BASIC_ISO_DATE)
        );
        boardRepository.save(
                BoardEntity.builder()
                        .title(value.getTitle())
                        .description(value.getDescription())
                        .createDate(dateInt)
                        .build()
        );
    }

    public BoardEntity getBoardById(Long id) {
        return boardRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("not found id : " + id)
        );
    }

    public void updateboard(Long id, BoardDTO boardDTO) {
        BoardEntity board = boardRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Not found id : " + id)
        );

        if(boardDTO.getTitle() != null) {
            board.setTitle(boardDTO.getTitle());
        }
        if(boardDTO.getTitle() != null) {
            board.setDescription(boardDTO.getDescription());
        }


        boardRepository.save(board);
    }

    public void deleteBoard(Long id) {
        BoardEntity board = boardRepository.findById(id).orElseThrow(
                        () -> new IllegalArgumentException("Not found id" + id)
                );
            boardRepository.delete(board);
    }
}
