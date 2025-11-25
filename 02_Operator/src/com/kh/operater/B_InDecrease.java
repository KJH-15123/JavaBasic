package com.kh.operater;

public class B_InDecrease {
	
	/*증감 연산자 : 단항 연산자로 한번에 1씩 증가하거나 1씩 감소하는 연산자
	 *먼저 증감을 수행할 것인지 나중에 증감을 수행할 것인지 연산자의 위치에 따라 결정된다.
	 *[표현법]
	 *++ : 피연산자의 값을 1 증가시키는 연산자
	 *-- : 피연산자의 값을 1 감소시키는 연산자
	 *
	 *증감 연산자의 위치
	 *전위 연산 : ++값, --값 (먼저 증감한 뒤 다른 연산처리 수행)
	 *후위 연산 : 값++, 값-- (다른 연산 처리 후 증감 수행)
	 * */

	//후위 연산
	public void method1() {
		
		int num = 10;
		System.out.println("num : "+num);
		num++;
		System.out.println("num : "+num);
		num--;
		System.out.println("num : "+num);
		

		
		
	}
	
	//후위 연산
	
public void method2() {
	int a =10;
	int b =a++;
	
	System.out.println("a: "+a);
	System.out.println("b: "+b);
	
	int c = 20;
	int d = c--;
	System.out.println("c : "+c);
	System.out.println("d : "+d);
}

public void method3() {
	int a =10;
	int b =++a;
	
	System.out.println("a: "+a);
	System.out.println("b: "+b);
	
	int c = 20;
	int d = --c;
	System.out.println("c : "+c);
	System.out.println("d : "+d);
}
	

//증감 연산자 풀어 사용해보기
	public void method4() {
		//전위 연산
		int a =10;
		int b = ++a;
		//++a; (단항 연산자 이기에 이항 연산자보다 빠르게 적용한다.)
		//int b =a;
		
		int c =20;
		int d =--c;
		
		System.out.printf("a : %d\na : %d\na : %d\na : %d",a,b,c,d);
	}

	
	public void method5() {
		int a = 10;
		int b = 20;
		
		System.out.println("a++ : "+ a++);
		System.out.println("a-- : "+ a--);
		System.out.println("++b : "+ ++b);
		System.out.println("--b : "+ --b);
		
	}
}
