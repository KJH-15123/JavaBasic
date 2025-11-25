package com.kh.varialbe.run;

import com.kh.varialbe.*; // 불러오고자 하는 클래스의 패키지 풀 경로 + 클래스 명

public class Run {

	public static void main(String[]args) {
		
		//calpay() 메소드를 호출하여 결과 확인해보기
		//A_Variable 클래스를 메모리 영역에 올려주기 (객체 생성)
		
		//클래스명 객체명 = new 클래스명();
		//A_Variable pay = new A_Variable();
		//위에서 선언한 별칭으로 메소드 호출하기
		
		//pay.calpay();
		//System.out.println();
		//pay.calpay2();
		
		//pay.declareVariable();
		//pay.constant();
		
		//B_Scanner b =new B_Scanner();
		//b.inputTest();
		//b.inputTest2();
		
		C_cast c = new C_cast();
		//c.autoCasting();
		c.forceCasting();
	}
}
