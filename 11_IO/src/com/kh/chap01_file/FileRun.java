package com.kh.chap01_file;

import java.io.File;
import java.io.IOException;

public class FileRun {

	public static void main(String[]args) {
		
		/*
		 * 프로그램상의 데이터를 외부매체(모니터,파일)등으로 출력하거나
		 * 입력장치 (키보드,마우스,파일)등등으로 입력받는 과정
		 * IO(Input/Output)입출력
		 * 
		 * IO를 진행하려면 프로그램과 연결 통로를 만들어야한다.
		 * 이때 연결 통로를 Stream이라고 한다.
		 * 
		 * 스트림의 특징
		 * - 단방향 : 입력이면 입력, 출력이면 출력, 각 스트림이 따로 존재한다.
		 * 			따라서 입력과 출력을 하고싶다면 입력 스트림, 출력스트림을 따로 생성해야 한다.
		 * - FIFO : 먼저 전달한 값이 먼저 나오게 되는 형태(First In First Out)
		 * 
		 * 스트림의 구분
		 * - 통로 사이즈
		 * 바이트 스트림 : 1byte 짜리 데이터가 이동할 수 있는 통로
		 * - 입력 : XXXInputStream
		 * - 출력 : XXXOutputStream
		 * 
		 * 문자 스트림 : 2byte 짜리 문자가 이동할 수 있는 통로
		 * - 입력 : XXXReader
		 * - 출력 : XXXWriter
		 * 
		 * 외부 매체와의 직접적인 연결 여부
		 * - 기반스트림 : 외부매체와 직접적으로 연결되는 통로
		 * - 보조스트림 : 기반스트림을 보조해주는 성능 보완용 스트림
		 * * 보조스트림은 단독 생성 불가능(기반 스트림이 있어야 한다)
		 * - 속도 향상, 자료형 변환,객체 단위 입출력 등등...
		 * */
		
		//간단하게 File 객체를 생성하여 파일 만들어보기
		//File클래스 : java.io 패키지
		//별도의 경로를 입력하지 않고 파일명만 작성할 경우 파일이 해당 프로젝트 내부에 생성된다.
		
		try {
			
			
			//폴더 생성해보기
			File dir = new File("C:\\kh");
			dir.mkdir(); //폴더 생성 구문

			File file = new File("test.txt");
			// 파일 생성 구문 createNewFile();
			//file.createNewFile();
			
			//경로를 지정해서 생성해보기
			file = new File("C:\\kh\\test.txt");
			file.createNewFile();
			
			//파일 객체 메서드 사용해보기
			System.out.println("file객체가 파일인가요? : " + file.isFile());
			System.out.println("dir객체가 파일인가요? : "+ dir.isFile());
			System.out.println("파일명 : "+ file.getName());
			System.out.println("상위 폴더 : "+ file.getParent());
			System.out.println("파일 크기 : "+ file.length());
			System.out.println("절대 경로 : "+ file.getAbsolutePath());
			
			
		} catch(IOException e) {
			e.printStackTrace();
			System.out.println("예외발생");
		}
		}
	
	public void fileCopy() {
		//파일을 복사하기 위해 입출력 스트림을 각각 준비한다.
		//입력스트림으로 읽어온 데이터를 출력스트림으로 출력하면 복사라고 볼 수 있다.
		//b_char.txt파일을 읽어서 b_copy.txt 파일로 출력해보기
	}
}
