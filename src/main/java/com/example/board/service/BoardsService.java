package com.example.board.service;

import com.example.board.domain.Board;
import com.example.board.repository.BoardMemoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/*
	[ 스프링 빈 주입 방법 ]
	 1. 필드 주입    (필드에 @Autowired)  (권장하지 않음)
	 2. 생성자 주입  (생성자에 @Autowired)
	 3. Setter 주입 (Setter 정의)
 */

@Slf4j
@Service
public class BoardsService {
	// Service는 Repository에 의존하기 때문에 불러와야함
	// final 이 붙으면 초기화를 강제로 해줘야함
	private final BoardMemoryRepository boardRepository;

// 1. 필드 주입 방식
// 	@Autowired
	
	
	// 2. 생성자 주입 방식
	@Autowired // 생성자 주입
	public BoardsService(BoardMemoryRepository boardRepository) {
		this.boardRepository = boardRepository;
		log.info("BoardsService 생성자 호출");
	}
	
	// 3. Setter 주입 방식
//	@Autowired
//	public void setBoardRepository(BoardMemoryRepository boardRepository) {
//		this.boardRepository = boardRepository;
//	}
	
	// [전체 글 목록] 가져오는 메서드
	public List<Board> getList(){
		return boardRepository.findAll();
	}
	
	// [글 작성] 메서드
	public Board write(Board board){
		if (board != null){  // 안해도 되지만 안정장치로 만들어줌
			board.setId(null);
			board.setViewCount(0);
			board.setCreatedAt(LocalDateTime.now());
		}
		return boardRepository.save(board);
	}
	
	// [글 조회] 메서드
	public Board getById(Long id){
		return boardRepository.findById(id);
	}
	
	// [글 수정] 메서드
	public Board update(Long id, Board board){
		Board findBoard = boardRepository.findById(id);
		if (findBoard != null){
			findBoard.setTitle(board.getTitle());
			findBoard.setContent(board.getContent());
			return boardRepository.save(findBoard);
		}
		return null;
	}
	
	// [글 삭제] 메서드
	public Board delete(Long id){
		Board findBoard = boardRepository.findById(id);
		if (findBoard != null){
			boardRepository.deleteById(id);
			return findBoard;
		}
		return null;
	}
}
