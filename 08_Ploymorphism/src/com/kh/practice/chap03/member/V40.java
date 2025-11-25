package com.kh.practice.chap03.member;

public class V40 extends SmartPhone implements NotePen {

	
	public V40() {
		super.setMaker("LG");
		
	}
	
	@Override
	public String makeCall() {
		// TODO Auto-generated method stub
		return super.makeCall();
	}
	@Override
	public String takeCall() {
		// TODO Auto-generated method stub
		return super.takeCall();
	}
	@Override
	public String picture() {
		// TODO Auto-generated method stub
		return "1200,1600만 화소 트리플 카메라";
	}
	@Override
	public String charge() {
		// TODO Auto-generated method stub
		return super.charge();
	}
	@Override
	public String touch() {
		// TODO Auto-generated method stub
		return super.touch();
	}

	@Override
	public boolean bluetoothPen() {
		// TODO Auto-generated method stub
		return false;
	}
	
	@Override
	public String printinformation() {
		// TODO Auto-generated method stub
		String result = "V40은"+super.getMaker()+"에서 만들어졌고 제원은 다음과 같다." 
				+"\n"+makeCall() +"\n"+ takeCall()+"\n"+picture()
				+"\n"+charge()+"\n"+touch()+"\n"+"블루투스 펜 탑제 여부 : " + bluetoothPen();
		
		return result;
	}
	
	


}
