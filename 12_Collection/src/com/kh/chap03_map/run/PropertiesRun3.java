package com.kh.chap03_map.run;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;

public class PropertiesRun3 {

	public static void main(String[] args) {

		// Properties 객체를 만들어 key + value 데이터를
		// 5세트 넣어준 뒤
		// prop.properties 라는 파일명으로 내보내기
		// 이때 문자 기반 스트림을 이용해 볼 것
		// 출력 이후 입력작업도 문자 기반 스트림을 이용하여
		// 입력데이터용 Properties 객체를 만들어 데이터 읽어와서 모두 출력

		Properties ppt = new Properties();
		ppt.setProperty("바나나", "노란색");
		ppt.setProperty("딸기", "빨간색");
		ppt.setProperty("오렌지", "주황색");
		ppt.setProperty("수박", "빨간색");
		ppt.setProperty("키위", "초록색");

		try (FileWriter fw = new FileWriter("prop.properties"); FileReader fr = new FileReader("prop.properties")) {
			
			Properties input = new Properties();

			ppt.store(fw, "prop.properties"); // 출력
			input.load(fr); // 입력

			Set<Entry<Object,Object>> set = input.entrySet();
			
			for(Entry<Object,Object> e : set) {
				System.out.print("키:"+ e.getKey()+" /");
				System.out.println(" 값:"+ e.getValue());
			}


		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
