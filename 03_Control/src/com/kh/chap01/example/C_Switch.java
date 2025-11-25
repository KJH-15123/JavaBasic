package com.kh.chap01.example;
import java.util.InputMismatchException;
import java.util.Scanner;

public class C_Switch {
	
	public void method1() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수 입력 : ");
		
		int num;
		
		while(true) {
			try {
			num = sc.nextInt();
			break;
			} catch (InputMismatchException e) {
				System.out.println("정수가 아닙니다. 재입력해주세요");
				sc.next();
			}
		}
		

		
		String ans;
		switch(num%2) {
		case 0 : ans = "짝수입니다."; break;
		case 1 : ans = "홀수입니다."; break;
		default : ans = "오류"; break;
		}
		
		System.out.println(ans);
		
		sc.close();
	}
	
	public void method2() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("주민등록번호를 입력해주세요(-포함)");
		
		String num;
		
		while(true){ 
			num = sc.next();
			
			if(num.length() != 14) {
				System.out.println("다시 입력해주세요");
			}else {
				break;
			}
		}
		
		char numN = num.charAt(7);
		
		String ans;
		switch(numN) {
			case '1' : case 3 : ans = "남자"; break;
			case '2' : case 4 : ans = "여자"; break;
			default : ans = "오류";
		
		}
		
		System.out.println(ans);
		
		sc.close();
		
	}
	
	public void method3() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("과일을 입력해주세요");
		
		String fruit = sc.nextLine();
		
		int pay;
		
		switch(fruit) {
		case "사과" : pay = 3000; break;
		case "배" : pay = 2500; break;
		case "감" : pay = 2000; break;
		case "귤" : pay = 1000; break;
		case "바나나" : pay = 1500; break;
		default : pay = 0;
			System.out.println("사과,배,감,귤,바나나 만 판매합니다.");
			break;
		}
		if(pay != 0) {
		System.out.println(pay);
		}
		sc.close();
		
		
		}
	
	public void method4() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("과일을 입력해주세요");
		
		String fruit = sc.nextLine();

		// 문자열 비교는 ==, != 같은 동등비교 연산자로는 비교할 수 없다.
		// 자바에서 문자열을 비교할 때는 문자열이 저장된 주소를 비교하는 것이 아니라
		// 문자열의 값을 비교하기 위해 String 클래스에서 제공하는 문자열.equals(비교문자열)을 사용한다.
		// 비교문자열과 비교문자열이 일치하면 true 아니면 false를 반환한다.

		if(fruit.equals("사과")) {
		    System.out.println("사과는 5000원");
		} else if(fruit.equals("수박")) {
		    System.out.println("수박은 15000원");
		} else if(fruit.equals("멜론")) {
		    System.out.println("멜론은 20000원");
		} else {
		    System.out.println("알맞지않음");
		}

		sc.close();
		
	}
	}


