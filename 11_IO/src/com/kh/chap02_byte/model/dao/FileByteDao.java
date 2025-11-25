package com.kh.chap02_byte.model.dao;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

//DAO (Data Access Object)
//데이터가 보관되어있는 저장소와 직접 접근하여 데이터를 입출력하는 메서드를 정의하는 클래스
public class FileByteDao {

	// 바이트 스트림을 알아보자
	public void fileSave() {
		// 파일 출력 : 프로그램 내의 데이터를 파일로 출력하는 작업
		// 파일로 데이터를 1byte씩 출력해주는 스트림

		// FileOutputStream

		// finally구문에서 자원반납을 하기 위해 지역번수 밖에서 선언하기
		FileOutputStream fos = null;

		try {
			// 만약 경로에 해당 파일이 없으면 생성시켜 연결한다.
			fos = new FileOutputStream("a_byte.txt");
			// 연결통로를 통해서 데이터 전달해보기
			// 1byte크기 만큼 전달되기 때문에 해당 데이터 알맞게 전달하기

			fos.write(65); // 1바이트 크기이기 때문에 127까지의 데이터 전달가능
			fos.write(90);
			fos.write(77);
			fos.write('밥'); // 한글은 문자이기 때문에 1byte 단위로 출력하면 깨져서 출력됨
			// 만약 문자를 출력하고 싶다면 Writer 스트림을 이용해야한다.

			fos.flush(); // 잔여 데이터 전부 출력

			// 만약 위쪽에서 예외가 발생하면 close가 실행되지 않고 catch구문으로 이동되기때문에
			// 자원 반납은 꼭 실행되어야 하는 구문 처리인 finally영역에서 작성한다.
			// fos.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

			// finally 안에서도 예외처리가 필요한 구문이 생기면 예외처리 해주기
			// 나중에 try resourse구문으로 해결할 수도 있다.
			try {
				fos.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	// 입력 : 파일로부터 데이터를 불러오겠다.
	// 프로그램 <-- 외부 매체
	public void fileRead() {

		// 파일 입력 스트림
		// try블럭 전에 선언하여 finally영역에서 자원반납 가능하도록 처리(지역변수 개념)
		FileInputStream fis = null;

		try {
			// 존재하는 파일과 연결되어야 한다.
			fis = new FileInputStream("a_byte.txt");
			
//			//연결된 입력 스트림으로 데이터 읽어오기
//			//메서드 : read(); (1byte씩 읽어온다)
//			System.out.println(fis.read());
//			System.out.println(fis.read());
//			System.out.println(fis.read());
//			System.out.println(fis.read());
//			//더 이상 읽을 데이터가 없다면 -1을 반환한다.
//			System.out.println(fis.read());
//			System.out.println(fis.read());
			
//			//반복문을 이용해 더 이상 데이터가 없을 때까지 읽어오기 - 실패 케이스
//			while(fis.read() != -1){
//				System.out.println(fis.read());
//			}
			/*
			 * fis.read()메서드를 사용하면 1바이트를 읽어오기 때문에
			 * 조건식에서 한번 읽어와 비교되고 출력문에선 다음 데이터가 읽혀저
			 * 모든 데이터를 출력하여 확인 할 수 없게 된다.
			 * 때문에 따로 변수 처리하여 데이터를 모두 출력할 수 있도록 작성해야한다.
			 * */
			
			//반복문을 이용해 더 이상 데이터가 없을 때까지 읽어오기 - 실패 케이스
//			while(true){
//				int value = fis.read();
//				if(value == -1) {
//					break;
//				}else {
//				System.out.println((char)value); //char로 형변환
//				}
//			}
			
			//반복문을 이용해 데이터 읽어오기 - 간소화
			int value = 0;
			while((value=fis.read()) != -1) {
				System.out.println(value);
			}
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace(); //
		} catch (IOException e) {
			e.printStackTrace(); //
		} finally { //필수 작업
			try {
				fis.close(); //자원 반납
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

}
