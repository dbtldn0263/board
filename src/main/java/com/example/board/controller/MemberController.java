package com.example.board.controller;

import com.example.board.domain.Member;
import com.example.board.dto.BoardForm;
import com.example.board.dto.LoginForm;
import com.example.board.dto.MemberJoinForm;
import com.example.board.service.BoardService;
import com.example.board.service.MemberService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Slf4j
@Controller
@RequiredArgsConstructor
public class MemberController {
	private final MemberService memberService;
	private final BoardService boardService;
	
	// 회원 가입 페이지 이동
	@GetMapping("/join")
	public String join (Model model) {
		model.addAttribute("joinForm", new MemberJoinForm());
		return "member/join";
	}
	
	// 회원 가입 처리
	@PostMapping("/join")
	public String join(@ModelAttribute("joinForm") MemberJoinForm joinForm, Model model) {
//        log.info("member={}", member);
		// 회원 아이디 중복 체크
		if (memberService.isDuplicateLoginId(joinForm.getLoginId())) {
			// 중복된 아이디가 있으면 가입 안됨
			log.info("이미 사용중인 아이디 입니다.");
//            model.addAttribute("joinForm", new MemberJoinForm());
			model.addAttribute("error", "이미 사용중인 아이디 입니다.");
			return "/member/join";
		}
		memberService.join(joinForm);
		log.info("회원가입 완료");
		return "redirect:/login";
	}
	
	// 로그인 페이지
	@GetMapping("/login")
	public String login(
			@RequestParam(required = false) String redirectUrl,
			Model model) {
		log.info("redirect url: {}", redirectUrl);
		if (redirectUrl != null) {
			model.addAttribute("redirectUrl", redirectUrl);
		}
		model.addAttribute("loginForm", new LoginForm());
		return "member/login";
	}
	
	// 로그인 처리
	@PostMapping("/login")
	public String login(
			@ModelAttribute("loginForm") LoginForm loginForm,
			@RequestParam(required = false) String redirectUrl,
			Model model,
			HttpServletRequest request) {
		Optional<Member> loginMember
				= memberService.login(loginForm.getLoginId(), loginForm.getPassword());
		if (loginMember.isEmpty()) {
			log.info("아이디 또는 비밀번호가 올바르지 않습니다.");
			return "member/login";
		}
		// 로그인이 성공 하면 -> 세션에 회원 정보를 저장
		HttpSession session = request.getSession();
		session.setAttribute("loginMember", loginMember.get());
		
		log.info("로그인 성공");
		log.info("redirect url: {}", redirectUrl);
		if (redirectUrl != null) {
			return "redirect:" + redirectUrl;
		}
		return "redirect:/";
	}
	
	@PostMapping("/logout")
	public String logout(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session != null) {
			session.invalidate();   // 세션 폐기 -> 로그아웃 처리
		}
		return "redirect:/boards";
	}
}







