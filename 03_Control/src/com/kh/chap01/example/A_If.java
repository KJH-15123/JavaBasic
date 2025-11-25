package com.kh.chap01.example;
import java.util.InputMismatchException;
import java.util.Scanner;
public class A_If {

	
	public void mehtod1() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수 입력");
		int num = sc.nextInt();
		
		String result;
		if(num > 0) {
			result = "양수입니다.";
		} else if(num == 0){
			result = "0입니다.";
		} else {
			result = "음수입니다.";
		}
		
		System.out.println(result);
		
		sc.close();
	}
	
	public void method2() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수 입력");
		
		int num;
		try{
			num = sc.nextInt();
		}catch (InputMismatchException e) {
			System.out.println("오류");
			return;
			}
		
		String result; 
		if(num % 2 == 0) {
			result = "짝수입니다.";
		} else {
			result = "홀수입니다.";
		}
		
		System.out.printf("%d은 %s%n",num,result);
		
		sc.close();
		
		
	}
	
	public void method3() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("주민번호 입력");
		String num = sc.next();
		char gender = num.charAt(7);
		
		String gen;
		if(gender == '1'||gender == '3') {
			gen = "남자입니다.";
			} else {gen = "여자입니다.";
					}
		
		System.out.printf("주민번호는 %s 입니다.", num);
		System.out.printf("성별은 %s", gen);
		
		sc.close();
		
		
	}
}
