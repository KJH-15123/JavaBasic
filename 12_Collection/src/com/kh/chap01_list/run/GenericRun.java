package com.kh.chap01_list.run;

import java.util.ArrayList;

import com.kh.chap01_list.model.vo.Music;

public class GenericRun {

	public static void main(String[]args) {
	
		/*
		 * 제네릭(generic)
		 * 컬렉션 안에서 다룰 타입들을 미리 정해주는 역할 - 명시적으로 지정
		 * 객체의 형변환을 사용할 필요가 없어진다.
		 * 
		 * 만약 제너릭을 제시한다면 <클래스타입>으로 지정한다.
		 * 별도의 제너릭을 지정하지 않으면 Object가 기본값이다.
		 * 
		 * 제네릭을 사용하는 이유
		 * 1. 저장할 타입의 제한을 두기 위해
		 * 2. 매번 형변환 하는 절차를 없애기 위해
		 * 
		 * [표현법]
		 * ArrayList<E> list = new ArrayList<E>();
		 * 왼쪽 선언문에만 자료형을 추가해주면 오른쪽은 생락 가능
		 * ArrayList<E> list = new ArrayList<>();
		 * */
		
		
		ArrayList<String> sList = new ArrayList<>();
		
//		//String을 제외한 자료형은 허용되지 않는다.
//		sList.add(10);
//		sList.add(99.5);
//		sList.add(true);
//		sList.add('문');
		sList.add("문자열");
		sList.add(null);
		System.out.println(sList);
		
		System.out.println("== 제너릭 출력");
		ArrayList<Music> mList = new ArrayList<>();
		mList.add(new Music("아무노래","김지환"));
		mList.add(new Music("슬픈노래","이상우"));
		mList.add(new Music("기쁜노래","박지원"));
		mList.add(new Music("신나는노래","최경아"));
		
		//반복문을 이용해 출력해보기
		//제네릭 타입을 지정하면 형변환 처리를 하지 않고도 사용 가능
		for(Music s : mList) {
			System.out.println("가수 : "+s.getSinger()+" \\ 제목 : "+s.getTitle());
		}
		
		for (int i = 0; i < mList.size(); i++) {
			Music mic = mList.get(i);
			System.out.println(mic.getSinger()+"의 "+mic.getTitle());
		}
		
		//기본 자료형을 이용하고 싶다면 Wrapper 클래스 이용
		ArrayList<Integer> iList = new ArrayList<>();
		ArrayList<Double> dList = new ArrayList<>();
		ArrayList<Character> cList = new ArrayList<>();
		
		
		
		
		
		
		
		System.out.println("== 전체 출력");
		System.out.println(mList);
	}
	
	
}
