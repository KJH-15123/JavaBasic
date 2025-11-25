package com.kh.chap01.Poly.model.vo;

public class Dog extends Animal {

	@Override
	public void sound() {
		System.out.println("멍멍");
	}
	
	public void picnic() {
		System.out.println("산책하기");
	}
}
