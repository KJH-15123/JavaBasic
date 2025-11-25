package com.hw4.model.vo;

public class Member {
	
	private String name;
	private int money;
	private char gender;
	private int metabolism;


	public Member() {
		
	}
	
	public Member(String name,int money, char gender) {
		this.name = name;
		this.money = money;
		this.gender = gender;
	    if (gender == 'M' || gender == 'm') {
	        this.metabolism = 1800;
	    } else if (gender == 'F' || gender == 'f') {
	        this.metabolism = 1500; // 여성 기본값 예시
	    } else {
	        this.metabolism = 1600; // 기본값
	    }
	
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public int getMetabolism() {
		return metabolism;
	}

	public void setMetabolism(int metabolism) {
		this.metabolism = metabolism;
	}
	

}
