package com.kh.study;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name="부트 공부용 API", description="API 명세 작성해보기")
@RestController
@RequestMapping("study")
@RequiredArgsConstructor
public class StudyController {
	/*
	 * Spring Starter
	 * 
	 * 특정 기능에 필요한 의존성 라이브러리들을 한 번에 관리할 수 있는 개념
	 * 
	 * 웹 개발 해야지! -> Servlet, Spring MVC, DispatcherServlet, JSON관련 라이브러리...
	 * -> Spring Boot Starter Web : 웹 애플리케이션 개발에 필요한 의존성 라이브러리들이 모여있음
	 * 
	 * 개발을 할 때 필요한 기능이 있다 => Starter에서 추가 => 의존성관리를 직접하지않음.
	 * 모든 개발자가 동일한 Starter를 사용 => 프로젝트간 의존성 충돌 방지
	 * 
	 */

	private final Study study;
	
	/*
	@Operation(summary="응답 테스트", description="키 밸류로 반환")
	@ApiResponses({
		@ApiResponse(responseCode="200", description="요청성공"),
		@ApiResponse(responseCode="400", description="존재하지 않는 자원")
	})
	*/
	
	@GetMapping
	public Map<String, String> test() {
		return Map.of("result", "요청성공");
	}
	
}
