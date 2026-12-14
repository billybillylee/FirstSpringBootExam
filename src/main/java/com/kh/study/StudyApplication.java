package com.kh.study;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudyApplication {
	
	//애플리케이션 구동 => @SpringBootApplication애노테이션이 붙은 클래스의 main메서드 호출
	
	//@EnableAutoConfiguration => ComponentScan, 자동구성클래스(starter추가한것들) 
	// => @Conditional 애노테이션 조건검사
	
	// AutoConfiguartion(자동구성)
	// 애플리케이션 클래스패스에 존재하는 라이브러리 및 설정을 기반으로 Bean을 싸그리몽땅 자동으로 구성
	// 개발자가 설정을 하나도 안하고 바로 개발을 시작할 수 있음.

	public static void main(String[] args) {
		SpringApplication.run(StudyApplication.class, args);
	}

}
