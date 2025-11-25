package com.kh.chap03_map.run;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesRun2 {

	public static void main(String[]args) {
		
		
		//Properties 객체에 담긴 데이터를 파일로 출력 및 입력 처리해보기
		//IO
		
		
		
		Properties output = new Properties();
		
		output.setProperty("List", "ArrayList");
		output.setProperty("Set", "HashSet");
		output.setProperty("Map", "HashMap");
		
		//System.out.println(output);
		
		
		//파일 출력 메서드
		//store()
		try {
			//파일 출력
			output.store(new FileOutputStream(
					"test.properties"), "Properties Test");
			//파일 입력
		Properties input = new Properties();
		
		input.load(new FileInputStream("test.properties"));
		
		System.out.println(input);
		
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}
}
