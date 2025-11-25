package com.kh.chap05_method.controller;

public class OverloadingTest {
	
	public void test() {
		//메소드 오버로딩이 적용된 사례
		System.out.println("문자열");
		System.out.println(10);
		System.out.println(10.1);
	}
	
	public void test(int a) {
		System.out.println("int 매개변수 하나");
	}
	//다른 자료형
	public void test(String a) {
		System.out.println("String 매개변수 하나");
	}
	//자료형 갯수가 다름	
	public void test(int a, String b) {
		System.out.println("int 하나 String 하나");
	}
	//자료형의 순서 다름
	public void test(String a, int b) {
		System.out.println("String 하나 int 하나");
	}

	//매개변수의 개수와 유형,순서가 위와 동일함
//	public void test(String str, int num) {
//		System.out.println("");
//	}


}
