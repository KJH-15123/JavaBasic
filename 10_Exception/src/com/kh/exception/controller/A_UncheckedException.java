package com.kh.exception.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.InputMismatchException;
import java.util.Scanner;

public class A_UncheckedException {

	/*
	 * RuntimeException 프로그램 실행 중 발생하는 예외
	 * 
	 * - ArrayIndexOutOfBoundsException : 배열의 인덱스를 벗어난 접근을 할 때 발생 -
	 * NegativeArraySizeException : 배열의 크기를 음수로 지정했을 때 발생 - ClassCastException : 클래스
	 * 형변환을 잘못하였을 경우 발생 - NullPointerException : null을 참조하려고 하는 경우 발생
	 */

	private Scanner sc = new Scanner(System.in);

	public void method01() {
		// 사용자에게 두개의 정수 값을 입력받아 나눈기 결과를 출력하는 프로그램을 작성해보기
		// 0으로 나누는 경우 발생하는 예외 막아보기

		System.out.println("정수 1 입력 : ");
		int num1 = sc.nextInt();
		System.out.println("정수 2 입력 : ");
		int num2 = sc.nextInt();

		// 정수 2를 0으로 입력하지 못하도록 처리
		// 0으로 입력한 경우 나누기 처리를 하지 않도록 조건 처리

		if (num2 == 0) {
			System.out.println("0으로 나눌 수 없습니다.");
		} else {
			int result = num1 / num2;
			System.out.println(num1 + " / " + num2 + "=" + result);
		}
		System.out.println("프로그램 종료");
	}

	public void method02() {
		System.out.println("배열의 크기를 입력해주세요 : ");

		int size = sc.nextInt();

		// 조건을 음수로 입력받지 않도록 처리하기
		if (0 < size) {

			// NegativeArraySizeException 발생 가능
			int[] arr = new int[size];

			// ArrayIndexOutOfBoundsException 발생 가능
			for (int i = 0; i < arr.length; i++) {
				arr[i] = i;
			}

			System.out.println("찾으시는 인덱스 위치를 입력하세요 : ");
			int index = sc.nextInt();

			// 입력받은 인덱스가 배열의 크기를 벗어나지 않도록 조건 처리
			if (0 <= index && index < arr.length) {

				System.out.println("찾으시는 인덱스 위치에 담긴 값은 " + arr[index] + "입니다.");
			} else {
				System.out.println("배열의 크기를 벗어난 접근입니다.");
			}
		} else {
			System.out.println("배열의 크기를 잘못 입력하셨습니다.");
		}
	}

	// 위에 상황들을 예외처리를 통해 해결해보기
	// try - catch

	public void method03() {
		/*
		 * 표현법 try{ 예외가 발생할 수 있는 구문 } catch (예외클래스명 참조변수){ 해당 예외가 발생한 경우 동작할 구문 }
		 */

		// 사용자에게 두개의 정수 값을 입력받아 나눈기 결과를 출력하는 프로그램을 작성해보기
		// 0으로 나누는 경우 발생하는 예외 막아보기

		System.out.println("정수 1 입력 : ");
		int num1 = sc.nextInt();
		System.out.println("정수 2 입력 : ");
		int num2 = sc.nextInt();

		// 정수 2를 0으로 입력하지 못하도록 처리
		// 0으로 입력한 경우 나누기 처리를 하지 않도록 조건 처리

		try { // 예외가 발생할 수 있는 구문들 작성 위치
			int result = num1 / num2;
			System.out.println(num1 + " / " + num2 + "=" + result);

		} catch (ArithmeticException e) { // try구문안에서 발생한 예외에 대한 처리 구문
			System.out.println("0으로 나눌 수 없습니다.");
			// 참조변수 이용하여 예외메시지 확인하기
			// 예외처리 했지만 예외 클래스 및 예외 상황 확인하고 싶은 경우 사용
			e.printStackTrace();
		}

		System.out.println("프로그램 종료");
	}

	public void method04() {
		// 예외 상황이 여러개인 경우에 대한 try-catch 처리
		// 사용자가 스캐너 입력을 다른 자료형으로 한 경우데 대한 예외 처리
		// InputMismatchException

		// try구문안에서 예외가 발생시 try영역의 나머지 구문은 수행되지 않고
		// 해당 예외에 대한 처리가 되어있는 catch블럭으로 이동하게 된다.

		try { // 예외가 발생할 수 있는 구문들 작성 위치
			System.out.println("배열의 크기를 입력해주세요 : ");
			System.out.println("정수 1 입력 : ");
			int num1 = sc.nextInt();
			System.out.println("정수 2 입력 : ");
			int num2 = sc.nextInt();

			// 정수 2를 0으로 입력하지 못하도록 처리
			// 0으로 입력한 경우 나누기 처리를 하지 않도록 조건 처리

			int result = num1 / num2;
			System.out.println(num1 + " / " + num2 + "=" + result);

		} catch (InputMismatchException e) { // try구문안에서 발생한 예외에 대한 처리 구문
			System.out.println("정수만 입력해주세요!");
		} catch (ArithmeticException e) {

			System.out.println("0으로 나눌 수 없습니다.");
			// 참조변수 이용하여 예외메시지 확인하기
			// 예외처리 했지만 예외 클래스 및 예외 상황 확인하고 싶은 경우 사용

		}

		System.out.println("프로그램 종료");

	}

	// method02에서 진행한 코드를 try-catch 구문으로 바꿔보기
	// 예외 모두 처리하기
	// 처리 구문은 원하는 출력 메시지를 출력하기

	public void method05() {

		try {
			System.out.println("배열의 크기를 입력해주세요 : ");
			int size = sc.nextInt();

			// 조건을 음수로 입력받지 않도록 처리하기

			// NegativeArraySizeException 발생 가능
			int[] arr = new int[size];

			// ArrayIndexOutOfBoundsException 발생 가능
			for (int i = 0; i < arr.length; i++) {
				arr[i] = i;
			}

			System.out.println("찾으시는 인덱스 위치를 입력하세요 : ");
			int index = sc.nextInt();

			// 입력받은 인덱스가 배열의 크기를 벗어나지 않도록 조건 처리

			System.out.println("찾으시는 인덱스 위치에 담긴 값은 " + arr[index] + "입니다.");
		} catch (NegativeArraySizeException e) {
			System.out.println("배열의 크기는 양수여야 합니다.");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("배열의 크기를 벗어난 접근입니다.");
		} catch (InputMismatchException e) {
			System.out.println("정수를 입력해야 합니다.");
		}

		System.out.println("프로그램 종료");
	}

	// 예외 통합처리
	public void method06() {
		try {
			System.out.println("배열의 크기를 입력해주세요 : ");
			int size = sc.nextInt();

			// 조건을 음수로 입력받지 않도록 처리하기

			// NegativeArraySizeException 발생 가능
			int[] arr = new int[size];

			// ArrayIndexOutOfBoundsException 발생 가능
			for (int i = 0; i < arr.length; i++) {
				arr[i] = i;
			}

			System.out.println("찾으시는 인덱스 위치를 입력하세요 : ");
			int index = sc.nextInt();

			// 입력받은 인덱스가 배열의 크기를 벗어나지 않도록 조건 처리

			System.out.println("찾으시는 인덱스 위치에 담긴 값은 " + arr[index] + "입니다.");
		} catch (NegativeArraySizeException e) {
			System.out.println("배열의 크기는 양수여야 합니다.");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("배열의 크기를 벗어난 접근입니다.");
		} catch (InputMismatchException e) {
			System.out.println("정수를 입력해야 합니다.");
		}

		System.out.println("프로그램 종료");

	}

	/*
	 * 작은 범위의 에외 catch 블럭은 위에 큰 범위의 예외 catck블럭이 있을 때 닿을 수 없기 때문에오류가 발생한다. 더 작은 범위의
	 * 예외 catch블럭을 상단에 작성하고 더 넓은 범위의 catch블럭을 하단에 작성하여야 한다. (다형성)
	 */
	public void method07() {

		try {
			System.out.println("정수 1 입력 : ");
			int num1 = sc.nextInt();
			System.out.println("정수 2 입력 : ");
			int num2 = sc.nextInt();

			int result = num1 / num2;
			System.out.println(num1 + " / " + num2 + "=" + result);
			int[] arr = new int[num1 - num2];
		} catch (Exception e) {
			e.printStackTrace(); // 예외 메시지 확인
		}
		System.out.println("프로그램 종료");
	}

	// try 영역 내에서 예외가 발생해도 꼭 실행되어야 하는 구분이 있다면
	// finally 구문에 작성하도록 한다.

	/*
	 * [표현법] try{ } catch(){ } finally{ }
	 */
	public void method08() {

		try {
			System.out.println("배열의 크기를 입력해주세요 : ");

			int size = sc.nextInt();

			// 조건을 음수로 입력받지 않도록 처리하기
			int[] arr = new int[size];

			// ArrayIndexOutOfBoundsException 발생 가능
			for (int i = 0; i < arr.length; i++) {
				arr[i] = i;
			}

			System.out.println("찾으시는 인덱스 위치를 입력하세요 : ");
			int index = sc.nextInt();

			// 입력받은 인덱스가 배열의 크기를 벗어나지 않도록 조건 처리

			System.out.println("찾으시는 인덱스 위치에 담긴 값은 " + arr[index] + "입니다.");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("배열 크기를 벗어난 접근");
		} catch (NegativeArraySizeException e) {
			System.out.println("배열의 크기를 잘못 입력하셨습니다.");
		} catch (Exception e) {
			System.out.println("예외 발생!");
			e.printStackTrace();
			return; // return구문이 있어도 finally는 동작
		} finally {
			// 예외 발생 여부 상관없이 동작하는 구문
			System.out.println("finally구문 동작");

		}

		System.out.println("프로그램 종료");

	}

	// 예외를 발생시키고 상위 메서드로 전달하기 throws
	public void method09() throws NegativeArraySizeException {

		System.out.println("메서드 9번 호출");
		int[] arr = new int[-5];
	}

	// checkedException인 경우에 예외를 처리해야 한다.
	// 이때 throw로 전달해보기
	public void method10() {
		// 의도적으로 예외객체 생성시켜 예외 발생하기(테스트 목적)
		throw new InputMismatchException(); // 예외객체 생성

	}

	public void method11() throws InputMismatchException {
		System.out.println("메서드 11번 호출");
		method10();
	}

	public void method12() throws IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("문자열을 입력해주세요 : ");

		String str = br.readLine();

		System.out.println(str);

	}
	
	public void method13() throws IOException {
		//위에 작성한 checkedException 예시 메서드 호출해보기 (throws됨)
		//checkedException은 예외처리가 되어야 하기 때문에 throws된 메서드를 호출하는 위치에서
		//다시 예외가 발생한다.
		method12();
	}
	
	public void method14() throws IOException {
		
		//checkedException은 객체 생성으로 예외 발생시
		//throw로 처리(최종적으론 try catch로 해결)
		throw new IOException();
	}

}
