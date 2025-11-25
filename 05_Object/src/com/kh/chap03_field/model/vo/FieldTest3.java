package com.kh.chap03_field.model.vo;


//클래스(static)변수와 상수 필드(final)
public class FieldTest3 {
	
	public final String STR = "상수";
	
	public static final int NUM = 10;
	
	public static String sta = "static변수";
	
	public static void test() {
		System.out.println("static 메소드 호출");
	}
}
