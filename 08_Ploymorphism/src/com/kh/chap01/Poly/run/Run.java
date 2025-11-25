package com.kh.chap01.Poly.run;

import com.kh.chap01.Poly.model.vo.Galaxy;
import com.kh.chap01.Poly.model.vo.Iphone;
import com.kh.chap01.Poly.model.vo.Phone;

public class Run {
	
	public static void main(String[]args) {
		
		
		System.out.println("== 업 캐스팅 하지 않는 버전 ==");
		Iphone ip = new Iphone();
		Galaxy gx = new Galaxy();
		
		//자식클래스에 기능이 존재하지 않지만, 부모 클래스에서 기능을 받아서 사용
		System.out.println("부모 클래스에 기능 받아서 사용");
		System.out.println("====== 아이폰 ======");
		ip.call(); 
		ip.sms();
		ip.camera();
		ip.siri();
		
		System.out.println("====== 갤럭시 ======");
		gx.call();
		gx.sms();
		gx.camera();
		gx.samsungPay();
		
		//부모 타입의 객체이기 때문에 자식 클래스에만 있는 기능은 사용하지 못함
		System.out.println("== 업 캐스팅을 사용한 버전 ==");
		System.out.println("====== 아이폰 ======");
		Phone ipUp = new Iphone();
		ipUp.call();
		ipUp.sms();
		ipUp.camera();
		//ipUp.siri();
		
		System.out.println("====== 갤럭시 ======");
		Phone gxUp = new Galaxy();
		gxUp.call();
		gxUp.sms();
		gxUp.camera();
		//gxUp.samsungPay();
		
		
		//자식클래스에 있는 기능을 사용하기 위해 다운캐스팅 하기
		
		System.out.println("=== 다운 캐스팅 해서 실행 ==");
		((Iphone)ipUp).siri();
		((Galaxy)gxUp).samsungPay();
		
		// 업캐스팅된 부모 클래스 참조변수로 잘못된 자식 객체 참조
		
		//System.out.println("=== 잘못 된 다운 캐스팅 ==");
		//((Galaxy)ipUp).samsungPay(); //오류 난다.
		
		
		System.out.println("=== instanceof 연산자 사용 ===");
		System.out.println("ipUp 참조변수에 담긴 클래스 자료형은 Galaxy인가요?");
		System.out.println(ipUp instanceof Galaxy);
		System.out.println("ipUp 참조변수에 담긴 클래스 자료형은 Iphone인가요?");
		System.out.println(ipUp instanceof Iphone);
		
	}

}
