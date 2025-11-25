package com.kh.operater;

public class A_Arithmetic {
	
	public void method1() {
		//산술 연산자 : 이항 연산자로 연산 방법, 우선순위가 일반 수학 산술과 동일하다.
		// +, -, *, /, % (modular 연산)
		
		int num1 = 10;
		int num2 = 3;
		
		int sum = num1 + num2;
		
		System.out.println("num1 + num2 : "+ (num1+num2));
		System.out.println("num1 - num2 : "+ (num1-num2));
		System.out.println("num1 * num2 : "+ (num1*num2));
		System.out.println("num1 / num2 : "+ (num1/num2));
		System.out.println("num1 % num2 : "+ (num1%num2));
	}

}
