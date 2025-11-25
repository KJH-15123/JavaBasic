package com.kh.chap02_abstract.model.vo;

public class Iphone extends Phone {

	@Override
	public void call() {
		super.call();
	}

	@Override
	public void sms() {
		super.sms();
	}

	@Override
	public void camera() {
		System.out.println("아이폰 감성샷");
	}
	
	//아이폰 고유 기능
	public void airDrop() {
		System.out.println("에어드랍");
	}
	

}
