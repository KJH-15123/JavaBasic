package com.kh.chap03_interface.model.vo;

//인터페이스 상속 받기
public class Dog implements Animal {

	@Override
	public void eat() {
		System.out.println("개껌 먹기");
	}

	@Override
	public void run() {
		System.out.println("");
	}

	@Override
	public void speak() {
		System.out.println("멍멍");
	}

}
