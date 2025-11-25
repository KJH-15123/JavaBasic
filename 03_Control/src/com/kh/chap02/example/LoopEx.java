package com.kh.chap02.example;

import java.util.Scanner;

public class LoopEx {
	
	public void method1() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1이상의 숫자를 입력하세요");
		
		
		int num = 0;
		try {
			num = sc.nextInt();
			} catch(Exception e) {
				System.out.println("오류입니다");
			}
		
		if(num < 1) {
			System.out.println("1 이상의 숫자를 입력해주세요.");
		}
		
		
		for(int i=0 ; i<num; i++) {
			
			System.out.print(i+1+" ");
			
		}
		
		sc.close();
		
	}
	
	public void method2() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1이상의 숫자를 입력하세요");
		
		int num=0;
	
		while(true) {
			try {
				num = sc.nextInt();
				} catch(Exception e) {
					System.out.println("오류입니다");
					sc.nextLine();
					continue;
				}
			
			if(num < 1) {
				System.out.println("1 이상의 숫자를 입력해주세요.");
			} else {
				break;
			}
		}
		
		for(int i=0 ; i<num; i++) {
			System.out.print(i+1+" ");
		}
		
		sc.close();

	}
	
	public void method3() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1이상의 숫자를 입력하세요");
		
		
		int num = 0;
		try {
			num = sc.nextInt();
			} catch(Exception e) {
				System.out.println("오류입니다");
			}
		
		if(num < 1) {
			System.out.println("1 이상의 숫자를 입력해주세요.");
		}
		
		
		for(int i=0 ; i<num; i++) {
			
			System.out.print(num-i+" ");
			
		}
		
		sc.close();
		
	}
	
	public void method4() {
		
		System.out.println("1이상의 숫자를 입력하세요");
		
		Scanner sc = new Scanner(System.in);
		
		int num = 0;
		
		while(true) {
			try {
				num = sc.nextInt();
				} catch(Exception e) {
					System.out.println("오류입니다- 다시 입력해주세요");
					sc.nextLine();
					continue;
				}
			
			if(num < 1) {
				System.out.println("1 이상의 숫자를 입력해주세요.");
			} else {
				break;
			}
		}
		
		
		for(int i=0 ; i<num; i++) {
			
			System.out.print(num-i+" ");
			
		}
		
		sc.close();
	}
	
	public void method5() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수를 하나 입력하세요");
		
		int num = 0;
		
		try {
			num = sc.nextInt();
			} catch(Exception e) {
				System.out.println("오류입니다");
				sc.close();
				return;
			}
		
		int sum =0;
		if(num>0) {
			for(int i=0; i<num ; i++) {
				
				if(i+1<num) {
					System.out.print(i+1 + " +");
					} else if(i+1==num) {
						System.out.print(i+1 + " =");
					}
				
				sum += i+1;
			}
			
			System.out.println(" " +sum);
		} else {
			System.out.println("오류입니다");
			sc.close();
			return;
		}
		
		sc.close();
		
	}
	
	public void method6() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("첫 번째 숫자를 입력해주세요");
		
		int num1 =0;
		try{
			num1 = sc.nextInt();
		} catch(Exception e) {
			System.out.println("오류");
			sc.close();
			return;
			
		}
		
		System.out.println("두 번째 숫자를 입력해주세요");
		
		int num2 = 0;
		
		try{
			num2 = sc.nextInt();
		} catch(Exception e) {
			System.out.println("오류- 1이상의 숫자만 입력 가능");
			sc.close();
			return;
			
		}
		
		int low =0;
		int high =0;
		
		if(num1<=0 || num2<=0) {
			System.out.println("오류 - 1이상의 숫자만 입력 가능");
			sc.close();
			return;
		} else if(num1<num2) {
			low = num1;
			high = num2;
		} else {
			low = num2;
			high = num1;
		}
		
		for(; low<=high; low++ ) {
			
			System.out.print(low + " ");
		}
		
		sc.close();
		
	}
	
	public void method7() {
		
		
		Scanner sc = new Scanner(System.in);
		
		
		int num1 =0;
		int low=0;
		int high=0;
		
		
		while(true) {
			System.out.println("첫 번째 숫자를 입력해주세요");
			try{
				num1 = sc.nextInt();
			} catch(Exception e) {
				System.out.println("오류- 다시 입력해주세요");
				sc.nextLine();
				continue;
			}
			
			System.out.println("두 번째 숫자를 입력해주세요");
			
			int num2 = 0;
			
			try{
				num2 = sc.nextInt();
			} catch(Exception e) {
				System.out.println("오류- 다시 입력해주세요");
				sc.nextLine();
				continue;
			}
			
			if(num1<=0 || num2<=0) {
				System.out.println("1이상의 숫자를 입력해주세요");
				continue;
			} else if(num1<num2) {
				low = num1;
				high = num2;
				break;
			} else {
				low = num2;
				high = num1;
				break;
			}
		}
		
		for(; low<=high; low++ ) {
			
			System.out.print(low + " ");
		}
		
		sc.close();
		
		
		
	}
	
	public void method8() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("입력시 구구단 안내");
		
		int dan=0;
		
		dan = sc.nextInt();
		for(int i =0; i<9; i++) {
			System.out.printf("%d * %d = %d%n",dan,i+1,dan*(i+1));
		}
		
		sc.close();
	}
	
	public void method9() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("입력시 구구단 안내");
		
		int dan=0;
		
		try{
			dan = sc.nextInt();
		} catch(Exception e) {
			System.out.println("오류");
			sc.close();
			return;
		}
		
		if(dan>9||dan<0) {
			System.out.println("1이상 9 이하의 숫자를 입력해주세요");
			sc.close();
			return;
		}
		
		for(; dan>0 && dan<10; dan++) {
			
			System.out.printf("==== %d 단 ====%n",dan);
			
			for(int i =0; i<9; i++) {
				System.out.printf("%d * %d = %d%n",dan,i+1,dan*(i+1));
			}
		}
		
		
		sc.close();
		
	}
	
	public void method10() {
		
		Scanner sc = new Scanner(System.in);
		
		int dan= 0;
		
		while(true) {
			
			System.out.println("입력시 구구단 안내");
			
			try {
			dan = sc.nextInt();
			} catch(Exception e) {
				System.out.println("오류 - 다시 입력하세요");
				sc.nextLine();
				continue;
			}
			
			if(dan>9||dan<0) {
				System.out.println("1이상 9 이하의 숫자를 입력해주세요");
				sc.nextLine();
				continue;
			} else {
				break;
			}
		}
		
		for(; dan>0&&dan<10; dan++) {
			
			System.out.printf("==== %d 단 ====%n",dan);
			
			for(int i =0; i<9; i++) {
				System.out.printf("%d * %d = %d%n",dan,i+1,dan*(i+1));
			}
		}
		
		sc.close();
	}
	
	public void method11() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("시작 숫자 입력");
		
		int num1 = 0;
		
		try {
			num1 = sc.nextInt();
			} catch(Exception e) {
				System.out.println("오류입니다");
				sc.close();
				return;
			}
		
		
		System.out.println("공차 숫자 입력");
		
		int num2 = 0;
		
		try {
			num2 = sc.nextInt();
			} catch(Exception e) {
				System.out.println("오류입니다");
			}
		
		for(int i = 0; i<10; i++) {
			
			System.out.print(num1 + num2 *i + " ");
			
		}
		
		sc.close();
	}
	
	public void method12() {
		
		try(Scanner sc = new Scanner(System.in)){
			
			while(true) {
				System.out.println("=== 계산기 시작 ===");
				System.out.println("정수 연산자1 입력");
				
				int num1=0;
				
				try {
					num1 = sc.nextInt();
				}catch(Exception e){
				System.err.println("오류");
				sc.nextLine();
				continue;
				}
				
				System.out.println("연산자 입력(+, -, *, /, %) 또는 exit로 종료");
				
				String oper = sc.next();
				
				if(oper.equalsIgnoreCase("exit")) {
					System.out.println("계산기를 종료합니다.");
					break;
				}
				
				System.out.println("정수 연산자2 입력");
				
				int num2 =0;
				
				try {
					num2 = sc.nextInt();
				}catch(Exception e){
					System.err.println("오류");
					sc.nextLine();
					continue;
					}
				
				if(oper.equals("/") || oper.equals("%") && num2 == 0) {
					System.out.println("0으로 나눌 수 없습니다. 다시 입력해주세요.");
					continue;
				}
				
				
				int result = 0;
				
				switch(oper) {
				case "+" : result = num1 + num2;break;
				case "-" : result = num1 - num2;break;
				case "*" : result = num1 * num2;break;
				case "/" : result = num1 / num2;break;
				case "%" : result = num1 % num2;break;
				default : System.out.println("오류 - 잘못된 연산자");continue;
				}
				
				System.out.printf("%d %s %d = %d%n",num1,oper,num2,result);
			}
	
		}
	
	}

	public void method13() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수 입력 : ");
		
		int num;
		
		try {
			
		num = sc.nextInt();
		} catch(Exception e) {
			System.out.println("오류");
			sc.close();
			return;
		}
		
		int i;
		int j;
		
		for(i = 0; 0<num-i; i++) {
			for(j = 0; 0<-j+i+1 ; j++) {
					
				System.out.print("*");
			}
			System.out.println("");
		}
		
		sc.close();
	}
	
	public void method14() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수 입력 : ");
		
		int num;
		
		try {
			
		num = sc.nextInt();
		} catch(Exception e) {
			System.out.println("오류");
			sc.close();
			return;
		}
		
		
		for(int i = 0; num - i > 0 ;i++) { //num 번 반복하라.
			
			for(int j=0; 0<(num-j)-i ; j++) {
					
				System.out.print("*");
		
			}
			
			System.out.println("줄바꿈");
		}
		
		sc.close();
		
	}
	

}

