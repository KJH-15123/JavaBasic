package com.kh.exception.run;

import java.io.IOException;

import com.kh.exception.controller.A_UncheckedException;

public class Run {

	public static void main(String[] args) {

		A_UncheckedException a = new A_UncheckedException();

		//a.method01();
		
//		try {
//			//a.method09();
//			a.method11();
//		} catch(NegativeArraySizeException e) {
//			System.out.println("배열 크기가 음수임");
//		} catch (Exception e) {
//			System.out.println("예외 처리");
//		}
		
		
		//a.method13();
		//main메서드에서도 throw를 할 수 있지만
		//jvm이 처리하도록 위임하는 것이기 때문에 (처리되지 않고 문제가 발생할 가능성이 있다.)
		
		try {
			a.method13();
		} catch(IOException e) {
			e.printStackTrace();
			System.out.println("checkedException처리하기");
		}
	}
}
