package com.kh.network.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ServerRun2 {

	public static void main(String[] args) {

		/*
		 * 메시지 출력 형식 [15:02:33]안녕하세요 메시지를 보낸 현재시간이 위와같이 메시지 앞쪽에 나올 수 있도록 처리하기
		 * 
		 * 만약 메시지에 exit를 입력하면 채팅이 종료되었습니다. 라는 메시지를 출력하고 연결 종료하기
		 * 
		 * 서버 클라이언트 양쪽 다 위의 조건을 처리하시오
		 */

		Scanner sc = new Scanner(System.in);

		int port = 3001;

		ServerSocket server = null;
		Socket socket = null;

		PrintWriter pw = null;
		BufferedReader pr = null;

		try {
			server = new ServerSocket(port);
			System.out.println("클라이언트 요청 기다리는 중...");

			socket = server.accept();
			System.out.println(socket.getLocalAddress() + "님이 접속하셨습니다.");

			pw = new PrintWriter(socket.getOutputStream());
			pr = new BufferedReader(new InputStreamReader(socket.getInputStream()));

			SimpleDateFormat sdf = new SimpleDateFormat("[HH:mm:ss]");

			while (true) {
				Date now = new Date();
				String time = sdf.format(now);
				

				String message = pr.readLine();
				if(message==null) {
					System.out.println("클라이언트가 채팅을 종료했습니다");
					break;
				}

				System.out.println(message);

				System.out.println("보낼 메시지 : ");
				String send = sc.nextLine();
				pw.println(time + send);
				pw.flush();

			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {

			try {
				pr.close();
				pw.close();
				socket.close();
				server.close();
				sc.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
