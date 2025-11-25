package com.kh.chap02_abstract.run;

import com.kh.chap02_abstract.model.vo.Galaxy;
import com.kh.chap02_abstract.model.vo.GooglePixel;
import com.kh.chap02_abstract.model.vo.Iphone;
import com.kh.chap02_abstract.model.vo.Phone;
import com.kh.chap02_abstract.model.vo.PhoneCamera;

public class AbstractRun {
	
	public static void main(String[]args) {
		
		//Phone phone = new Phone(); 추상 클래스는 객체 생성 불가
		Phone ip = new Iphone();
		Phone gx = new Galaxy();
		
		System.out.println("==추상클래스 사용");
		
		ip.camera();
		gx.camera();
		
		System.out.println("==다운캐스팅");
		//다운캐스팅으로 고유기능 사용 - 매우 불편함
		if(ip instanceof Phone) {
			((Iphone)ip).airDrop();
		}
		
		//다형성 이용예시
		System.out.println("==다형성 이용");
		PhoneCamera pc = new PhoneCamera();
		pc.camera(ip);
		pc.camera(gx);
		
		
		//다형성 - 확장성이 좋음
		GooglePixel gp = new GooglePixel();
		pc.camera(gp);
		gp.camera();
		
		
		
		
	}

}
