package com.example.board.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@Entity
@Getter @Setter
public class Board {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;                    // 식별자
	private String title;               // 제목
	
	@Column(columnDefinition = "TEXT")
	private String content;             // 내용
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "member_id")
	private Member member;              // 작성자(회원 아이디)
	private int viewCount;              // 조회수
	private LocalDateTime createdAt;    // 작성 시간
	
	public Board(String title, String content, Member member) {
		this.title = title;
		this.content = content;
		this.member = member;
		this.viewCount = 0;
		this.createdAt = LocalDateTime.now();
	}
	
}
