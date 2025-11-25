package com.kh.chap03_interface.model.vo;

//인터페이스
public interface Animal {

	public static final String STR = "상수필드";

	// 묵시적으로 public static가 적용된다.(기본 규칙)
	String TEXT = "묵시적으로 상수 필드";

	public abstract void speak();

	// 묵시적으로 public abstract가 적용된다.(기본 규칙)
	void run();

	void eat();

	// default 메서드 (jdk 8 버전 이후에 추가된 기능)

	default void test() {
		System.out.println("인터페이스에 있는 기본 메서드");
	}

}
