package com.kh.chap05_object.model.vo;

import java.io.Serializable;

/*
 * 클래스에 직렬화 처리하기
 * 직렬화가 되어있지 않은 객체는 객체 데이터를 파일에 출력시 오류가 발생한다.
 * 직렬화를 위한 interface인 Serializable 인터페이스를 구형해야한다.
 * 해당 인터페이스엔 별도의 추상메서드가 존재하지 않고 직렬화를 위한 격할로써 사용되기 때문에
 * 구현할 메서드가 없고 식별용 고유번호만을 권장한다.
 * */

public class Phone implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3951523069541913897L;
	private String name;
	private int price;
	private String brand;

	public Phone(String name, int price, String brand) {
		super();
		this.name = name;
		this.price = price;
		this.brand = brand;
	}

	@Override
	public String toString() {
		return "Phone [name=" + name + ", price=" + price + ", brand=" + brand + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

}
