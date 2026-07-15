package com.example.board.service;

import com.example.board.domain.Member;
import com.example.board.dto.MemberJoinForm;
import com.example.board.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor    // 생성자 주입
public class MemberService {
	private final MemberRepository memberRepository;
	
	// 아이디 중복 확인
	public boolean isDuplicateLoginId(String loginId) {
		return memberRepository.findByLoginId(loginId).isPresent();
	}
	
	// 회원 가입
	@Transactional
	public void join(MemberJoinForm joinForm) {
		Member member = new Member(
				joinForm.getLoginId(),
				joinForm.getPassword(),
				joinForm.getName());
		
		memberRepository.save(member);
	}
	
	// 로그인
	// Member 객체의 password 필드와 사용자가 입력한 password 값이 같으면 Member를 리턴
	// 아니면 빈 Optional을 리턴
	public Optional<Member> login(String loginId, String password) {
//        Optional<Member> member = memberRepository.findByLoginId(loginId);
//        if (member.isPresent()) {
//            Member findMember = member.get();
//            if (findMember.getPassword().equals(password)) {
//                return member;
//            }
//        }
//        return Optional.empty();
		return memberRepository.findByLoginId(loginId)
				.filter(member -> member.getPassword().equals(password));
	}
	
}






