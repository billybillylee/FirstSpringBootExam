package com.kh.study.api.model.vo;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Value;

@Value
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
	private final Integer code;
	private final String message;
	private final T data;
	/*
	 * 제네릭이 오브젝트보다 좋은점
	 * 
	 * 타입 안정성 => Object받으면 꺼내 쓸 때 캐스팅을 강제로 해야되고, 틀려도 컴파일러가 못잡음
	 * IDE 자동완성 가능 / 가독성 굿 => ResponseEntity<ApiResponse<Map<String, String>>>
	 */
	//200 성공 응답
	public static <T> ApiResponse<T> success(T data){
		return new ApiResponse<>(200,"요청에 성공했슴둥", data);
	}
	
	public static <T> ApiResponse<T> success(){
		return new ApiResponse<>(200, "요청에 성공했슴둥", null);
	}
	//201 성공응답
	public static <T> ApiResponse<T> created(T data){
		return new ApiResponse<>(201, "요청에 성공했습니다", data);
	}
	//204 응답
	public static <T> ApiResponse<T> noContent() {
		return new ApiResponse<>(204, "요청에 성공했습니다.", null);
	}
	//400 응답
	public static <T> ApiResponse<T> badRequest(T data) {
		return new ApiResponse<>(400, "유효하지 않은 접근입니다.", data);
	}
	public static <T> ApiResponse<T> notFound() {
		return new ApiResponse<>(404, "잘못된 요청입니다.", null);
	}
	
	/*
	 * static Factory pattern
	 * 
	 * 1. 메서드 이름으로 역할을 유추할 수 있음
	 * 2. 객체 생성을 한 곳에서 통제할 수 있음
	 * 
	 * 
	 */
}
