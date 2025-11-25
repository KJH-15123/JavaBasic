package com.kh.chap01.run;

import com.kh.chap01.abstraction.model.vo.Student;

public class Run {

	public static void main(String[]args) {
		
		//변수로 처리
		String name = "김학생";
		int age = 21;
		char genter = '남';
		
		String name2 = "이학생";
		int age2 = 22;
		char genter2 = '여';
	
		String name3 = "박학생";
		int age3 = 23;
		char genter3 = '여';
		
//		System.out.println("출력이 매우 번거롭다");
		
		
		//배열로 처리
		
		String[] allName = new String[3];
		allName[0]= "김학생";
		allName[1]= "이학생";
		allName[2]= "박학생";
		int[] allAge = new int[3];
		allAge[0] = 21;
		allAge[1] = 22;
		allAge[2] = 23;
		String[] allGen	= new String[3];
		allGen[0] = "남";
		allGen[1] = "여";
		allGen[2] = "여";
		
//		for (int i = 0; i < 3; i++) {
//			System.out.println(allName[i]);
//			System.out.println(allAge[i]);
//			System.out.println(allGen[i]);
//		}
		
		//변수에 비해 간략하나 여전히 관리하기 어려움
		
		//class를 활용해 처리하기
		Student kim = new Student();
		kim.name = "김학생";
		kim.age = 20;
		kim.gender = '남';
		
//		System.out.println("kim 객체에 담긴 값 : ");
//		System.out.println(kim.name);
//		System.out.println(kim.age);
//		System.out.println(kim.gender);

		Student lee = new Student();
		lee.name = "이학생";
		lee.age = 21;
		lee.gender = '여';
		
		Student park = new Student();
		park.name = "박학생";
		park.age = 23;
		park.gender = '여';
		
	}
}
