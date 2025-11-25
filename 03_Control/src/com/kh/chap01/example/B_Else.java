package com.kh.chap01.example;
import java.util.InputMismatchException;
import java.util.Scanner;

public class B_Else {

	public void method1(){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수 입력 : ");
		int num;
		try {
			num = sc.nextInt();}
		catch (InputMismatchException e) {
			System.out.println("오류");
			return;
		}
		if(num>0) {
			System.out.println("양수입니다.");
		} else if(num ==0) {
			System.out.println("0입니다.");
		} else {
			System.out.println("음수입니다.");
		}
		
		sc.close();
		
		
	}
	
	public void method2() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("주민번호를 입력하세요(-포함)");
		String num;
		num = sc.next();
		
		char numN = num.charAt(7);
		
		String gen;
		
		if (num.length() != 14 || num.charAt(6) != '-') {
		    System.out.println("❌ 형식 오류: 901225-1234567 형식으로 입력해주세요.");
		    sc.close();
		    return;
		}
		
		if (numN == '1' || numN =='3') {
			gen = "남자";
		} else if(numN =='2'|| numN == '4'){
			gen = "여자";
		} else {
			System.out.println("잘못 입력하였습니다.");
			sc.close();
			return;
		}
		
		System.out.printf("주민번호는 %s입니다.", num);
		System.out.printf("성별은 %s 입니다.", gen);
		
		sc.close();
	}
	
	public void method3() {
		Scanner sc = new Scanner(System.in);
		
		int num;
		try {
		num = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("다시 입력해주세요.");
			sc.close();
			return;
		}
		
		String ans;
		
		if(0<num) {
			ans ="양수입니다.";
		}else if(0==num) {
			ans = "0입니다.";
		}else {
			ans = "음수입니다.";
		}
		
		System.out.println(ans);
		sc.close();
	}
	
	public void method4() {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("나이를 입력해주세요");
		int age;
		
		while(true) {
			try {
			age = sc.nextInt();
			break;
			}
			catch (InputMismatchException e) {
				System.out.println("다시 입력해주세요.");
				sc.next();
			}
		}
		
		String ans;
		
		if(age<14) {
				ans = "어린이";
			} else if(age<20) {
				ans = "청소년";
			} else {
				ans = "성인";
			}
			
		System.out.println(ans);
		
		sc.close();
	}
	
	public void method5() {
		
	}
}
