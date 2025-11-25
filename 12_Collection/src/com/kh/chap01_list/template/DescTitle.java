package com.kh.chap01_list.template;

import java.util.Comparator;

import com.kh.chap01_list.model.vo.Music;

//정렬 기준용 클래스 , 제목 내림차순으로
public class DescTitle implements Comparator<Music> {

	@Override
	public int compare(Music o1, Music o2) {
		// o2를 대상으로 지정해서 내림차순 정렬 처리
		return o2.getTitle().compareTo(o1.getTitle());
	}

}
