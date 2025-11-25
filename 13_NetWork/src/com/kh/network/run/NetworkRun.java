package com.kh.network.run;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class NetworkRun {
	
	public static void main(String[]args) {
		
		/*
		 * 네트워크
		 * 여러개의 컴퓨터가 그물처럼 연결되어 있는 것
		 * 여러개의 통신 기기와 같은 컴퓨터들을 연결하여 데이터를 손쉽게 주고받을 수 있다.
		 * 
		 * 네트워크의 목적
		 * 여러개의 통신 기기와 같은 컴퓨터들을 연결하여 데이터를 손쉽게 주고 받기 위함이다.
		 * 
		 * java.net 패키지의 클래스들을 통해 지원
		 * 
		 * 서버와 클라이언트
		 * - 서버 : 서비스를 제공하는 컴퓨터 또는 프로그램
		 * - 클라이언트 : 서비스를 제공받는 서비스를 이용하는 사용자 또는 프로그램
		 * 
		 * - 서버의 역할 : 서비스를 제공할 뿐만 아니라 클라이언트의 연결 요청을 수락하고 응답한다.
		 * 네트워크의 주소 체계
		 * 
		 * - ip주소
		 * - 네트워크 상에서 컴퓨터를 식별할 수 있는 번호
		 * - 네트워크상에서 통신기기들이 서로 인식하고 통신하기 위해 사용하는 고유 주소
		 * 	-중복되면 충돌 발생
		 * 
		 * - port번호
		 * - 같은 컴퓨터 내에서 각각의 프로그램을 식별하기 위해 사용하는 고유 번호
		 * 	- 중복되면 충돌 발생
		 * 
		 * -MAC 주소
		 * - 컴퓨터간 데이터를 전송하기 위해 있는 컴퓨터들의 물리적 주소
		 * 	- 변하지 않는 기계의 고유 번호
		 * 
		 * -ip주소와 port번호
		 * - 클라이언트가 서버에 요청하려면 ip주소와 port번호를 알아야 한다.
		 * 
		 * - 소켓
		 * 프로세스간 통신에 사용되는 양쪽 끝단
		 * 
		 * - TCP
		 * 데이터 전송 속도가 느리지만 정확하고 안정적으로 전달할 수 있는 전달방식 체계(연결지향적)
		 * - UDP
		 * 데이터 전송 속도가 빠르지만 신뢰성이 없는 데이터를 전송하는 전달 방식 체게(비연결지향적)
		 * - 프로토콜
		 * 컴퓨터간의 정보를 주고받을 때 통신 방법에 대한 약속(접속,전달방법,데이터형태,검증방법,,등등)
		 * */
		
		//InetAddress 클래스를 이용하여 PC정보 확인해보기
		
		try {
			InetAddress inet = InetAddress.getLocalHost();
			
			System.out.println(inet.getHostName()); //DESKTOP-POOF7UK
			System.out.println(inet.getHostAddress()); //192.168.30.194
			
			//도메인 주소로 ip주소 반환받기
			InetAddress google = InetAddress.getByName("www.google.com");
			System.out.println(google); //142.250.76.4
			
			
			
		} catch (UnknownHostException e) {
			e.printStackTrace();
		}
		
		
		
		
		
		
	}

}
