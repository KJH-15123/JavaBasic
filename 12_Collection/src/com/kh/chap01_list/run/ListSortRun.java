package com.kh.chap01_list.run;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import com.kh.chap01_list.model.vo.Music;
import com.kh.chap01_list.template.AscSinger;
import com.kh.chap01_list.template.DescTitle;

public class ListSortRun {

	public static void main(String[] args) {

		// 컬렉션에 담긴 데이터를 정렬해보자
		// Collections 이용하기

		ArrayList<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(7);
		list.add(31);
		list.add(28);
		list.add(9);

		System.out.println("==정렬 전");
		System.out.println(list);

		// Collections.sort(List list) - 리스트 정렬 메서드
		System.out.println("==정렬");
		Collections.sort(list);
		System.out.println(list);

		System.out.println("==역순 정렬");
		Collections.sort(list, Collections.reverseOrder());
		System.out.println(list);

		// 문자열 정렬시키기
		ArrayList<String> sList = new ArrayList<>();

		sList.add("바다");
		sList.add("하늘");
		sList.add("구름");
		sList.add("별");
		sList.add("달");
		sList.add("바람");

		System.out.println("==일반 출력");
		System.out.println(sList);

		System.out.println("==정렬 출력");
		Collections.sort(sList);
		System.out.println(sList);

		System.out.println("==역순 정렬");
		Collections.sort(sList, Collections.reverseOrder());
		System.out.println(sList);

		ArrayList<Music> mList = new ArrayList<>();
		mList.add(new Music("바다", "한지원"));
		mList.add(new Music("하늘", "김정환"));
		mList.add(new Music("구름", "박기태"));
		mList.add(new Music("별", "유승연"));
		mList.add(new Music("바람", "김가연"));

		System.out.println("==일반 출력");
		for (Music m : mList) {
			System.out.println(m);
		}

		System.out.println("==정렬 출력");
		// 자료형 클래스에서 어떤 방식으로 정렬할 것인지 구현해야함.
		Collections.sort(mList);
		for (Music m : mList) {
			System.out.println(m);
		}
		/*
		 * Collections.sort()메서드의 경우 내부적으로 compareTo 메서드를 수행하여 각 요소의 정렬 기준대로 정렬을 수행하기
		 * 때문에 해당 기준이 잡혀있지 않다면 처리할 수 없다. 때문에 정의한 클래스 객체를 정렬하고 싶다면 해당 클래스에 정렬기준을 추가해야한다.
		 */

		String str1 = "가나다";
		String str2 = "라라라";
		String str3 = "다다다";
		String str4 = "가나다";

		// CompareTo의 반환값의 의미 확인

		System.out.println(str1.compareTo(str2)); // 음수
		System.out.println(str1.compareTo(str4)); // 0
		System.out.println(str3.compareTo(str1)); // 양수
		// 음수 : 현재 문자열이 작다.
		// 양수 : 현재 문자열이 크다.
		// 0 : 동일한 문자열이다.
		// 각 숫자는 유니코드값을 가지고 계산처리된다.

		// sort()를 사용할 때 별도의 기준을 제시하기
		// 익명 객체를 생성하여 해당 객체에 생성과 동시에 정렬기준 정의하기
		// 일반적으로는 비효율적인 방법
		System.out.println("==원본 클래스를 건드리지 않고 정렬 기준 제시");
		Collections.sort(mList, new Comparator<Music>() {

			@Override
			public int compare(Music o1, Music o2) {
				return o1.getSinger().compareTo(o2.getSinger());
			}
		});
		 
		for (Music m : mList) {
			System.out.println(m);
		}
		
		Collections.sort(mList); //초기화
		
		//정렬 확인을 위한 추가 생성자 생성
		mList.add(new Music("화개장터","김가연"));
		mList.add(new Music("인형","김가연"));
		mList.add(new Music("가위","김가연"));
		
		//정렬 기준 클래스를 두번째 인자로 전달하기
		Collections.sort(mList,new AscSinger());
		System.out.println("==정렬 기준 클래스로 정렬하기");
		
		for (Music m : mList) {
			System.out.println(m);
		}
		
		System.out.println("==제목 내림차순 정렬");
		Collections.sort(mList,new DescTitle());
		
		for (Music m : mList) {
			System.out.println(m);
		}
		
		
		//Collections.shuffle() 순서 무작위로 섞어주는 메서드
		System.out.println("==무작위로 섞어주기");
		Collections.shuffle(mList);
		for (Music m : mList) {
			System.out.println(m);
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}
}
