package com.kh.chap02_set.run;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class SetRun {

	public static void main(String[] args) {

		/*
		 * HashSet 값만 저장, index개념 없음(순서 유지하지 않음) 중복 허용하지 않음 [표현법] HashSet 참조 변수명 = new
		 * HashSet();
		 * 
		 * list와의 차이점 - 리스트는 중복을 허용하고 순서를 유지한다. - 리스트에는 index개념이 존재한다.
		 */

		// list는 값이 중복이 가능하다 (null까지)
		System.out.println("===list");
		ArrayList list = new ArrayList();
		list.add(10);
		list.add("안녕하세요");
		list.add(100.5);
		list.add(10);
		list.add(null);
		list.add(null);

		System.out.println(list);

		Set set = new HashSet();

		// 값 추가 메서드
		// 1. add(Object e) : boolean
		set.add(10);
		set.add("안녕하세요");
		set.add(100.5);
		set.add(true);
		set.add('해');

		// set는 순서대로 저장하지 않음.
		System.out.println("===set");
		System.out.println(set); // 저장 순서 유지하지 않음

		set.add(10);
		set.add("안녕하세요");
		set.add('해');
		set.add(77);
		set.add(null);
		set.add(null);

		// 중복 허용하지 않음
		System.out.println("===중복 가능 확인");
		System.out.println(set);

		// 대상을 제거하는 메서드
		// 2. remove()
		System.out.println("===특정 값 제거");
		boolean result = set.remove('해');
		System.out.println(set);
		// 지웠는지 boolean값으로 반환
		System.out.println("===삭제 성공여부 boolean 반환");
		System.out.println(result);

		// 담겨진 데이터 개수 반환 메서드
		// 3.size() : int
		System.out.println(set.size());

		// 담겨진 데이터 전부 삭제 메서드
		// 4. clear();
		set.clear();
		System.out.println(set);

		// 해당 저장소가 비어있는지 확인 메서드
		// 5. .inEmplty : boolean
		System.out.println("set은 비어있나요? : " + set.isEmpty());

	}

}
