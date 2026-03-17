package com.example.board.controller;



import com.example.board.DTO.PostDTO;
import com.example.board.service.PostService;
import org.springframework.ui.Model;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/post")
@RequiredArgsConstructor

public class PostController {
    private final PostService postService;

    //게시글 목록
    @GetMapping("/list")
    public String postList(Model model) {
        model.addAttribute("postList", postService.getPostAll());
        return "post/list";
    }

    //게시글 작성 화면
    @GetMapping("/write")
    public String postWrite(){
        return "post/write";
    }

    //게시글 작성 저장 저장 후 다시 게시글 목록으로 돌아가기
    @PostMapping("/save")
    public String savePost(@RequestBody PostDTO postDTO){
        postService.savePost(postDTO);
        return "redirect/post/list";
    }

}
