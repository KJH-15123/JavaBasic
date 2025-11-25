package com.kh.chap02.loop;

import java.util.Scanner;

public class C_DoWhile {
	
	public void method01() {
		
		int num=1;
		
		do {
			System.out.println("출력하나요");
		}while(num==0);
		
	}
	
	public void method02() {
		
		int i=1;
		
		do {
			System.out.println("i값 : " + i);
			i++;
		}while(i<6);
	}
	
	public void method03() {
		
		Scanner sc = new Scanner(System.in);
		
		String str;
		System.out.println("문자열을 입력해주세요.");
		str = sc.nextLine();
		
		do {
			System.out.println("현재 문자열 : " + str);
			System.out.println("문자열 입력 : ");
			str = sc.nextLine();
		}while(!str.equalsIgnoreCase("exit"));
		
		System.out.println("종료");
		
		sc.close();
	}

	public void method04() {
		
		Scanner sc = new Scanner(System.in);
		
		String str;
		System.out.println("문자열을 입력해주세요.");
		str = sc.nextLine();
		
		while(!str.equalsIgnoreCase("exit")){
			System.out.println("현재 문자열 : " + str);
			System.out.println("문자열 입력 : ");
			str = sc.nextLine();
		}
		
		System.out.println("종료");
		
		sc.close();
	}
	
	public void method05() {
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			
			System.out.println("문자열 입력 : ");
			
			System.out.println("벗어나려면 exit를 입력하세요");
			
			String str = sc.nextLine();
			
			if(str.equals("exit")) {
				break;
			}
			
			System.out.println("입력받은 문자열의 길이 : " + str.length());
		}
		
		sc.close();
	}
}
