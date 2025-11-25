package com.kh.network.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ClientRun2 {

	public static void main(String[]args) {
		
		/*
		 * 메시지 출력 형식
		 * [15:02:33]안녕하세요
		 * 메시지를 보낸 현재시간이 위와같이 메시지 앞쪽에 나올 수 있도록 처리하기
		 * 
		 * 만약 메시지에 exit를 입력하면 채팅이 종료되었습니다.
		 * 라는 메시지를 출력하고 연결 종료하기
		 * 
		 * 서버 클라이언트 양쪽 다 위의 조건을 처리하시오
		 * */
		
		Scanner sc = new Scanner(System.in);
		PrintWriter pw = null;
		BufferedReader pr = null;
		Socket socket = null;
		
		
		int port = 3001;
		String serverIp = "192.168.30.194";
		
		try {
			socket = new Socket(serverIp, port);
			
			pw = new PrintWriter(socket.getOutputStream());
			pr = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			
			SimpleDateFormat sdf = new SimpleDateFormat("[HH:mm:ss]");
			
			while(true) {
				Date now = new Date();
				String time = sdf.format(now);
				System.out.println("서버에게 전송할 메시지 : ");
				String send = sc.nextLine();
				
				if(send.equals("exit")) {
					System.out.println("채팅을 종료합니다.");
					pw.println();	
					break;
				}
				

				pw.println(time+send);
				pw.flush();
				
				String message = pr.readLine();
				System.out.println(message);
				
			}
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			pw.close();
			sc.close();
			try {
				pr.close();
				socket.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		}
	}
}
