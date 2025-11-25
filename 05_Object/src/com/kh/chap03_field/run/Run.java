	package com.kh.chap03_field.run;

import com.kh.chap03_field.model.vo.FieldTest1;
import com.kh.chap03_field.model.vo.FieldTest2;
import com.kh.chap03_field.model.vo.FieldTest3;

public class Run {
	
	public static void main(String []args) {
		
		
		//객체 생성시 기본생성자 구문으로 global 변수 초기화(기본값)
		FieldTest1 ft = new FieldTest1();
		//test 메소드 호출 시 num,local 지역변수 할당
		ft.test(10);
		//메소드 종료시 지역변수 소멸
		
		//global변수는 객체가 소멸될 때 같이 소멸된다.
		//객체를 소멸시키는 방법 (더 이상 참조 되지 않도록 만들기)
		
		ft = null; //ft참조변수에 null을 대입해서 기존 객체 주소값 덮어쓰기
		
		
		//다른 패키지에서 접근 제한자 확인해보기
		FieldTest2 ft2 = new FieldTest2();
		
		System.out.println(ft2.pub);
		//오류! System.out.println(ft2.pro); (상속시에는 가능)
		//오류! System.out.println(ft2.def);
		//오류! System.out.println(ft2.pri);
		
		
		//static final 확인해보기
		FieldTest3 ft3 = new FieldTest3();
		System.out.println(ft3.STR);
		
		ft3 = null;
		
		//ft3.STR = "변경"; // 상수라 변경 불가
		FieldTest3.test();
		System.out.println(FieldTest3.sta);
		System.out.println(FieldTest3.NUM);
		
		
	}

}
