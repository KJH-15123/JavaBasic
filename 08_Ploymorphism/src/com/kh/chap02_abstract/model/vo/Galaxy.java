package com.kh.chap02_abstract.model.vo;

public class Galaxy extends Phone {

	@Override
	public void call() {
		// TODO Auto-generated method stub
	}

	@Override
	public void sms() {
		// TODO Auto-generated method stub
		super.sms();
	}

	@Override
	public void camera() {
		System.out.println("갤럭시 100배 광학줌");
	}

	//갤럭시 고유 기능
	public void samsungPay() {
		System.out.println("삼성페이");
	}
}
