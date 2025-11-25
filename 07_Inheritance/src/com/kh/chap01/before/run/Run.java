package com.kh.chap01.before.run;

import com.kh.chap01.before.model.vo.DeskTop;
import com.kh.chap01.before.model.vo.SmartPhone;
import com.kh.chap01.before.model.vo.Tv;

public class Run {
	
	public static void main(String[]args) {
		
		DeskTop dt = new DeskTop("삼성","dt-99","좋은 데스크탑",1500000,true);
		Tv tv = new Tv("LG","tv-11","얇은 벽결이 티비",3300000,50);
		SmartPhone sp = new SmartPhone("애플","ap-114","아이폰 99",9999999,"KT");
		
		//각 개체 정보 출력해보기	
		System.out.println(dt.information());
		System.out.println(tv.information());
		System.out.println(sp.information());
		
		DeskTop desk = new DeskTop();
		
		System.out.println(desk.information());
	}

}
