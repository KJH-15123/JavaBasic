package com.kh.chap03_interface.model.vo;

public class Cat implements Animal {

	@Override
	public void speak() {
		System.out.println("야옹");
	}

	@Override
	public void run() {
		System.out.println("캣휠 달리기");
	}

	@Override
	public void eat() {
		System.out.println("츄르 먹기");
	}

}
