package com.kh.practice.chap03.member;

import com.kh.practice.chap03.inter.CellPhone;
import com.kh.practice.chap03.inter.TouchDisplay;

public abstract class SmartPhone implements CellPhone, TouchDisplay {

	private String maker;

	public SmartPhone() {

	}

	public abstract String printinformation();

	@Override
	public String touch() {
		return "정전식";
	}

	@Override
	public String makeCall() {
		return "번호를 누르고 통화버튼을 누름";
	}

	@Override
	public String takeCall() {
		return "전화 받기 버튼을 누름";
	}

	@Override
	public String picture() {
		return "기본 카메라";
	}

	@Override
	public String charge() {
		return "고속 충전, 고속 무선 충전";
	}

	public String getMaker() {
		return maker;
	}

	public void setMaker(String maker) {
		this.maker = maker;
	}

}
