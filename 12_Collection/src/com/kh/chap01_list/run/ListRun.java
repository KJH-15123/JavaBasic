package com.kh.chap01_list.run;

import java.util.ArrayList;
import java.util.List;

import com.kh.chap01_list.model.vo.Music;

public class ListRun {

	public static void main(String[]args) {
		/*
		 * 컬렉션(Collection)
		 * 자료구조가 내장되어 있는 클래스
		 * 자바에서 제공하는 자료구조를 담당하는 프레임워크
		 * - 자료구조 : 데이터를 효율적으로 다루는 개념
		 * - 프레임 워크 : 효율적인 기능들이 정이되어 있는 틀
		 *
		 * 데이터를 새롭게 추가하거나 삭제, 수정기능들이 정의되어 있는 저장소
		 * - 배열의 단점들을 보완한다.
		 * 
		 * 배열과 컬렉션의 차이점
		 * 배열의 단점
		 * 1. 한 타입의 데이터들만 저장 가능
		 * 2. 배열을 사용하고자 할 땐 크기를 지정해야한다.
		 * - 한번 지정한 크기는 변경 불가능하기 때문에 값의 추가 또는 크기를 키워야하는 경우
		 * 새 배열을 생성한 뒤 값을 복사해야한다.
		 * 3. 중간에 값이 추가되거나 삭제되어야 할 때 뒤에 있는 데이터들을 앞으로 당겨주거나 뒤로 밀어주는 작업을 해야함
		 * 컬랙션의 장점
		 * 1. 여러타입의 데이터를 저장 가능하다 (보편적으로 같은 타입으로 묶어서 사용-제너릭)
		 * 2. 크기에 제약이 없다
		 * - 크기를 지정하지 않아도 되고 만약 지정한 크기를 벗어나는 추가 작업이 생겨도 자동으로 늘어난가.
		 * 3. 중간에 값을 추가하거나 삭제하여도 나머지 데이터를 당겨주거나 밀어주는 작업을 할 필요가 없다.
		 * 
		 * 방대한 데이터를 담아두고 조회의 목적을 두고 사용할 때 배열이 효율적이고
		 * 방대한 데이터들이 추가 수정 삭제 될 경우에는 컬렉션을 이용하는 것이 좋다.
		 * 
		 * 컬렉션의 종류 3가지 계열
		 * List : 담고자 하는 값(value)만 저장/ 저장 순서 유지(index 개념)/ 중복값 허용
		 * Set : 담고자 하는 값(value)만 저장/ 저장 순서 유지하지 않음 (index 없음)/ 중복 허용 불가
		 * Matp : 담고자 하는 키(key) + 값(value) 세트로 저장
		 * 		  저장 순서 유지하지 않음/ 키(key) 중복 불가/ 값(value) 중복 허용
		 * */
		
//		//다형성을 적용하여 List자료형에 ArrayList객체 만들기
//		List list = new ArrayList();
//		//변경도 가능하다.
//		list = new LinkedList();
		
		//ArrayList 사용해보기
		List list = new ArrayList();
		
		System.out.println("==빈 리스트 출력");
		//생성된 리스트 출력해보기
		System.out.println(list);//[]비어있음
		
		//1. 리스트에 값 추가 메서드
		//.add(Object e) : 리스트의 끝 인덱스에 값을 추가하는 메서드
		//서로 다릉 자료형이 추가될 수 있음(순서 유지)
		list.add(10); //정수형
		list.add(99.5); //실수형
		list.add('한'); //문자형
		list.add(true); //논리형
		list.add("문자열 추가"); //문자열
		
		list.add(new Music("요즘노래","요즘가수"));
		
		
		//인덱스 지정해서 추가하기
		//.add(int index,Object e)
		list.add(0,new Music("옛날 노래","옛날 가수"));
		
		
		//2.값 수정해보기
		//set(int index,Object e) : 해당 인덱스에 위치한 대상을 수정
		Object o = list.set(0, "노래");
		
		
		//3. 값 삭제
		//remove(int index) : 해당 인덱스에 위치한 데이터를 삭제해주는 메서드
		o = list.remove(0);
		
		
		
		//remove(Object e)
		boolean result = list.remove((Character)'한'); //기본자료형 박싱
		
		
		//리스트에 담긴 데이터 개수 확인
		//size()
		
		System.out.println("==리스트 사이즈");
		System.out.println(list.size());
		
		//리스트가 비어있는지 확인
		//isEmpty() : boolean - 리스트가 비어있으면 true 아니면 false
		System.out.println("==리스트가 비어있는지");
		System.out.println(list.isEmpty());
		
		//리스트에 담긴 데이터를 인덱스를 이용해 추출하는 메서드
		//6. get(int index) : object
		System.out.println("==인덱스로 추출");
		System.out.println(list);
		int num = (int)list.get(0);
		System.out.println(num);
		System.out.println((double)list.get(1));
		System.out.println((boolean)list.get(2));
		System.out.println((String)list.get(3));
		System.out.println((Music)list.get(4));
		
		
		//리스트의 부분 추출
		//7.subList(int index.int index2) : List 
		//index부터 index2-1까지 추출
		
		System.out.println("==부분 추출");
		List sub = list.subList(0, 2);
		System.out.println(sub);
		
		//리스트 + 리스트 - 대상 리스트에 다른 컬렉션 데이터를 모두 넣어주는 메서드
		//8. addAll(Collection e) : boolean
		list.addAll(sub);
		
		
		//리스트에 있는 데이터를 모두 삭제하는 메서드
		//9.clear()
		System.out.println("==리스트 모두 삭제");
		list.clear();
		System.out.println("리스트가 비어있나요 : "+ list.isEmpty());
		
		
		//Music 객체만 담을 리스트 생성
		System.out.println("==객체 리스트 출력");
		ArrayList mList = new ArrayList();
		
		mList.add(new Music("노래1","김가수"));
		mList.add(new Music("노래2","나가수"));
		mList.add(new Music("노래3","박가수"));
		mList.add(new Music("노래4","최가수"));
		mList.add(new Music("노래5","이가수"));
		
		//반복문을 이용하여 각 객체별로 제목만 출력해보기
		//인덱스 활용 반복문과 향상된 for문 각각해보기
		
		int index = 0;
		int size = mList.size();
		for (int i = 0; i < size; i++) {
			String title = ((Music)mList.get(index)).getTitle();
			System.out.println(title);
			
			Music music = (Music)mList.get(index);
			System.out.println(music.getSinger());
		}
		
		System.out.println("==향상된 for문");
		for(Object obj : mList) {
			Music ms = (Music)obj;
			System.out.println(ms.getTitle());
		}
		//위와같이 리스트에 담을 자료형을 지정하지 않으면
		//매번 형변환을 해야한다. 이때 자료형을 지정하는 방법은 generic타입 설정이다.
		
		System.out.println("==리스트 출력");
		System.out.println(list);
		System.out.println(result); // 수정되는 대상이 반환된다.
	}
}
