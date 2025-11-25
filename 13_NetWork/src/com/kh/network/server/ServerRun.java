package com.kh.network.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ServerRun {

	public static void main(String[]args) {
		
		/*
		 * 서버 연결 순서
		 * 1. 서버 소켓 생성
		 * 2. 클라이언트 접속 요청 대기
		 * 3. 요청이 오면 수락
		 * 4. 클라이언트 정보 저장
		 * 5. 해당 클라이언트 정보로 OutputSteam 객체 생성
		 * 6. 해당 클라이언트 정보로 InputStream 객체 생성
		 * 7. 연결된 스트림을 통해 읽고 쓰는 데이터 작업
		 * 8. 연결 종료
		 * */
		
		Scanner sc = new Scanner(System.in);
		
		//보조 스트림 준비
		PrintWriter pw = null;
		BufferedReader br = null;
		
		//1. 포트 번호 지정(서버용 port번호 지정)
		//현재 사용중인 포트번호들이 있기 때문에 해당 번호들을 피해서 설정(겹치면 오류발생)
		//현재 사용중인 포트번호들은 cmd에서 netstst -a 를 통해 확인 가능
		//기본 포트 번호를 피해 3000번대로 작성
		
		int port = 3000;
		
		//서버 연결 실습
		//클라이언트의 요청을 받을 소켓 준비
		ServerSocket server = null; //서버용 소켓
		Socket socket = null; //클라이언트용 소켓
		
		//서버소켓 생성
		
		try {
			server = new ServerSocket(port); //포트번호를 넣고 생성
			
			//서버소켓에서 클라이언트 접속 허용 및 정보 기록
			System.out.println("클라이언트 접속 대기중...");
			socket = server.accept(); //클라이언트가 접속요청시 접속 허용하며 소켓정보 저장
			
			System.out.println(socket.getInetAddress()+"접속 수락");
			
			//소켓에 스트림 연결하기
			//입력용 스트림 연결(Reader)
			//socket.getInputStream() - 소켓에 대한  입력스트림 반환
			//InputStream is = socket.getInputStream();
			
			//반환받은 입력스트림 문자기반 스트림으로 변환하기
			//InputStreamReader()
			//InputStreamReader isr = new InputStreamReader(is);
			
			//변환된 Reader를 bufferedReader로 보조하기
			//br = new BufferedReader(isr); //버퍼 보조스트림으로 성능 향상
			
			//위 세 구문을 한 줄로 처리하기
			br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			
			//출력용스트림
			//socket.getOutputStream() 메서드를 이용하여 출력용 스트림 받아오기
			//OutputStream os = socket.getOutputStream();
			//pw = new PrintWriter(os); //Writer 변환 없이 OutputStream으로 보조 스트림 사용 가능
			
			//출력용 스트림 한줄 표현
			pw = new PrintWriter(socket.getOutputStream());
			
			while(true) { //메시지 읽기 및 보내기 처리하기 위한 반복문
				
				//클라이언트가 보낸 메시지 읽어주기(입력)
				String message = br.readLine(); //한 줄 읽기
				System.out.println("클라이언트가 보낸 메시지 : "+message);
				
				//답장 보내기(출력)
				System.out.println("클라이언트 에게 보낼 메시지 : ");
				String sendMsg = sc.nextLine();
				//출력용 스트림 메서드로 메시지 전달하기
				pw.println(sendMsg); //한줄 출력(개행까지)
				
				pw.flush(); //잔여 데이터 보내기
				
				
				
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			
			try {
				//스트림 반납
				pw.close();
				br.close();
				//소켓 반남
				socket.close();
				server.close();
				//스캐너 반납
				sc.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
}
