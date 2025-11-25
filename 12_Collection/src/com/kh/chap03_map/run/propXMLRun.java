package com.kh.chap03_map.run;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class propXMLRun {

	public static void main(String[] args) {

		/*
		 * .properties 파일형태 말고 .xml파일 형태로 내보내고 읽어보기 XML 파일 형태란 XML(entensible markup
		 * language) 형태 데이터를 구조화하여 저장하고 전송하기 위한 마크업 언어
		 */

		Properties prop = new Properties();

		prop.setProperty("hello", "world");
		prop.setProperty("안녕", "하세요");
		prop.setProperty("hi", "bye");

		/*
		 * xml파일 형태로 출력하는 메서드는 store가 아닌 storeToXML() 메소드를 이용한다.
		 */

		try {
			prop.storeToXML(new FileOutputStream("prop.xml"), "xml 테스트");
			
			//xml파일을 읽어오는 작업 메서드
			//loadFromXML
			
			Properties input = new Properties();
			input.load(new FileInputStream("prop.xml"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}


		
	}

}
