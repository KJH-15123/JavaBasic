package com.kh.chap02.encapsulation.model.vo;

import java.util.Scanner;

public class Student {
	private String name;
	private int age;
	private char gender;

	
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}
	
	public void info() {
		System.out.printf("%s의 나이는 %d이고 %s학생 입니다.%n",name,age,gender);
	}
	
	public String info2() {
		String info2 = String.format("%s의 나이는 %d이고 %s학생 입니다.%n",name,age,gender);
		return info2;
	}


	public void input() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("이름을 입력하세요");
		name = sc.next();
		
		System.out.println("나이를 입력하세요");
		age = sc.nextInt();
		
		System.out.println("성별을 입력하세요");
		gender = sc.next().charAt(0);
		
		//sc.close();
	}
}
