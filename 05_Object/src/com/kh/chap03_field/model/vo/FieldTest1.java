package com.kh.chap03_field.model.vo;

public class FieldTest1 {
	
	private int global; //전역 변수
	
	public void test(int num) { //지역 변수 - 자세하게는 매개변수
		
		int local = 0;; //지역 변수
		System.out.println(global);
		System.out.println(num);
		System.out.println(local);
	}

}
