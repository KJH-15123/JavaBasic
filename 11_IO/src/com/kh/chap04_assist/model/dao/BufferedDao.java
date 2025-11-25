package com.kh.chap04_assist.model.dao;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedDao {
	// 버퍼보조스트림을 이용하여 기반스트림을 향상된 성능으로 사용해보기

	/*
	 * BufferedReader / BufferWriter 버퍼 공간을 제공하여 데이터를 모아서 입출력 진행 속도 향상의 목적을 두고 있는 보조
	 * 스트림 보조 스트림은 단독으로 생성될 수 없기 때문에 항상 기반스트림이 있어야한다. [표현법] 보조스트림클래스명 참조변수명 = new
	 * 보조스트림클래스(기반스트림 객체);
	 * 
	 */

	public void fileSave() {

		// 보조스트림은 단독 생성 불가
		// 기반 스트림 필수!

		FileWriter fw = null; // 기반 스트림
		BufferedWriter bw = null; // 보조 스트림

		try {
			fw = new FileWriter("c_buffered.txt");

			// 보조스트림 생성자에 기반스트림 객체 넣어주기
			bw = new BufferedWriter(fw);

			// 보조 스트림을 이용하여 파일에 데이터 출력해보기

			bw.write("보조스트림으로 출력하기");
			bw.newLine();// 개행 메서드
			bw.write("보조스트림은 기반스트림 객체가 있어야 생성 가능합니다.");

		} catch (IOException e) {
			e.printStackTrace();
		} finally {

			try {
				// 보조스트림 자원반납(내부적으로 기반스트림까지 반납)
				bw.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	// 입력

	public void fileRead() {
		// 버퍼 보조 스트림을 이용하여 데이터 읽어오기
		// 스트림 선언

		FileReader fr = null;
		BufferedReader br = null;

		try {
			// 기반스트림 객체 생성
			fr = new FileReader("c_buffered.txt");
			// 기반스트림 객체를 보조스트름 생성자에 넣어 ㅂ조스트림 객체 생성
			br = new BufferedReader(fr);

			// 기반스트림에서는 fr.read()메서드로 데이터를 읽었다면
			// 버퍼보조스트림에선 br.readLine() 메서드가 제공되어
			// 한줄읽기를 수행할 수 있다.
			// br.readLine() : String반환;

			while (true) {

				String s = br.readLine();
				if (s != null) {
					System.out.println(s);
				}
			}

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				br.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		// 보조스트림을 이용하여 바이트기반 스트림 성능 향상시켜보기
		// c:kh 위치에 넣은 사진 또는 원하는 파일을
		// 해당 프로젝트로 복사시켜보기
	}

	public void fileCopy() {
		// 사용할 보조스트림
		BufferedInputStream bis = null;
		BufferedOutputStream bos = null;
		// 복사 파일명은 자유롭게
		FileInputStream fis = null;
		FileOutputStream fos = null;

		try {
			fos = new FileOutputStream("강아지 사진 복사.webp");
			bos = new BufferedOutputStream(fos);

			fis = new FileInputStream("강아지 사진.webp");
			bis = new BufferedInputStream(fis);

			int value = 0;
			while ((value = bis.read()) != -1) {
				bos.write(value);
			}
			bos.flush();
		} catch (

		IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				bis.close();
				bos.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

	// 자원 반납을 try catch구문으로 처리하는 방법
	// try resource

	public void tryResource() {

		/*
		 * try~ with resource 구문 jdk 7 이상부터 사용 가능 [표현법] try(스트림 객체 생성){ 예외발생 가능 구문
		 * }catch(예외클래스명 변수명){ 예외발생시 실행할 구문 }
		 * 
		 * try() 구문안에 사용할 스트림객체(자원)을 넣으면 구문이 종료될때 자원반납 처리가 자동으로 이루어진다. 자원이 여러개일땐 ;를 이용하여
		 * 구분지어준다.
		 * 
		 */

		// 보조스트림 안에 기반 스트림 객체 생성구문을 넣어서 한번에 처리하기
		try (BufferedInputStream bis
				= new BufferedInputStream(new FileInputStream("강아지 사진 복사.webp"));
				BufferedOutputStream bos
				= new BufferedOutputStream(new FileOutputStream("강아지 사진 복사2.webp"))) {
			int value = 0;
			while ((value = bis.read()) != -1) {
				bos.write(value);
			}
			bos.flush();
		} catch(IOException e){
			e.printStackTrace();
		}

	}

}
