package com.kh.operater;

public class D_LogicalN {
	
	//논리 부정 연산자 : 논리값(true/false)를 반대로 바꿔주는 연산자
	//[표현법]!논리값
	
	public void method1() {
		
		System.out.println("논리값 true의 부정 : " + !true);
		System.out.println("논리값 false의 부정 : " + !false);
		
		boolean flag = 10<3;
		boolean flag2 = 5>3;
		
		System.out.println("!flag : " + flag);
		System.out.println("!flag2 : " + flag2);
	}

}
