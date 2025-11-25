package com.kh.chap01.example;
import java.util.Scanner;

public class H_Ex {

	public void method1() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("메뉴를 보시겠습니까?");
		
		sc.next();
		System.out.println("1. 입력");
		System.out.println("2. 수정");
		System.out.println("3. 조회");
		System.out.println("4. 삭제");
		System.out.println("7. 종료");
		System.out.println("메뉴 번호를 입력하세요");
		
		switch(sc.nextInt()) {
		case 1 : System.out.println("입력 메뉴 입니다."); break;
		case 2 : System.out.println("수정 메뉴 입니다."); break;
		case 3 : System.out.println("조회 메뉴 입니다."); break;
		case 4 : System.out.println("삭제 메뉴 입니다."); break;
		case 7 : System.out.println("프로그램이 종료됩니다."); break;
		default : System.out.println("없는 메뉴 입니다.");
		}
		
		
		sc.close();
	}
	
	public void method2() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("정수를 하나 입력해주세요");
		int num1 = sc.nextInt();
		if(num1>0 && num1%2 ==0) {
			System.out.println("짝수다.");
		} else if(num1>0) {
			System.out.println("홀수다.");
		} else if(num1<0) {
			System.out.println("음수입니다. 양수를 입력해주세요");
		}
		
		
		sc.close();
		
	}
	
	public void method3() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("국어 점수 : ");
		int l = sc.nextInt();
		
		System.out.println("영어 점수 : ");
		int e = sc.nextInt();
		
		System.out.println("수학 점수 : ");
		int m = sc.nextInt();
		
		int sum = l + e +m;
		double ave = sum/3.0;
		
		if(l>=40 && e>=40 && m>=40 && ave>=60) {
			System.out.printf("국어 점수 : %d%n",l);
			System.out.printf("영어 점수 : %d%n",e);
			System.out.printf("수학 점수 : %d%n",m);
			System.out.printf("점수 합계 : %d%n",sum);
			System.out.printf("점수 평균 : %.1f%n",ave);
			System.out.println("축하합니다. 합격입니다!%n");
			} else {
			System.out.println("불합격입니다.");
			}
		
		sc.close();
	}
	
	public void method4() {
		Scanner sc = new Scanner(System.in);
		int month = 0;
		
		while(true) {
		System.out.println("몇 월인지 정수로 입력해주세요");
		String input = sc.next();
		
		try {
			month = Integer.parseInt(input);
			
			if (month <1 || month>12) {
				System.out.printf("%s라고 입력하셨습니다.%n오류입니다.다시 입력해주세요.%n",input);
				continue;
			}
			
			
			switch(month) {
				case 1 : case 2 : case 11 : case 12 :
					System.out.println("겨울입니다.");break;
				case 3 : case 4 : case 5 :
					System.out.println("봄입니다.");break;
				case 6 : case 7 : case 8 :
					System.out.println("여름입니다.");break;
				case 9 : case 10 :
					System.out.println("가을입니다.");break;
			}
			break;
			
		} catch(Exception e) {
			
			System.out.printf("%s라고 입력하였습니다.%n다시 입력해주세요%n",input);			
		}
		}
		
		sc.close();
	}
	
	public void method5() {
		Scanner sc = new Scanner(System.in);
		
		String userId = "myId";
		String userPwd = "password12";
		
		System.out.println("아이디 : ");
		String inputId = sc.nextLine();
		
		System.out.println("비밀번호 : ");
		String inputPwd = sc.nextLine();
		
		if(userId.equals(inputId)) {
			if(userPwd.equals(inputPwd)){
				System.out.println("로그인 되었습니다.");		
			} else {
				System.out.println("비밀번호가 일치하지 않습니다.");
			}
		} else {
			System.out.println("아이디가 일치하지 않습니다.");
		}
		sc.close();
	}
	
	public void method6() {
		Scanner sc = new Scanner(System.in);
		System.out.println("권한 목록");
		System.out.println("1. 관리자 \n2. 회원\n3. 비회원");
		
		String auth = sc.nextLine();
		
		switch(auth) {
		case "관리자" : System.out.println("회원관리, 게시글 관리, 게시글 작성, 댓글 작성, 게시글 조회");
		case "회원" : System.out.println("게시글 작성 댓글 작성, 게시글 조회");
		case "비회원" : System.out.println("게시글 조회");
		break;
		default : System.out.println("잘못 입력하셨습니다.");
		}
		
		
		
		sc.close();
	}
	
	public void method6_2() {
		Scanner sc = new Scanner(System.in);
		System.out.println("권한 목록");
		System.out.println("1. 관리자 \n2. 회원\n3. 비회원");
		
		String auth = sc.nextLine();
		
		String func = "";
		
		switch(auth) {
		case "관리자" : func = "회원관리, 게시글 관리, ";
		case "회원" : func = func + "게시글 작성, 댓글 작성, ";
		case "비회원" : func = func + "게시글 조회";
		break;
		default : System.out.println("잘못 입력하셨습니다.");
		}
		
		System.out.println(func);
		
		
		sc.close();
}
	
	public void method7() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("키(m) : ");
		double height = sc.nextDouble();
		
		System.out.println("몸무게(kg) : ");
		double weight = sc.nextDouble();
		
		double bmi = weight / (height*height);
		
		String result = "";
		
		if(bmi<18.5) {
			result = "저체중";
		} else if (bmi <23) {
			result = "정상체중";
		} else if (bmi<25) {
			result = "과체중";
		} else if (bmi<30) {
			result = "비만";
		} else {
			result = "고도비만";
		}
		
		System.out.printf("BMI 지수 : %.2f%n%s",bmi,result);
		
		sc.close();
		
	}
	
	public void method8() {
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			
			System.out.println("정수 계산기");
			
			System.out.println("연산자1 : ");
			int num1 = sc.nextInt();
			
			System.out.println("연산자2 : ");
			int num2 = sc.nextInt();
			
			System.out.println("연산자 입력");
			String op = sc.next();
			
			double result = 0;
			if(num1>0 && num2>0) {
				
				switch(op) {
					case "+" : result = (double)num1 + num2;break;
					case "-" : result = (double)num1 - num2;break;
					case "*" : result = (double)num1 * num2;break;
					case "/" : result = (double)num1 / num2;break;
					case "%" : result = (double)num1 % num2;break;
					default : op = "";
				}
				
				if(!op.equals("")) {
					System.out.printf("%d %s %d = %.2f%n",num1,op,num2,result);
				}
				
			} else {
				System.out.println("잘못 입력하셨습니다. 종료합니다.");
				break;
			}
		}
		
		
		sc.close();
	}
	
	public void method9() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("중간고사 점수 : ");
		int mid = sc.nextInt();
		System.out.println("기말고사 점수 : ");
		int fin = sc.nextInt();
		System.out.println("과제 점수 : ");
		int sub = sc.nextInt();
		System.out.println("출석 회수 : "); //옹 강의 20회
		int ent = sc.nextInt();
		
		double total;
		total = mid*0.2 + fin *0.3 + sub*0.3 + ent;
		
		String result;
		if (total>=70) {
			result = "Pass";
		} else {
			result = "Fail";
		}
		
		
		System.out.printf("중간 고사 점수 : %d%n", mid);
		System.out.printf("기말 고사 점수 : %d%n", fin);
		System.out.printf("과제 점수 : %d%n", sub);
		System.out.printf("출석 회수 : %d%n", ent);

		System.out.println("======== 결과 ========");
		System.out.printf("중간 고사 점수(20) : %.1f%n", mid * 0.2);
		System.out.printf("기말 고사 점수(30) : %.1f%n", fin * 0.3);
		System.out.printf("과제 점수(30) : %.1f%n", sub * 0.3);
		System.out.printf("출석 점수(20) : %.1f%n", ((double) ent / 20) * 20);
		System.out.printf("총점 : %.1f%n", total);
		System.out.printf("결과 : %s%n", result);

		
		
		sc.close();
		
	}
}
