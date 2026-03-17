package com.example.board.controller;

import com.example.board.DTO.BoardDTO;
import com.example.board.entity.BoardEntity;
import com.example.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/board")
@RequiredArgsConstructor

public class BoardController {

    private final BoardService boardService;


    //Read
    @GetMapping("/helloworld")
    public String helloword(){
        return "HelloWorld";
    }

    @GetMapping("/all")
    public List<BoardEntity> getAllBoard(){
        // 2. 직접 new로 생성하지 않고, 주입받은 boardService를 사용합니다.
        return boardService.getBoardAll();
    }


    //Create
    @PostMapping("/save")
    public void saveBoard(@RequestBody BoardDTO boardDTO){
        boardService.saveBoard(boardDTO);

    }

    @GetMapping("/get/{id}")
        public BoardEntity getBoardById(@PathVariable Long id){
        return boardService.getBoardById(id);
    }

    //Update
    @PutMapping("{id}") //전체수정
    public void updateBoard(@PathVariable Long id,@RequestBody BoardDTO boardDTO){
        boardService.updateboard(id, boardDTO);
    }

   // @PatchMapping() //부분 수정


    //Delete 짜오기 (조회하고 삭제)
    @DeleteMapping("/{id}")
    public void deleteBoard(@PathVariable Long id) {
        boardService.deleteBoard(id);
    }
}





