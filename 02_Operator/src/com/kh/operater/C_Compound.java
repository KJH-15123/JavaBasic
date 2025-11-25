package com.kh.operater;

public class C_Compound {
	//복합 대입 연산자
	
	public void method1() {
		int num =10;
		
		num += 3;
		
		System.out.println("현재 num : "+ num);
		//복합대입 연산자를 이용하여 현재 값에 +3을 하고자 한다.
		//기존 순수 대입 방식
		
		num = num +3;
		System.out.println("현재 num : "+ num);
		
		System.out.println(num-10);
		System.out.println("num : "+num);
		
		//num =num+3; 을 복합 대입 연산자로 표현
		
		num+=3;
		System.out.println("num+=3: "+num);
		
		int a = 10;
		//복합대입 연산자를 이용하여 a에 5를 더해넣고자 한다.
		a+=5;
		System.out.println("a+=5 : "+a);
		
		//복합 대입 연산자를 이용하여 a에 3을 감소시켜 넣고자 한다.
		
		System.out.println("a : "+a);
		a-=3;
		System.out.println("a-=3 : "+a);
		
		//복합 대입 연산자를 이용해 a에 2를 곱하여 넣겠다.
		
		System.out.println("a : "+a);
		a*=2;
		System.out.println("a*=2 : "+a);
		
		//복합 대입 연산자를 이용해 a에 3을 나누어 넣겠다.
		
		System.out.println("a : "+a);
		a/=3;
		System.out.println("a/=3 : "+a);
		
		//복합 대입 연산자를 이용해 a에 3을 나눈 나머지 값을 넣겠다.
		
		System.out.println("a : "+a);
		a%=3;
		System.out.println("a%=3 : "+a);
		
		
		
	}

}
