package com.kh.operater;
import java.util.Scanner;

public class H_Ex {
	
	public void method1() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수를 입력하세요");
		int num = sc.nextInt();
		
		String result = num > 0 ? "양수다" : "양수가 아니다";
		
		System.out.printf("정수 : %d%n%s",num,result);
		
		sc.close();
				
	}
	public void method2() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("정수를 입력하세요");
		int num = sc.nextInt();
		
		String result = num > 0 ? "양수다" : num ==0? "0이다." : "음수다" ;
			
		System.out.printf("정수 : %d%n%s",num,result);
			
		sc.close();
					
	}
	
	public void method3() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("정수를 입력하세요");
		int num = sc.nextInt();
		
		String result = num % 2 == 0  ? "짝수다" : "홀수다" ;
			
		System.out.printf("정수 : %d%n%s",num,result);
			
		sc.close();
					
	}
	
	public void method4() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("인원 수를 입력하세요");
		int person = sc.nextInt();
		
		System.out.println("사탕 수를 입력하세요");
		int candy = sc.nextInt();
		
		
		int result1 = candy / person ;
		int result2 = candy - ((candy / person)*person) ;
			
		System.out.printf("인원 수 : %d%n사탕 개수 : %d%n%n1인당 사탕 개수 : %d%n남은 사탕 개수 : %d%n",person,candy,result1,result2);
			
		sc.close();
					
	}
	
	public void method5() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("이름을 입력하세요");
		String name = sc.next();
		System.out.println("학년을 입력하세요(숫자)");
		int gra = sc.nextInt();
		System.out.println("반을 입력하세요(숫자)");
		int clas = sc.nextInt();
		System.out.println("번호를 입력하세요(숫자)");
		int num = sc.nextInt();
		System.out.println("성별을 입력하세요(M/F)");
		char gen = sc.next().charAt(0);
		System.out.println("성적을 입력하세요(소수점 둘째자리)");
		double goal = sc.nextDouble();
		
		String gender = gen == 'M' ? "남학생" : "여학생";
		
		System.out.printf("이름 : %s",name);
		System.out.printf("학년 : %d",gra);
		System.out.printf("반 : %d",clas);
		System.out.printf("번호 : %d",num);
		System.out.printf("성별 : %s",gen);
		System.out.printf("성적 : %.2f",goal);
		System.out.printf("%d학년 %d반 %d번 %s %s의 성적은 %.2f이다.%n",gra,clas,num,name,gender,goal);
		
			
		sc.close();
	
	}
	
	public void method6() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("나이를 입력하세요");
		int age = sc.nextInt();
		
		String result = age <= 13? "어린이" : age <= 19? "청소년" : "성인";
		
			
		System.out.printf("나이 : %d%n",age);
		System.out.println(result);
		
		
			
		sc.close();
		
}
	
	public void method7() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("국어 점수를 입력하세요");
		int lang = sc.nextInt();
		System.out.println("영어 점수를 입력하세요");
		int eng = sc.nextInt();
		System.out.println("수학 점수를 입력하세요");
		int math = sc.nextInt();
		
		int sum = lang + eng + math;
		int aver = sum/3;
		
		System.out.printf("국어 : %d%n",lang);
		System.out.printf("영어 : %d%n",eng);
		System.out.printf("수학 : %d%n%n",math);
		System.out.printf("합계 : %d%n",sum);
		System.out.printf("평균 : %d%n",aver);
		System.out.println(lang >= 40 && eng >= 40 && math>= 40 && aver >=60? "합격": "불합격");
		
		
			
		sc.close();
	}
	
	public void method8() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("주민번호를 입력하세요(-포함)");
		String num = sc.next();
		
		char num1 = num.charAt(7);
		
		System.out.println(num1);
		
		
		System.out.printf("주민번호를 입력하세요 : %s%n",num);
		System.out.println((num1 == 1) || (num1 ==3)? "남자입니다.":"여자입니다.");
		
		
			
		sc.close();
	}
	
	public void method9() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("정수num1를 입력하세요");
		int num1 = sc.nextInt();
		System.out.println("정수num2를 입력하세요");
		int num2 = sc.nextInt();
		System.out.println("정수a를 입력하세요");
		int a = sc.nextInt();
		
		boolean result = a <= num1 || a >num2;
		
		System.out.printf("num1 : %d%n",num1);
		System.out.printf("num2 : %d%n",num2);
		System.out.printf("정수a : %d%n",a);
		System.out.printf("정수 a는 num1 이하이거나 num2초과입니까? : %b%n",result);
		
		
			
		sc.close();
	}
	
	public void method10() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("첫번째 숫자를 입력하세요");
		int num1 = sc.nextInt();
		System.out.println("두번째 숫자를 입력하세요");
		int num2 = sc.nextInt();
		System.out.println("세번째 숫자를 입력하세요");
		int num3 = sc.nextInt();
		
		boolean result = num1 == num2 && num2 == num3 ;
		
		System.out.printf("입력1 : %d%n",num1);
		System.out.printf("입력2 : %d%n",num2);
		System.out.printf("입력3 : %d%n",num3);
		System.out.println(result);
		
		
			
		sc.close();
	}
	
	public void method11() {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("A사원의 연봉을 입력하세요");
		int numA = sc.nextInt();
		System.out.println("B사원의 연봉을 입력하세요");
		int numB = sc.nextInt();
		System.out.println("C사원의 연봉을 입력하세요");
		int numC = sc.nextInt();
		
		double numAa = numA * 1.4;
		double numBb = numB;
		double numCc = numC *1.15;
		
		// numAa >= 3000? 3000이상 : 3000이하
		
		System.out.printf("A사원의 연봉/연봉+a : %d/%.0f%n",numA,numAa);
		System.out.println(numAa >= 3000? "3000이상" : "3000이하");
		
		System.out.printf("B사원의 연봉/연봉+a : %d/%.0f%n",numB,numBb);
		System.out.println(numBb >= 3000? "3000이상" : "3000이하");
		
		System.out.printf("C사원의 연봉/연봉+a : %d/%.0f%n",numC,numCc);
		System.out.println(numCc >= 3000? "3000이상" : "3000이하");
		
		
			
		sc.close();
	}
}
	