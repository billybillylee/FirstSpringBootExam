package com.kh.study.human.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.study.exception.BadHumanNameException;
import com.kh.study.exception.HumanNotFoundException;
import com.kh.study.human.model.dao.HumanMapper;
import com.kh.study.human.model.dto.HumanDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HumanService {
	
	private final HumanMapper humanMapper;

	public void insertHuman(HumanDto human) {
		/*
		if(human.getHumanName().trim().length() == 0) {
			throw new BadHumanNameException("유효하지 않은 이름입니다.");
		}
		*/
		humanMapper.save(human);
	}

	public List<HumanDto> selectHumanList() {
		return humanMapper.selectHumanList();
	}

	public HumanDto selectHuman(Long humanNo) {
		/*
		HumanDto human = humanMapper.selectHuman(humanNo);
		
		if(human == null) {
			throw new HumanNotFoundException("존재하지 않는 회원입니다.");
		}
		
		return human;
		 .orElse => 없으면 인자를 기본값으로 쓰겠다. => 값이 있어도 항상 실행 
		 .orElseGet => 없으면 인자를 그때 만들어서 쓰겠다. => 값이 없을때만 실행
		 
		 Optional => 단건조회할 때 반환타입으로만 사용 => 필드나 매개변수에 작성하지 않음
		  	      => . get() => 사용하지 않는것이 관례. 비어있으면 null체크 안한것과 같음
		*/
		return humanMapper.selectHuman(humanNo)
						  .orElseThrow(() -> new HumanNotFoundException("존재하지 않는 회원입니다."));
		//Optional : null을 반환하면 받는 쪽이 확인하는걸 깜빡할 수 있음
		//  		 Optional 반환하면 확인안하면 꺼낼 수 없음
	}

	public void delete(Long humanNo) {
		int result = humanMapper.delete(humanNo);
		
		if(result < 1) {
			throw new HumanNotFoundException("존재하지 않는 회원입니다.");
		}
		
	}

	public void update(Long humanNo, HumanDto human) {
		
		// UPDATE => case1. 수정하기 전에 먼저 SELECT을 해서 조회하고 수정할지
		//					ex) 게시글 수정
		//						=> 1.게시글 자체가 없을 수 있음 => 404
		//						=> 2.남의 글 수정요청 		 => 403
		//						=> 기존 값이 필요할 때 => 게시글 수정하면서 예전 첨부파일을 같이 수정
		//						배송하기 전 배송지 변경 / 배송 시작 배송지 변경 X
		
		//        => case2. 그냥 다이렉트로 UPDATE써서 수정하고 결과가 0인지 확인할지
		//					SQL이 한 번이라 빠르다. 코드도 한 번만 쓰면 됨 + 조회와 수정 사이에 틈이 없음
		
		human.setHumanNo(humanNo);
		int result = humanMapper.update(human);
		
		if(result < 1) {
			throw new HumanNotFoundException("존재하지 않는 회원입니다.");
		}
		
	}			
	
}
