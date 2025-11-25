package com.kh.chap02_set.run;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import com.kh.chap02_set.mode.vo.Student;

public class GenericSetRun {

	public static void main(String[] args) {

		// Set 저장소에 제네릭 타입 지정하여 사용하기

		HashSet<String> hs = new HashSet<>();
		hs.add("문자열");
		hs.add("추가");
		hs.add("문자열");
		// hs.add(10); 제네릭 타입을 지정하여 다른 자료형은 허용하지 않음
		System.out.println("==제네릭 지정");
		System.out.println(hs);

		// Student를 제네릭으로 갖는 Set저장소 만들기

		Set<Student> shs = new HashSet<>();

		Student s = new Student("김학생", 15, 100, "001");

		System.out.println("==학생 추가");
		shs.add(s);
		System.out.println(shs);

		System.out.println("==중복 생성 확인");
		shs.add(s); // s에 담긴 객체 주소값 추가(주소값 동일), 중복X

		// 같은 인자인 객체 추가(주소값 다름), 중복0
		// 하지만 Student에서 equals를 재정의 했기 때문에 중복으로 처리한다.
		shs.add(new Student("이학생", 18, 99, "002"));
		shs.add(new Student("이학생", 18, 99, "002"));
		shs.add(new Student("이학생", 18, 99, "002"));

		System.out.println(shs);

		// 해당 저장소에 같은 대상이 있는지(포함) 확인 메서드
		// contains(Object o) : boolean
		// equals 및 hashcode를 재정의하여 내부 필드값 기반비료를 수행시켜야 포함 확인 가능
		System.out.println(shs.contains(new Student("김학생", 15, 100, "001")));

		// set의 각 요소에 접근하는 방법

		// 불가능한 방법
//		for (int i = 0; i < shs.size(); i++) {
//			//리스트와 같이 get(index)는 없기 때문에 불가능
//			//System.out.println(shs.get(i));
//		}

		// 1. 향상된 for문 이용
		System.out.println("======set 각 요소에 접근하는 방법1");
		for (Student stu : shs) {
			System.out.println(stu);
		}

		// 2. HashSet에 담긴 모든 데이터를 ArrayList에 담에 인덱스로 접근하기
		ArrayList<Student> list = new ArrayList<>();
		System.out.println("======set 각 요소에 접근하는 방법2");
		list.addAll(shs);
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		System.out.println("======set 각 요소에 접근하는 방법3");
		// 2-2. ArrayList 생성할때 set 넣어 생성하기
		ArrayList<Student> list2 = new ArrayList<>(shs);
		for (Student sl2 : list2) {
			System.out.println(sl2);
		}

		// 3.Iterator (반복자) 사용
		Iterator<Student> it = shs.iterator();

		// set에 담겨있는 데이터를 반복 접근할 수 있는 반복자형태로 반환해준다.
		// 이때 각 요소에 접근하는 메서드는 next()메서드이다.

		// 해당 반복자에 더 이상 접근할 요소가 없을때 next()를 호출하면 예외 발생
		// 때문에 더 접근할 요소가 ㅇㅆ는지 판별 후 접근하기
		// StringTokenizer에서 했던 개념과 유사
		// hasNext() : boolean 다음 접근요소가 있는지 판별 메서드

		System.out.println("===반복자를 통해 출력");

		while (it.hasNext()) {
			Student student = it.next();
			System.out.println(student);
		}

		HashSet<Student> set = new HashSet<>();
		System.out.println("===새로운 set");
		set.add(new Student("김우빈", 30, 100, "001"));
		set.add(new Student("수지", 25, 88, "002"));

		// 향상된 for문 접근
		for (Student st : set) {
			System.out.println(st);

			// 향상된 for문 안에 remove메서드를 사용하면 오류 발생
			// set.remove(st);
		}

		Iterator<Student> it2 = set.iterator();
		System.out.println("==");
		while (it2.hasNext()) {

			Student sd = it2.next();
			System.out.println(sd);
			if (sd.getAge() == 30) {
				it2.remove(); //반복자 제거됨
			}
		}
		System.out.println("==");
		Iterator<Student> it3 = set.iterator();
		while (it3.hasNext()) {
			Student sd = it3.next();
			System.out.println(sd);
		}
		
		
		//보편적으로 단순 조회시 향상된 for문 사용
		//복잡한 순회 로직 처리시 iterator 사용
		//Map 저장소 사용시 key에 대한 처리시 iterator 필요
		//Map 저장소 같은 경우 key-value 형태이기 때문에
		//향상된 for문 이 불가능하여
		//key + value를 따로 처리해야하는데 이때 iterator가 사용된다.
	}

}
