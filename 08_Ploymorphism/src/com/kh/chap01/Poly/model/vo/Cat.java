package com.kh.chap01.Poly.model.vo;

public class Cat extends Animal  {
	
	@Override
	public void sound() {
		System.out.println("야옹");
	}
	
	public void punch() {
		System.out.println("고양이 펀치");
	}

}
