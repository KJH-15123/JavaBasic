package com.kh.varialbe;

//스캐너는 외부 패키지인 java.util 패키지에 있기 때문에 import를 작성해야 한다.
import java.util.Scanner;

public class B_Scanner {
	//사용자에게 키보드로 입력 받을 수 있는 도구인 Scanner를 사용해보자.

	
	//입력 테스트
	public void inputTest() {
		
		/*
		 * Scanner를 사용하기 위해 import 후
		 * 객체를 만들어 사용한다.
		 * [표현법]
		 * Scanner sc =new Scanner(System.in);
		 * 클래스명 변수 = new 클래스명(연결통로(스트림));
		 * */
		Scanner sc = new Scanner(System.in);
		
		//사용자에게 이름, 나이, 키, 주소를 입력받아서 변수에 담아보기
		//1. 사용자에게 문자열을 입력 받을 수 있는 메소드 2개
		//sc.next(); - 띄어쓰기 불가능 (띄어쓰기 전까지 입력 받아짐)
		//sc.nextLine(); - 띄어쓰기 가능 (한줄 입력받기)
		//2. 사용자에게 정수를 입력 받을 수 있는 메소드(숫자)
		//sc.nextInt();
		//3. 사용자에게 실수를 입력 받을 수 있는 메소두(소수점)
		//sc.nextDouble();
		
		String name = "김지환";
		
		//사용자에게 이름 입력받기
		System.out.println("이름을 입력해주세요");
		name = sc.next();
		System.out.println("나이를 입력해주세요");
		int age;
		age = sc.nextInt();
		System.out.println("키를 입력해주세요");
		float tall;
		tall = sc.nextFloat();
		System.out.println("주소를 입력해주세요");
		String adress;
		
		//nextLine()은 개행문자를 입력받기 때문에 만약 위에서
		//nextLine()이 아닌 다른 입력 메소드를 사용한 경우
		//개행문자가 입력버퍼(임시저장공간)에 남아있어 해당 개행문자를 입력받고 끝나버림
		//해결방법 - 입력 받기 전에 개행문자 제거하기
		sc.nextLine();
		adress = sc.nextLine();
		
		System.out.printf("이름은 %s 입니다.\n나이는 %d 입니다.\n키는 %.1f 입니다. \n사는 곳은 %s 입니다.\n",
				name,age,tall,adress);
		
		//스캐너를 다 사용했다면 연결통로 닫아주기(자원 낭비 방지)
		sc.close();
	}
	
	//스캐너 연습
	public void inputTest2() {
		
		//위에서 작업했던 스캐너는 다른 메소드에 존재하기 때문에
		//메소드가 달라졌다면 새롭게 생성하여 사용해야 한다.(지역변수)
		
		Scanner sc = new Scanner(System.in);
		
//		sc.next(); //문자열 입력받는 기능
//		sc.nextLine();//개행문자 제거용 nextLine()사용
//		sc.nextLine();//한 줄 문자열 입력받는 기능
		
		System.out.println("숫자 입력 : ");
		int num =sc.nextInt();
		
		System.out.println("문자열 입력 : ");
		sc.nextLine();
		String str = sc.nextLine();
		
		System.out.println("실수 입력 : ");
		double num2 = sc.nextDouble();
		
		System.out.println("next로 문자열 입력 : ");
		String str2 = sc.next();
		
		System.out.println("문자열 또 입력 : ");
		sc.nextLine();
		String str3 = sc.nextLine();
		
		sc.close();
		
	}
	
	/*
	 * ex01 이름을 가진 메소드를 작성하여
	 * 해당 메소드에서 오늘 먹은 점심 메뉴의 가격을 먼저 입력받고
	 * 다음 메뉴의 이름을 입력받아 변수에 담아준 뒤
	 * 오늘 먹은 점심 메뉴는 000이고 가격은 000입니다 라는 출력문을 작성해보기
	 * 원래 가지고 있던 돈이 2만원 이었을 경우 남은 돈은 얼마인지
	 * 남은 돈은 000원 입니다. 라는 출력문도 작성해보세요.
	 * */
	
	public void Ex01() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("점심 메뉴 가격 입력");
		int pay;
		pay = sc.nextInt();
		
		System.out.println("메뉴의 이름");
		String name;
		name = sc.next();
		
		System.out.printf("오늘 먹은 점심 메뉴는 %s 이고 가격은 %d 입니다.",name,pay);
		System.out.println();
		System.out.printf("남은 돈은 %d 입니다.",20000 - pay);
		
		
		sc.close();
	}
	public static void main(String[]args) {
		
		B_Scanner out = new B_Scanner();
		out.Ex01();
		
		
	}
	}

