package com.kh.chap02.loop;

import java.util.Scanner;

public class A_while {
	
	public void method1() {
		
		Scanner sc = new Scanner(System.in);
		
		int i = 0;
		
		while(i<=5) {
			System.out.println("안녕하세요");
			i++;
		}
	
		sc.close();
		
	}
	
	public void method2() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("몇번 반복할까요?");
		
		String input = sc.next();
		
		int i = Integer.parseInt(input);
		
		while(i>0) {
			System.out.println("안녕하세요");
			i--;
		}
	
		sc.close();
		
	}
		
	
	public void method3() {
		
		int j = 1;
		int num = 10;
		
		while(j<=10) {
			num = j;
			System.out.println(num--);
			j++;
		}
	}
	
	public void method3_2(){
		
		int i = 1;
		int j = 0;
		
		while(j<5) {
			System.out.printf("i값 : %d%n",i);
			i+=2;
			j++;
		}
		
	}
	
	public void method4() {
		
		int i = 1;
		int sum = 0;
		
		while(i<=100) {
			
			if(i%2==0) {
				sum += i;
			}
			
			i++;
		}
		
		System.out.println(sum);
		
	}
}
		
		



