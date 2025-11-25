package com.kh.exception.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class B_checkedException {
	/*
	 * checkedException 문법적으로 반드시 예외처리를 해야하는 예외들 주로 외부와의 입출력간 예상할 수 없는 곳에서 발생할 수 있는
	 * 예외를 처리한다.
	 */

	public void method01() {
		System.out.println("문자열 입력 : ");
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		// 예외 처리 방법1. try catch

		String str = "";

		// checkedException은 예외처리가 되어야만 사용 가능
		try {
			str = br.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}

		System.out.println(str);

	}
	
	public void method02() throws IOException {
		
		
		//발생한 예외를 throw로 처리 후
		//run에서 try catch 처리하기
		File file = new File("text.txt");
		file.createNewFile();
	}
}
