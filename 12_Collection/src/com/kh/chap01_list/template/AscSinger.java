package com.kh.chap01_list.template;

import java.util.Comparator;

import com.kh.chap01_list.model.vo.Music;

//가수명을 기준으로 정렬시킬때 사용할 정렬 기준용 클래스
public class AscSinger implements Comparator<Music> {

	@Override
	public int compare(Music o1,Music o2) {
		
		//가수명이 같다면? 제목으로 기준 잡기
		if(o1.getSinger().equals(o2.getSinger())) {
			return o1.getTitle().compareTo(o2.getTitle());
		}
		
		return o1.getSinger().compareTo(o2.getSinger());
		
	}
}
//정렬을 역순으로 하고싶다면 o1과 o2의 위치를 바꾸면 된다.