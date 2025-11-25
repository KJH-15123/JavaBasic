package com.kh.chap02.hw.model.vo;

public class Cat extends Animal {

	private String location;
	private String color;

	public Cat() {

	}

	public Cat(String name, String kinds, String location, String color) {
		super(name,kinds);
		this.location = location;
		this.color = color;
	}

	@Override
	public void speak() {
		System.out.println(super.toString()+location+"에 서식하며, 색상은 "+color +"입니다.");

	}
	
	//고유 기능
	public void catWhell() {
		System.out.println("캣 휠 돌리기");
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	
	

}
