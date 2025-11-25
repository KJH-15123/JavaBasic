package com.kh.practice.chap03.member;

public class GalaxyNote9 extends SmartPhone implements NotePen  {
	
	public GalaxyNote9() {
		super.setMaker("삼성");
		
	}
	@Override
	public String makeCall() {
		
		return super.makeCall();
	}
	@Override
	public String takeCall() {
		
		return super.takeCall();
	}
	@Override
	public String picture() {
		
		return "1300만 듀얼 카메라";
	}
	@Override
	public String charge() {
		
		return super.charge();
	}
	@Override
	public String touch() {
		
		return super.touch()+", 와콤펜 지원";
	}

	@Override
	public String printinformation() {
		String result = "갤럭시 노트는9는"+super.getMaker()+"에서 만들어졌고 제원은 다음과 같다."
				+"\n"+makeCall() +"\n"+ takeCall()+"\n"+picture()
				+"\n"+charge()+"\n"+touch()+"\n"+"블루투스 펜 탑제 여부 : " + bluetoothPen();
		
		return result;
	}

	

	@Override
	public boolean bluetoothPen() {
		// TODO Auto-generated method stub
		return true;
	}

}
