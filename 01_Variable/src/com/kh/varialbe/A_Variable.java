package com.kh.varialbe;

public class A_Variable {
	//변수의 필요성
	//시급과 근무시간을 곱하여 급여를 계산하는 메소드(기능)을 작성해보자
	public void calpay() {
		
		System.out.println("---월급 계산---");
		System.out.println("시급 : 9500원");
		System.out.println("근무 시간 : 6시간");
		System.out.println("근무 일 수 : 8일");
		
		System.out.println("---변수 사용 전---");
		//급여 : 시급x 근무시간 x 근무 일 수
		//000 님의 급여는 000원 입니다. 를 출력해보자
		System.out.println("김지환님의 급여는 456000원 입니다.");
		
		//위 계산 작업을 출력문에 추가하여 계산 시키기
		System.out.println("---출력문 여러개---");
		//출력문 여러개 써서 만들어보기
		System.out.print("김지환님의 급여는 ");
		System.out.print(9500*6*8);
		System.out.println("원 입니다.");
		
		//알바를 하다가 500원을 주웠다. 몰래 주머니에 넣었다.
		//총 갖게되는 급여는?
		//문자열+다른 자료형은 문자열이 되기 때문에 숫자 연산처리가 필요한 경우엔
		//()를 이용하여 우선순위를 높여줘야한다.
		System.out.println("---덧셈 이용---");
		System.out.println("김지환님의 급여는 "+(9500*6*8+500)+"원 입니다.");
	}	
		//변수를 사용해서 만들어보기
	public void calpay2() {
		System.out.println("---변수 사용 후---");
		
		//정수형 자료형 중 기본형인 int 자료형 사용하기(4byte)
		int pay = 9500;
		int time = 6;
		int date =8;
		
		System.out.println("시급 : "+pay+"원");
		System.out.println("근무 시간 : "+time+"시간");
		System.out.println("근무 일 수 : "+date+"일");
		System.out.println("김지환님의 급여는 "+pay*time*date+"원 입니다.");
		/*
		 * 변수를 사용하는 목적
		 * 1. 변수는 우선적으로 값에 의미를 부여하기 때문에 가독성이 증가한다.
		 * 2. 한번 값을 기록 후 필요시에 불러 사용이 가능하다.(재사용성 증가)
		 * 3. 가독성 + 재사용성 : 유지보수 용이
		 * */
	}
	
	// 변수의 선언
	
	public void declareVariable() {
		/*
		 * 변수의 선언
		 * -값을 기록하기 위한 변수를 메모리 공간에 확보하겠다.
		 * [표현법] 자료형 변수명;
		 * 자료형 : 변수의 크기 또는 종류를 나타내는 부분
		 * 변수명 : 변수의 이름을 지정하는 부분
		 * 
		 * 변수를 선언할때 주의 사항
		 * 1. 변수명은 항상 소문자로 시작하고 단어와 단어 구분은 대소문자로 구분한다.(낙타봉표기법)
		 * 2. 같은 영영 (),{} 안에서는 변수명이 중복될 수 없다.
		 * 3. 해당 영역에 선언된 변수는 해당 영역에서만 사용 가능하다.(지역변수 개념)
		 * */
		
		//1. 논리형 자료형 (논리값 : true/false) -1 byte
		boolean flag;
		boolean flag2;
		
		flag = true; //참
		flag2 = false; //거짓
		
		System.out.println("flag에 담긴 값 : " +flag);
		System.out.println("flag2에 답긴 값: "+flag2);
		
		flag = 10<3;
		//판별 용도로 많이 이용
		System.out.println("flag에 담긴 값 : "+flag);
		
		//2. 숫자형 자료형
		//2-1. 정수형 자료형 : 사이즈에 따라서 저장할 수 있는 수의 표현범위가 다르다.
		byte bNum; //1byte
		short sNum; //2byte
		int iNum; //4byte
		long lNum; //8byte
		
		bNum =1;
		sNum =2;
		iNum =4;
		lNum =20000000000l; //int 자료형 표현 범위를 벗어나는(long 범위)경우 L을 붙여 표현
		
		System.out.println("bNum : "+bNum);
		System.out.println("sNum : "+sNum);
		System.out.println("iNUm : "+iNum);
		System.out.println("lNum : "+lNum);
		
		//2-2 실수형 : 사이즈에 따라서 저장할 수 있는 소수점 표현이 다르다.
		float fNum; //4byte
		double dNum; // 8byte
		fNum =0.9f;
		dNum =1.1;
		
		//3. 문자 자료형
		char c; //2byte
		c ='a'; //문자형에는 한글자 표현만 가능하다. ''에 작성해야 한다.
		System.out.println("c : "+c);
		
		//c ='abc' -한글자만 가능
		//c = "c" - 한글자여도 "" 표기는 문자열로 표기됨
		
		c =65; // 아스키 코드표에 등록된 번호에 맞는 문자가 담기게 된다.
		System.out.println("c : "+c);
		
		//4. 문자열 - 참조 자료형
		String str;
		str ="a"; //한글자여도 "" 표기시 문자열이다.
		str =""; //빈 문자열도 표기 가능하다.
		
		System.out.println("str : "+str);
		
		//출력 메소드 3종류 확인해보기 (print,println,printf)
		//1. System.out.print();
		//2. System.out.println();
		//3. System.out.printf("출력하고자 하는 형식", 형식에 들어갈 데이터들);
		
		// %.nf : n번째 자리까지 소수점 표현
		
		//printf를 이용하여 출력해보기
		System.out.printf("정수 : %d, 문자 : %c, 문자열 : %s, 논리값 : %b, 실수 : %.1f", iNum,c,str,flag,dNum);
		
		//printf는 줄바꿈 해주지 않음
		//%.nf는 n번째 소수점 까지 표현한 실수
		
		//상수 : 변수에 값을 초기화 한 뒤 변경할 수 없는 값
	}
		public void constant() {
			//[표현법] final 자료형 상수명;
			//상수 명명 규칙 - 변수와는 다르게 모두 대문자로 작성한다.
			
			//변수를 사용했을 때
			int age =20; //변수 선언과 동시에 초기화
			
			System.out.println("나이는 : "+age);
			
			age =21; //다시 대입
			
			System.out.println("나이는 : "+age);
			
			//상수 이용
			final int AGE =20; //상수명은 모두 대문자로 표기
			
			System.out.println("상수 지정 나이 : "+AGE);
			
			//상수에 다시 대입해보기
			//AGE =21; 오류남
			
			//자바에서 제공하는 Math 클래스에 있는 상수 살펴보기
			System.out.println("Math.PI : "+ Math.PI);
			
			
		}
	
	}

