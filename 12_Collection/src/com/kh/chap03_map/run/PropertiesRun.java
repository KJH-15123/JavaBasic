package com.kh.chap03_map.run;

import java.util.Properties;

import com.kh.chap03_map.model.vo.Snack;

public class PropertiesRun {

	public static void main(String[] args) {

		/*
		 * Properties : map 계열로 key+value 형태로 값을 저장한다.
		 * Map과 다른 점이 있다면 key,value 모두 String으로 다루게 되고
		 * 파일 입출력을 위한 형태이다.
		 * 추후 jdbc나 springboot 설정파일에서 보게 될 것
		 * */
		
		Properties prop = new Properties();
//		prop.put("문자열키","문자열값");
//		prop.put(10, "숫자 10");
//		prop.put("키", new Snack("꿀",555));
//		
//		System.out.println(prop);
		
		//map계열이기 때문에 제네릭 타입을 지정하지 않고 여러 데이터 타입을 넣을 수 있음
		//단 Properties는 파일 입출력을 위한 객체이기 때문에
		//String,String 형태로 제네릭을 이용 할 수 있는 메서드인
		//setProperty,getProperty메서드가 존재한다.

		prop.setProperty("List", "ArratList");
		prop.setProperty("set", "HashSet");
		prop.setProperty("Map", "Properties");
		prop.setProperty("Map", "Properties");//동일 키값은 덮어쓰기
		
		System.out.println(prop);
		
		
		//키값 제시시 해당 value 반환
		System.out.println(prop.getProperty("List"));
		System.out.println(prop.getProperty("set"));
		System.out.println(prop.getProperty("Map"));
		System.out.println(prop.getProperty("없는키값"));//null
		
		
		
		
	}

}
