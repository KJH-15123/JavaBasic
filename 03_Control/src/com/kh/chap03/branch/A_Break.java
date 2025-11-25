package com.kh.chap03.branch;

import java.util.Scanner;

public class A_Break {
	
	public void method01(){
		
		while(true) {
			int num = (int)(Math.random()*100+1);
			System.out.println("랜덤값 : " + num);
			
			if(num%2==1) {
				System.out.println("홀수 탈출!");
				break;
			}
		}
	}
	
	public void method02() {
		
		try(Scanner sc = new Scanner(System.in);){
		
			while(true) {
				int num = sc.nextInt();
				
				if(num<0) {
					System.out.println("음수이므로 종료합니다.");
					break;
				}
			}
		}
	}
	
	public void method03() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("반복 할 수 : ");
		
		int num = sc.nextInt();
		
		System.out.println("벗어나고자 하는 수 : ");

		int out = sc.nextInt();
		
		for(int i =0; i<num; i++) {
			System.out.println(i+1);
		}
		
		sc.close();
	}

	
	public void method04() {
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("1. 조회 2. 수정 3. 삭제 0. 종료");
			
			System.out.println("메뉴 입력 : ");
			
			int num = sc.nextInt();
			
			if(num ==0) {
				break;
			}
			
			switch(num) {
			case 1 :System.out.println("조회 메뉴 입니다.");break;
			case 2 :System.out.println("수정 메뉴 입니다.");break;
			case 3 :System.out.println("삭제 메뉴 입니다.");break;
			default :System.out.println("오류");
			}
		}
		
		sc.close();
	}
}
