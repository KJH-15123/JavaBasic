package com.kh.operater;
import java.util.Scanner;

public class G_Triple {
	
	/*
	 * 삼항 연산자
	 * 피연산자가 3개
	 * 조건식 형태로 사용된다.
	 * - 조건식이란 결과값에 따라서 연산을 처리하는 방식
	 * 
	 * [표현법]
	 * 조건식 ? 조건식이 true일 경우 실행할 수식 : 조건식이 false 일 경우 실행할 수식;
	 * 
	 * - 중첩도 가능하지만 중첩이 많아질수록 가독성이 떨어지기에 금지한다.
	 * */
	
	public void method1() {
		//사용자가 입력한 값이 양수인지 아닌지 판별하고 결과를 출력해보기
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수 입력 : ");
		int num = sc.nextInt();
	
		// 조건식의 결과값이 참이면 앞, 거짓이라면 뒤의 값이 담기게 된다.
		
		String result = (0 < num)? "양수입니다." : "음수입니다.";
		System.out.printf("%d는 %s 입니다.", num,result);
		
		sc.close();
	}
	
	public void method2() {
		//짝수 홀수 판별
		//입력값을 받아서 짝수라면 짝수입니다. 홀수라면 홀수입니다. 또는 0 입니다 출력
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("숫자를 입력하세요");
		int num;
		num = sc.nextInt();
		
		String result;
		result = (num % 2 != 0)? "홀수입니다." : ((num == 0)?"0":"짝수");
		
		System.out.printf("%d는 %s 입니다%n",num,result);

		
		
		sc.close();
	}
	
	public void method3() {
		//중첩 삼항 연산자로 입력받은 수가 양수,음수,0인지 판별하기
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("숫자를 입력하세요");
		
		int num = sc.nextInt();
		
		String result = num > 0? "양수입니다" : num ==0 ? "0입니다.": "음수입니다.";
		
		System.out.println(result);
		
		
		sc.close();
	
		
	}

}
