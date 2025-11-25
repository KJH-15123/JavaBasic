package com.kh.practice2.example;
import java.util.Scanner;

public class CastingPractice {
	Scanner sc = new Scanner(System.in);
	
	public void method1() {
		
		System.out.println("문자를 하나 입력하세요");
		
		String word;
		word = sc.next();
		char w;
		w = word.charAt(0);
		
		int i = (int)w;
	
		System.out.println(w+"의 Unicode : "+i);
		
	}
	
	public void method2() {
		
		System.out.println("국어점수 입력");
		
		double word;
		word = sc.nextDouble();
				
		System.out.println("영어점수 입력");
		
		double eng;
		eng = sc.nextDouble();

		
		System.out.println("수학점수 입력");
		
		double math;
		math = sc.nextDouble();
		
		int all;
		all = (int)(word+eng+math);
		
		int aver;
		aver = (int)((word+eng+math)/3);
		
		
		System.out.printf("국어 : %.1f\n영어 : %.1f\n수학 : %.1f\n\n총점 : %d\n평균 : %d",word,eng,math,all,aver);

		
		
	}
	
	public void method3() {
		
		int iNum1 = 10;
		int iNum2 = 4;
		
		float fNum = 3.0f;
		
		double dNum = 2.5;
		
		char ch = 'A';
		
		System.out.println(iNum1/iNum2);
		System.out.println((int)dNum);
		System.out.println(iNum2*dNum);
		System.out.println((float)iNum1);
		System.out.println((double)iNum1/(double)iNum2);
		System.out.println(dNum);
		System.out.println((int)fNum);
		System.out.println((int)(iNum1/fNum));
		System.out.println(iNum1/fNum);
		System.out.println(iNum1/(double)fNum);
		System.out.println(ch);
		System.out.println((int)ch);
		System.out.println(ch+iNum1);
		System.out.println((char)(ch+iNum1));
	}
	
}
