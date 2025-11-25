package com.kh.chap05_method.controller;

import java.util.Arrays;

import com.kh.chap04_constructor.model.vo.User;

import com.kh.chap04_constructor.model.vo.User;

public class MethodTest {
	
	//매개변수와 반환값없음
	public void method01() {
		
		System.out.println("매개변수와 반환값이 없는 메소드");
		int sum = 0;
		for (int i = 0; i < 10; i++) {
			sum+=i;
		}
		
		System.out.println("결과값 : "+sum);
		return;
	}

	//매개변수 없고 반환값은 있음
	public int method02() {
		System.out.println("매개변수는 없고 반환값은 있는 메소드 입니다.");
		
		int ranNum =(int)(Math.random()*100)+1;
				
		return ranNum;
	}
	
	//매개변수 있고 반환형 없음
	
	public void method03(int num1, int num2) {
		System.out.println("매개변수는 있고 반환형은 없는 메서드 입니다.");
		
		System.out.println(num1+ " X " +num2 + " = " + (num1 * num2));
		
	}
	
	//매개변수 있고 반환형 있음
	
	public int method04(int num1, int num2) {
		
		System.out.println("매개변수도 있고 반환값도 있는 메서드 입니다.");
		
		int result = num1*num2;
		
		return result;
	}
	
	//문자, 숫자를 매개변수로 전달하는 메서드
	
	public String method05(String word,int num) {
		
		String result = "";
		
		for (int i = 0; i < num; i++) {
			result += word;
		}
		return result;
	}
	
	//클래스 자료형 반환
	
	public User method06() {
		User user = new User("user01","pass01");
		
		
		return user;
	}
	
	
	//매개변수로 클래스 자료형(참조형 전달 받기)
	public void method07(User user,int[]arr) {
		
		User u = user;
		int[] ar = arr;
		
		u.info(); //객체 정보 출력 메소드 호출
		
		System.out.println(Arrays.toString(ar)); //정수 배열 내부값 출력
	}
}
