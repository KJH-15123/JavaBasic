package com.kh.chap03_interface.model.vo;


//Animal과 Bird를 모두 상속받는 클래스
public class Eagle extends Bird implements Ground,Animal{

	@Override
	public void speak() {
		System.out.println("삐익-");
	}@Override
	public void eat() {
		System.out.println("생고기 먹기");
	}
	
	//Ground 인터페이스에 있는 메서드
	@Override
	public void lungBreath() {
		System.out.println("공중에서 숨쉬기");
	}
}
