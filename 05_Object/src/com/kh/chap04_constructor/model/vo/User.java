package com.kh.chap04_constructor.model.vo;

import java.util.Scanner;

public class User {
	private String userId;
	private String userPwd;
	private String userName;
	private int age;
	private char gender;
	
	public User() {
		System.out.println("기본 생성자 호출!");
		
	}
	
	public User(String userId,String userPwd
				,String userName,int age,char gender){
		this.userId = userId;
		this.userPwd = userPwd;
		this.userName = userName;
		this.age = age;
		this.gender = gender;
	}
	
	public User(String userId,String userPwd, String userName) {
		
		System.out.println(userName +"님의 객체가 생성되었습니다.");
		
		this.userId = userId;
		this.userPwd = userPwd;
		this.userName = userName;
		
	}
	
	public User(String userId,String userPwd, int age, char gender) {
		this(userId,userPwd);
		this.age = age;
		this.gender = gender;
		
	}
	
	public User(String userId,String userPwd) {
		this.userId = userId;
		this.userPwd = userPwd;
		
	}
	
	public void setAge(Scanner sc) {
		
		System.out.println("나이 입력 : ");
		this.age = sc.nextInt();
		sc.nextLine();
	}
	
	public void setGender(Scanner sc) {
		
		
		System.out.println("성별 입력 : ");
		this.gender = sc.next().charAt(0);
	}
	
	public void info() {
		
		System.out.println(userId+" "+userPwd+" "+userName+" "+age+" "+gender);
	}

	
}
