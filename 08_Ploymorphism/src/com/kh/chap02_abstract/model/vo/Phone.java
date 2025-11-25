package com.kh.chap02_abstract.model.vo;

public abstract class Phone {

	
	public void call() {
		System.out.println("전화 기능");
	}
	
	public void sms() {
		System.out.println("문자 기능");
		
	}
	
	public abstract void camera();
}
