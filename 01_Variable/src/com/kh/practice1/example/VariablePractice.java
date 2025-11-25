package com.kh.practice1.example;
import java.util.Scanner;

public class VariablePractice {

	public void method1(){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("이름을 입력하세요");
		
		String name;
		name = sc.next();
		
		System.out.println("성별을 입력하세요(남/여)");
		
		String gender;
		gender = sc.next();
		char gen =gender.charAt(0);
		// 인덱스는 배열의 순번을 의미한다. 각 문자의 자리수 (0번부터 시작)
		
		System.out.println("나이을 입력하세요");
		
		int age;
		age = sc.nextInt();
		
		System.out.println("키를 입력하세요");
		
		float tall;
		tall = sc.nextFloat();
		
		System.out.printf("이름을 입력하세요 : %s\n나이를 입력하세요 : %d\n성별을 입력하세요 : %c\n키를 입력하세요 : %.1f",name,age,gen,tall);
		
	}
	
	public void method2() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("a를 입력하세요");
		
		int a;
		a = sc.nextInt();
		
		System.out.println("b를 입력하세요");
		
		int b;
		b = sc.nextInt();
		
		int add = a + b;
		System.out.printf("더하기 결과 : %d",add);
		System.out.println();
		
		int subtraction = a - b;
		System.out.printf("빼기 결과 : %d",subtraction);
		System.out.println();
		
		int multiply = a * b;
		System.out.printf("곱하기 결과 : %d",multiply);
		System.out.println();
		
		int divide = a / b;
		System.out.printf("곱하기 결과 : %d",divide);
		System.out.println();
		
		sc.close();
	}
	
	public void method3() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("사각형의 가로 값을 입력하시오");
		
		double width;
		width = sc.nextDouble();
		
		System.out.println("사각형의 세로 값을 입력하시오");
		
		double length;
		length = sc.nextDouble();
		
		System.out.printf("가로 : %.1f\n세로 : %.1f\n\n면적 : %.1f\n둘레 : %.1f", width,length,width*length,(width+length)/2);
		
		sc.close();
		
	}

	public void method4() {
		
		Scanner sc = new Scanner(System.in);
		
		String word;
		
		System.out.println("영어 단어 아무거나 입력하세요");
		word = sc.next();
		
		char fir;
		fir = word.charAt(0);
		
		char sec;
		sec = word.charAt(1);
		
		char tri;
		tri = word.charAt(2);
		
		System.out.printf("첫 번째 문자 : %c\n두 번째 문자 : %c\n세 번째 문자 : %c\n",fir,sec,tri);
		
	}
}

