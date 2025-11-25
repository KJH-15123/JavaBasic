package com.kh.operater;

public class E_Comparison {
	
	//비교 연산자 (관계 연산자)

	
	/*
	 * 두개의 값을 비교하는 이항 연산자
	 * 비교 연산을 한 결과는 논리값(true/false)로 나온다.
	 * 특정 조건을 제시할 수 있는 제어문에서 많이 사용된다.
	 * 
	 * - 종류
	 * 1. 크고 작음을 비교
	 * ex) a < b, a > b, a >= b, a <= b
	 * 
	 * 2. 일치함을 비교
	 * ex) a == b , a != b,
	 * */
	
	public void method1() {
		
		int a = 5;
		int b = 6;
		
		System.out.println("a : " + a);
		System.out.println("b : " + b);
		//비교 연산자는 산술연산자보다 우선순위가 낮기 때문에 우선순위 부여하기
		System.out.println("a > b : " +  (a > b));
		System.out.println("a < b : " +  (a < b));
		System.out.println("a <= b : " +  (a <= b));
		System.out.println("a >= b : " +  (a >= b));
		
		//동등비교
		boolean result = a==b;
		System.out.println("a == b : "+ result);
		System.out.println("a != b : "+ !result);
		
		//산술 연산 + 비교 연산
		//a-b 가 0 보다 작습니까?
		
		int de = a-b;
		System.out.println("a-b가 0 보다 작습니까? : " + (de<0));
		
		//a가 짝수 입니까?
		//b가 홀수 입니까?
		
		int aA = a % 2;
		int bB = b % 2;
		
		System.out.println("a가 짝수 입니까? : " + (aA==0));
		System.out.println("b가 짝수 입니까? : " + (bB==0));
		
		System.out.println("a는 짝수일까 홀수일까? " + ((a%2) == 0 ? "짝수" : "홀수"));
		
	}
}
