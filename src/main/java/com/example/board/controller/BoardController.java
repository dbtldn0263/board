package com.example.board.controller;

import com.example.board.domain.Board;
import com.example.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Slf4j
@RequiredArgsConstructor	// 생성자 주입
@RequestMapping("/boards")
@Controller
public class BoardController {
	private final BoardService boardService;
	
	// 생성자 주입
//	 @Autowired
//	public BoardController(BoardService boardService){
//		this.boardService=boardService;
//	}
	
	// 글 목록
	@GetMapping
	public String list(Model model){
		model.addAttribute("boards",boardService.getList());
		return "board/list";
	}
	// 글쓰기 화면 이동
	@GetMapping("/write")
	public String writeForm(){
		return "board/write";
	}
	// 글쓰기 처리
	@PostMapping("/write")
	public String write(@ModelAttribute Board board){
		log.info("글쓰기 처리");
		log.info("제목: {}",board.getTitle());
		log.info("작성자: {}",board.getWriter());
		log.info("내용: {}",board.getContent());
		boardService.write(board);
		return "redirect:/boards";
	}
	
	// 글 상세보기
	@GetMapping("/{id}")
	public String detail(@PathVariable Long id, Model model){
		// id로 Board를 받아온다.
		Board board = boardService.getById(id);
		// model에 담아서 리턴
		model.addAttribute("board",board);
		return "board/detail";
	}
	
	// 글 수정 화면 이동
	@GetMapping("/{id}/edit")
	public String editForm(@PathVariable Long id, Model model){
		
		Board board = boardService.getById(id);
		
		model.addAttribute("board", board);
		
		return "board/edit";
	}
	
	// 글 수정 처리
	@PostMapping("/{id}/edit")
	public String edit(@PathVariable Long id,
					   @ModelAttribute Board board){
		
		boardService.update(id, board);
		
		return "redirect:/boards/" + id;
	}
	// 글 삭제
	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id){
		
		boardService.delete(id);
		
		return "redirect:/boards";
	}
}
