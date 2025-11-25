package com.kh.chap05_method.run;

import java.util.Arrays;

import com.kh.chap04_constructor.model.vo.User;
import com.kh.chap05_method.controller.MethodTest;

public class MethodRun {
	
	public static void main(String[]args) {
		
		MethodTest m = new MethodTest();
		
		m.method01();
		
		System.out.println("랜덤 값 : " +m.method02());
		
		m.method03(3,7);
		
		System.out.println("결과값 : " +m.method04(4, 9));
		
		System.out.println(m.method05("밥",7));
		
		System.out.println(m.method06());
		
		User user = m.method06(); //주소값 얕은 복사
		user.info(); //데이터 출력
		
		User user2 = new User("user04","pass05");
		user2.info();
		
		//method7에 user와 int[] 전달해보기
		int[] arr = {10,50,99,33};
		User u = new User("user01","pass01","김유저",20,'남');
				
		m.method07(u, arr);
	}
	
	
	


}
