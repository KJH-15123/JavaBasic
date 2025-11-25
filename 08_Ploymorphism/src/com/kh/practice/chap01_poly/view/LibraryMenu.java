package com.kh.practice.chap01_poly.view;

import java.util.Scanner;

import com.kh.practice.chap01_poly.controller.LibraryController;
import com.kh.practice.chap01_poly.model.vo.Book;
import com.kh.practice.chap01_poly.model.vo.Member;

public class LibraryMenu {

	LibraryController lc = new LibraryController();
	Scanner sc = new Scanner(System.in);

	public void mainMenu() {

		System.out.println("회원 등록을 시작합니다.");
		System.out.println("이름 : ");
		String name = sc.next();
		System.out.println("나이 : ");
		int age = sc.nextInt();
		System.out.println("성별(m/f) : ");
		char gender = sc.next().charAt(0);

		Member memN = new Member(name, age, gender);

		lc.insertMember(memN);

		// 무한
		while (true) {
			System.out.println("==== 메뉴 ====");
			System.out.println("1. 마이페이지");
			System.out.println("2. 도서 전체 조회");
			System.out.println("3. 도서 검색");
			System.out.println("4. 도서 대여하기");
			System.out.println("9. 프로그램 종료하기");
			System.out.println("메뉴 번호 : ");

			int input = sc.nextInt();
			switch (input) {
			case 1:
				System.out.println(lc.myInfo().toString());
				break;
			case 2:
				selectAll();
				break;
			case 3:
				searchBook();
				break;
			case 4:
				rentBook();
				break;
			case 9:
				System.out.println("프로그램을 종료합니다.");
				return;
			default:
				System.out.println("오류!");
			}
		}
	}

	public void selectAll() {

		Book[] bList = lc.selectAll();
		for (int i = 0; i < bList.length; i++) {

			if (bList != null) {
				System.out.print(i + "번 도서 ");
				System.out.println(bList[i].toString());
			}
		}

	}

	public void searchBook() {
		System.out.println("검색학 제목 키워드 : ");
		String key = sc.next();
		
		Book[] searchList =  lc.searchBook(key);
		
		//System.out.println(searchList[0].toString());
		
		
		for (int i = 0; i < searchList.length; i++) {
			if(searchList[i]!=null) {
				System.out.println(searchList[i].toString());
			}
		}


	}

	public void rentBook() {
		
		selectAll();

		System.out.println("대여할 도서 번호 선택 : ");
		
		int input = sc.nextInt();

		int result = lc.rentBook(input);

		switch (result) {
		case 0:
			System.out.println("성공적으로 대여되었습니다.");break;
		case 1:
			System.out.println("나이 제한으로 대여 불가능입니다.");break;
		case 2:
			System.out.println("성공적으로 대여되었습니다. 요리학원 쿠폰이 발급되었으니 마이페이지에서 확인하세요.");break;
		default:
			System.out.println("오류!");
		}
		

	}

}
