package com.kh.chap03_char.model.dao;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileCharDao {

	// 문자를 입출력하기 위한 스트림들 이용해보기

	// 프로그램 -> 파일

	public void fileSave() {
		// 출력
		// FileWriter : 파일로 데이터를 2byte 단위로 출력하는 스트림(문자기반)

		FileWriter fw = null; // 자원 반납을 위해 미리 선언

		try {
			//출력할 파일명 작성 후 객체 생성
			fw = new FileWriter("b_char.txt");
			fw.write("문자열 출력해보기");
			fw.write(90);
			fw.write(new char[]{'a','b','c'});
			//아래 방법과 같은 의미
//			char[] arr = new char[]{'a','b','c'};
//			fw.write(arr);
			
		} catch (IOException e) {
			
			e.printStackTrace();
		} finally {
			try {
				fw.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	//파일 -> 프로그램
	public void fileRead() {
		//FileReader : 파일로부터 데이터를 2byte 단위로 입력받는 문자기반 스트림
		
		//자원 반납을 위해 try구문 위에 선언하기
		FileReader fr = null;
		
		try {
			//존재하는 파일명 작성
			fr = new FileReader("b_char.txt");
			
			
			//더 이상 읽을 데이터가 없다면 -1을 반환(파일의 끝 EOF)
			//반복문 이용해서 모든 데이터 읽어오기
			int value = 0;
			
			while((value=fr.read())!=-1) {
				System.out.println(value);
			}
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fr.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
	
	//파일 복사히보개
	public void fileCopy() {
		//파일을 복사하기 위해 입출력 스트림을 준비
		//입력 스트림으로 읽어온 데이터를 출력스트림으로 출력하면 복사
		//b_char.txt파일을 읽어 b_copy.txt 파일로 출력
		
		FileReader fr = null;
		FileWriter fw = null;
		
		try {
			fr = new FileReader("b_char.txt");
			fw = new FileWriter("b_copy.txt");
			
			//원본 파일에 있는 데이터 읽어와서 출력 스트림으로 내보내기
			int value = 0;
			while((value=fr.read())!=-1) {
				//읽어온 데이터를 출력 스트림으로 내보내기
				fw.write(value);
			}
			fw.flush(); //남은 데이터 내보내기

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {

			try {
				fr.close();
				fw.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}


}
