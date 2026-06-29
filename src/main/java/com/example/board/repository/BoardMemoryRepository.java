package com.example.board.repository;

import com.example.board.BoardApplication;
import com.example.board.domain.Board;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// 스프링 빈으로 등록
// 1. @Component
// 2. @Configuration  설정 파일에서 사용

@Slf4j
@Repository
// @Component 붙여주면 스프링 빈으로 등록 됨
public class BoardMemoryRepository {
	private final Map<Long, Board> store = new ConcurrentHashMap<>();  // Long [key] / Board [Value]
	private Long sequence = 1L;
	
	
	// 생성자
	public BoardMemoryRepository (){
		log.info("BoardMemoryRepository 생성");
		
		// 초기 데이터 생성    board 객체를 만들어서 store에 put
		Board board1 = new Board();
		board1.setId(sequence);
		board1.setTitle("첫 번째 글입니다.");
		board1.setContent("첫 번째 글 내용입니다.");
		board1.setWriter("홍길동1");
		board1.setCreatedAt(LocalDateTime.now());
		store.put(sequence++, board1);
		// Store 쪽 게시글 하나 완성
		
		Board board2 = new Board();
		board2.setId(sequence);
		board2.setTitle("두 번째 글입니다.");
		board2.setContent("두 번째 글 내용입니다.");
		board2.setWriter("홍길동2");
		board2.setCreatedAt(LocalDateTime.now());
		store.put(sequence++, board2);
		
		Board board3 = new Board();
		board3.setId(sequence);
		board3.setTitle("세 번째 글입니다.");
		board3.setContent("세 번째 글 내용입니다.");
		board3.setWriter("홍길동3");
		board3.setCreatedAt(LocalDateTime.now());
		store.put(sequence++, board3);
	}
	
	
	// 게시글 저장 / 수정
	public Board save (Board board){
		if (board.getId() == null){ // 안전 장치
			board.setId(sequence++);
		}
		store.put(board.getId(), board);
		return board;
	}
	
	// 모든 게시글 조회  [findAll 메서드]
	public List<Board> findAll() {  // 원본인 List는 따로 있고 / board 값들을 List 형식으로 변환 후 return
		return store.values().stream().toList();
		// [store]는 Map / [values] 키 빼고 value만 return / [stream] 중간 연산자 / [toList] 타입으로 변경
		
	}
	
	
	// Id 값으로 조회 및 삭제를 할 수 있음
	
	// 단건 조회
	public Board findById(Long id){
		return store.get(id);
	}
	
	// 게시글 삭제
	public void deleteById(Long id) {
		store.remove(id);  // 같은 id key 값을 삭제
	}
	
	
}
