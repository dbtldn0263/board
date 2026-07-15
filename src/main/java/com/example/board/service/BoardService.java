package com.example.board.service;

import com.example.board.domain.Board;
import com.example.board.domain.Member;
import com.example.board.dto.BoardForm;
import com.example.board.repository.BoardRepository;
import com.example.board.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Transactional(readOnly = true)
@RequiredArgsConstructor    // 생성자 주입
@Service
public class BoardService {
	private final BoardRepository boardRepository;
	private final MemberRepository memberRepository;
	
	// 전체 글 목록
	public List<Board> getList() {
		return boardRepository.findAllWithMember();
	}
	
	// 글 작성
	@Transactional
	public Board write(BoardForm boardForm, String writer) {
		// writer로 회원 정보 조회
		Optional<Member> member = memberRepository.findByLoginId(writer);
		Member loginMember = null;
		if (member.isPresent()) {
			loginMember = member.get();
			// Board 클래스의 생성자를 호출하여 Board 객체 생성
			Board board = new Board(
					boardForm.getTitle(),
					boardForm.getContent(),
					loginMember);
			// 데이터베이스에 저장
			return boardRepository.save(board);
		}
		return null;
	}
	
	// 글 조회(조회 수 증가)
	@Transactional
	public Board getDetailAndIncreaseView(Long id) {
		Board board = getById(id);
		board.setViewCount(board.getViewCount() + 1);
		return board;
	}
	
	// 글 조회
	public Board getById(Long id) {
		
		return boardRepository.findWithMember(id);
	}
	
	// 글 수정
	@Transactional
	public void update(Long id, BoardForm boardForm) {
		Board board = getById(id);
		board.setTitle(boardForm.getTitle());
		board.setContent(boardForm.getContent());
	}
	
	// 글 삭제
	@Transactional
	public void delete(Long id) {
		boardRepository.deleteById(id);
	}
	
	// 글의 작성자와 로그인 회원의 아이디가 같은지 확인 (수정, 삭제 권한)
	public boolean isOwner(Long id, String loginId) {
		Board board = getById(id);
		if (board != null && board.getMember().getLoginId().equals(loginId)) {
			return true;
		}
		return false;
	}
}







