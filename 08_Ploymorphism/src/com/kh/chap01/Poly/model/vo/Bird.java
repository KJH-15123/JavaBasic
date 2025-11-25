package com.kh.chap01.Poly.model.vo;

public class Bird extends Animal  {
	
	@Override
	public void sound() {
		System.out.println("짹짹");
	}
	
	public void fly() {
		System.out.println("날기");
	}


}
