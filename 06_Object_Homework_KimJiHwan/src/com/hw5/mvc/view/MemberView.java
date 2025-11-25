package com.hw5.mvc.view;

import java.util.Scanner;

import com.hw5.mvc.controller.MemberController;

public class MemberView {
	Scanner sc = new Scanner(System.in);
	MemberController mc = new MemberController();
	
	public MemberView() {
		
	}
	
	public void mainMenu() {

		while(true){
			System.out.println("아이디 입력 : ");
			String id = sc.next();
			
			System.out.println("비밀번호 입력 : ");
			String pwd = sc.next();
			
			int result = mc.login(id, pwd);
			
			if (result == 1) {
				break;
			} else {
				System.out.println("없는 계정입니다. 다시 입력 : ");
			}
		}
		sc.nextLine();
		while(true) {
			System.out.println("=== 회원 프로그램 ===");
			System.out.println("1. 내 정보 보기");
			System.out.println("2. 내 나이 조회하기");
			System.out.println("3. 키 수정하기");
			System.out.println("9. 프로그램 종료하기");
			System.out.println("메뉴 번호 선택");
			
			int inputNum =Integer.parseInt(sc.nextLine().trim());
					
			switch(inputNum) {
			case 1 :
				mc.readInfo();
				System.out.println("이름 : "+mc.readInfo().getMemberName());
				System.out.println("시민번호 : "+mc.readInfo().getCitizenNo());
				System.out.println("키 : "+mc.readInfo().getHeight());
				break;
			case 2 : System.out.println("나이 : " +mc.readAge());break;
			case 3 : updateHeight();break;
			case 9 : System.out.println("프로그램을 종료합니다.");return;
			default : System.out.println("이거 작동하나? return에 막힐거 같은데");
			}
		}
		
	}
	
	public void updateHeight() {
		
		System.out.println("수정할 키 : ");
		
		double height = 0;
		try {
		height = sc.nextDouble();
		} catch(Exception e) {
			System.out.println("오류!숫자를 입력해주세요");
		}
		sc.nextLine();
		mc.updateHeight(height);
		
	}

}
