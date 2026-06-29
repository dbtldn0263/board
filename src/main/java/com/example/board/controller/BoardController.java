package com.example.board.controller;

import com.example.board.domain.Board;
import com.example.board.service.BoardsService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequiredArgsConstructor  // 생성자를 주입 받겠다는 어노테이션 (아래의 코드가 필요 없음)
@RequestMapping("/boards")
@Controller

public class BoardController {
	
	// Controller는 Service에 의존하기 때문에 불러와야함
	private final BoardsService boardsService;
	
	// 생성자 주입
//	@Autowired
//	public BoardController(BoardsService boardsService) {   // BoardsService를 파라미터로 받음
//		this.boardsService = boardsService;
//	}
	
	// 글 목록
	@GetMapping // boards로 가게 하기 위해 사용 ()작성 안해도 됨
	public String list(Model model) {
		model.addAttribute("boards",boardsService.getList());
		return "board/list";
	}
	
	// 글 쓰기 화면 이동
	@GetMapping("/write")
	public String writeForm() {
		return "board/write";
	}
	
	// 글 쓰기 처리
	@PostMapping("/write")
	public String write(@ModelAttribute Board board) {
		log.info("글쓰기 처리");
		log.info("제목: {}", board.getTitle());
		log.info("작성자: {}", board.getWriter());
		log.info("내용: {}", board.getContent());
		boardsService.write(board);
		return "redirect:/boards";
	}
	
	
	
	// 메서드 정의 및 return
	
	// 글 상세보기
	@GetMapping("/{id}")
	public String detail(@PathVariable Long id , Model model) {
		// id로 Board를 받아온다.
		Board board = boardsService.getById(id);
		// model에 담아서 리턴
		model.addAttribute("board", board);
		return "board/detail";
	}
	
	// 글 수정 화면 이동
	@GetMapping("/{id}/edit")
	public String editForm(@PathVariable Long id , Model model) {
		// id로 Board를 받아온다.
		Board board = boardsService.getById(id);
		// model에 담아서 리턴
		model.addAttribute("board", board);
		return "board/edit";
	}
	
	// 글 수정 처리
	@PostMapping("/{id}/edit")
	public String edit(@PathVariable Long id, @ModelAttribute Board board) {
		// 서비스 클래스의 수정 메서드를 호출
		boardsService.update(id, board);
		return "redirect:/boards";
	}
	
	// 글 삭제
	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id) {
		// 서비스 클래스의 삭제 메서드를 호출
		boardsService.delete(id);
		return "redirect:/boards";
	}
	
}
