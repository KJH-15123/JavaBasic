package com.kh.network.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClientRun {

	public static void main(String[]args) {
		
		/*
		 * 서버에 접속시킬 클라이언트 구형
		 * 클라이언트 연결 순서
		 * 1. 서버의 IP주소와 port번호를 매개변수로 하여 클라이언트용 소켓 객체 생성
		 * 2. I/O 스트림 준비
		 * 3. 생성된 스트림을 보조스트림으로 처리
		 * 4. 스트림을 이용한 데이터 입출력
		 * 5. 통신 종료(자원 반납)
		 * */
		
		
		Scanner sc = new Scanner(System.in);
		
		//보조스트림 선언
		PrintWriter pw = null;
		BufferedReader br = null;
		
		//접속할 서버의 아이피주소와 포트번호 준비
		String ip = "192.168.30.194";
		int port = 3000;
		
		//소켓 준비
		Socket socket = null;
		
		try {
			//서버의 아이피 주소와 포트번호 넣고 소켓 연결
			socket = new Socket(ip,port);
			System.out.println("서버와 연결 성공");
			
			//입출력 스트림 준비
			br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			pw = new PrintWriter(socket.getOutputStream());
			
			//메시지 주고 받기
			//연결했으니 메시지 보내고 읽어오기 처리까지 하기
			while(true) {
				System.out.println("서버에 보낼 메시지 : ");
				String sendMsg = sc.nextLine();
				
				//스트림으로 출력
				pw.println(sendMsg);
				pw.flush();
				
				//서버에게 받은 메시지 출력
				String message = br.readLine(); //메시지 한 줄 읽어오기
				System.out.println("서버로부터 받은 미세지 :"+ message);
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			
			try {
				//스트림 반납
				br.close();
				pw.close();
				//소켓 반납
				socket.close();
				//스캐너 반납
				sc.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		sc.close();		
		
		
		
	}
}
