package com.kh.chap01.after.run;

import com.kh.chap01.after.model.vo.DeskTop;
import com.kh.chap01.after.model.vo.SmartPhone;
import com.kh.chap01.before.model.vo.Tv;

public class Run {
	
	public static void main(String[]args) {
		
		System.out.println("실행");
		
		DeskTop dt = new DeskTop();
		dt.setBrand("삼성");
		dt.setpCode("dt-99");
		dt.setpName("좋은 데스크탑");
		dt.setPrice(1500000);
		dt.setAllInOne(false);
		
		//매개변수 생성자를 이용해 처리하려면?
		//부모 클래스 생성자를 자식 클래스에서 사용하려면
		//super를 통해 생성자를 호출해 불러넣어야 한다.
		
		DeskTop dt2 = new DeskTop("삼성","dt-99","좋은 데스크탑",150000,false);
		System.out.println(dt2.information());
		
		SmartPhone sp = new SmartPhone();
		System.out.println(sp.information());
		
		Tv tv = new Tv();
		System.out.println(tv.information());
		
	}

}
