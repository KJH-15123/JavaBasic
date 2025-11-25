package com.kh.chap02.loop;

import java.util.Scanner;

public class B_for {
	
	public void method1() {
		
		for(int i=0 ; i<5 ; i++) {
			System.out.println("안녕하세요");
		}
		
	}
	
	public void method2() {
		
		System.out.println("====");
		
		for(int i =0 ; i<2 ; i++) {
			System.out.printf("i의 값은 : %d이다.%n", i);
		}
		
		System.out.println("====");
		
		for(int i = 0; i>-2; i--) {
			System.out.printf("i의 값은 : %d이다.%n", i);
		}
		
		System.out.println("====");
		
		for(int i=0; i<10; i+=2) {
		System.out.printf("i의 값은 : %d이다.%n", i);
		}
		
		System.out.println("====");
		
//		while(true) {
//			System.out.println("무한 반복");
//		}
		
//		for(;;) {
//			System.out.printf("무한반복%n");
//		}
	}
	
	public void method3() {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("문자열을 입력해주세요.");
		String word = sc.nextLine();
		
		for(int i = 0; i<word.length(); i++) {
			char c = word.charAt(i);
			System.out.println(c);
		}
		
		
		sc.close();
	}
	
	public void method4() {
	    Scanner sc = new Scanner(System.in);
	 
	    System.out.println("문자열을 입력해주세요 : ");

	    String str = sc.nextLine();
	    
	    System.out.printf("%s글자 입니다.",str.length());


	    sc.close();
	}
	
	public void method5() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1부터 몇까지 더해볼까요?");
		
		int num = sc.nextInt();
		
		int sum = 0;
		
		for(int i=0; i<(num+1) ; i++) {
			sum += i;
		}
		
		System.out.println(sum);
		
		sc.close();
	}
	
	public void method6() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("궁금한 구구단");
		
		int dan = sc.nextInt();
		
		for(int i = 1; i<10; i++) {
			System.out.println(dan + "*" + i  + "=" + dan * i);
		}
		
		sc.close();
	}
	
	public void method7() {
		
		
		int dan= 0;
		
		
		for(dan= 2;dan<10; dan++) {
			
			System.out.println("===="+dan+"단"+"====");
			
			for(int i = 0; i<9 ;i++) {
			System.out.printf("%d * %d = %d%n",dan,i+1,dan*i+1);	
						
			}
		}
		
	}
	
	public void method08() {
		
		int num; //횟수
		int set; //세트
		
		for(set = 1; set<6; set++) {
			System.out.printf("==== %d 세트 ====%n",set);
			for(num =1; num<16; num++) {
			System.out.printf("%d세트 %d회%n",set, num);
			}
		
		}
		}
			
}
		


