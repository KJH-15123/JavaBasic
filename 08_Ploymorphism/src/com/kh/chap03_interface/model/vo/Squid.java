package com.kh.chap03_interface.model.vo;

public class Squid implements Sea,Animal {

	@Override
	public void speak() {
		System.out.println("오징어 소리");
	}

	@Override
	public void run() {
		System.out.println("오징어 헤엄치기");
	}

	@Override
	public void eat() {
		System.out.println("오징어 식사");
	}

	@Override
	public void gillRespiration() {
		System.out.println("아가미 호흡");
	}



	

}
