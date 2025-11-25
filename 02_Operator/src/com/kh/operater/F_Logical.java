package com.kh.operater;
import java.util.Scanner;

public class F_Logical {
	
	/*
	 * 논리 연산자 : 이항연산자, 두개의 논리값을 연산하는 연산자
	 * [표현법] 논리값 논리연산자 논리값; - 결과값도 논리값이 나오게 된다.
	 * 
	 * 종류
	 * 1. && (And) 연산 : 논리값 && 논리값
	 * - 양쪽 논리값이 모두 true 여야 true가 나온다.
	 * 
	 * 2. \\ (OR) 연산 : 논리값 \\ 논리값
	 * - 양쪽 논리값 중 하나라도 ture 라면 결과값이 true가 나온다
	 * 
	 * */
	
	
	//AND 연산
	public void method1() {
		//사용자가 입력한 정수값이 양수이며 짝수인지 판별해보기
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수를 입력하시오");
		int i = sc.nextInt();
		
		boolean result;
		
		result = i > 0 && i % 2 == 0;
		
		System.out.printf("입력받은 %d 는 양수이며 짝수인가요? %b" , i , result);
		
		sc.close();
		
	}
	
	public void method2() {
		//사용자가 입력한 정수값이 음수이며 홀수인지 판별하기
		//위 구문을 참고하여 작성하세요
		

		Scanner sc = new Scanner(System.in);
			
		System.out.println("정수를 입력하시오");
		
		int i  = sc.nextInt();
			
		boolean result;
			
		result = i > 0 && i % 2 == 0;
			
		System.out.printf("입력받은 %d 는 음수이며 짝수인가요? %s \n"  , i , result?"네":"아니오");
			
		sc.close();
			
		}
	
	public void method3() {
		//입력받은 정수가 1이상 100이하인지 판별해보기
		Scanner sc  = new Scanner(System.in);
		
		System.out.println("정수를 입력하시오");
		int num  = sc.nextInt();
		
		boolean result;
		result = num >= 1 && num <= 100;
		
		System.out.printf("입력받은 %d는 1이상 100이하가 %s",num,result?"맞습니다":"아닙니다");
		sc.close();
		
	}
	
	//OR 연산
	public void method4() {
		//사용자가 입력한 값이 M 또는 m 인지 확인하기
		//스캐너 생성
		
		Scanner sc = new Scanner(System.in);
		System.out.println("당신의 성별을 영어로 입력하세요");
		
		String g;
		g = sc.next();
		
		char gen;
		gen = g.charAt(0);
		
		boolean result;
		result = gen == 'M' || gen == 'm';
		
		System.out.printf("당신의 성별은 %s 입니다.",result?"남자":"여자");
		
		sc.close();
		
	}
	
	public void method5() {
		//사용자에게 나이(정수)와 성별(남/여)을 각각 입력받고
		//입력받은 정보가 남자이며 성인인지 판별하는 출력문 1개
		//입력받은 정보가 성인 또는 여성인지 판별하는 출력문 1개
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("나이를 입력하시오");
		
		int age;
		age = sc.nextInt();
		
		System.out.println("성별을 입력하시오");
		
		String gender;
		gender = sc.next();
		char gen;
		gen = gender.charAt(0);
		
		boolean result1;
		result1 = age > 19 && gen == '남';
		boolean result2;
		result2 = age >19 || gen == '여';
		
		System.out.printf("당신은 남자이고 성인이 %s%n",result1?"맞습니다.":"아닙니다.");
		System.out.printf("당신은 여성이거나 성인이 %s",result2?"맞습니다.":"아닙니다.");
		
		sc.close();
		
	}
	}


