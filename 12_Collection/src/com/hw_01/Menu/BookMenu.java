package com.hw_01.Menu;

import java.util.ArrayList;
import java.util.Scanner;

import com.hw_01.control.BookController;
import com.hw_01.vo.Book;

public class BookMenu {
	
	Scanner sc = new Scanner(System.in);
	
	BookController bc = new BookController();
	
	
	public void mainMenu() {
		
		while(true) {
			System.out.println("== Welcome KH Library ==");
			System.out.println("****** 메인 메뉴 ******");
			System.out.println("1. 새 도서 추가");
			System.out.println("2. 도서 전체 조회");
			System.out.println("3. 도서 검색 조회");
			System.out.println("4. 도서 삭제");
			System.out.println("5. 도서명 오름차순 정렬");
			System.out.println("9. 종료");
			
			System.out.println("메뉴 번호 선택 : ");
			
			int input=-1;
			try {
			input = sc.nextInt();
			sc.nextLine();
			} catch(Exception e) {
				System.out.println("숫자를 입력해주세요");
				continue;
			}
			
			switch(input) {
			case 1 : insertBook();break;
			case 2 : selectList();break;
			case 3 : searchBook();break;
			case 4 : deleteBook();break;
			case 5 : ascBook();break;
			case 9 : System.out.println("프로그램을 종료합니다.");return;
			default : System.out.println("없는 메뉴잆니다");
			}
		}
		
		
		
	}
	
	public void insertBook() {
		
		System.out.println("도서명 입력 : ");
		String name = sc.nextLine();
		System.out.println("저자명 입력 : ");
		String author = sc.nextLine();
		System.out.println("숫자로 장르 입력 : ");
		System.out.println("1.인문/ 2.자연과학/ 3.의료/ 4.기타");
		int num = sc.nextInt();
		sc.nextLine();
		
		String[] str = new String[4];
		str[0] = "인문";
		str[1] = "자연과학";
		str[2] = "의료";
		str[3] = "기타";
		
		System.out.println("가격 입력 : ");
		int price = sc.nextInt();
		sc.nextLine();
		
		Book book = new Book(name,author,str[num-1],price);
		bc.insertBook(book);
		
	}
	
	public void selectList() {
		
		ArrayList<Book> bookList = bc.selectList();
		
		if(bookList.isEmpty()) {
			System.out.println("존재하는 도서가 없습니다.");
		}else {
			for(Book b : bookList) {
				System.out.println(b);
			}
		}
		
	}
	
	public void searchBook() {
		
		System.out.println("도서명 검색 : ");
		String keyWord = sc.nextLine().trim();
		ArrayList<Book> book = bc.searchBook(keyWord);
		
		if(book.isEmpty()) {
			System.out.println("검색 결과가 없습니다.");
		}else {
			for(Book b : book) {
				System.out.println(b);
			}
		}
		
		
	}
	
	public void deleteBook() {
		
		System.out.println("삭제할 도서명 입력 : ");
		String title = sc.nextLine().trim();
		System.out.println("삭제할 저자명 입력 : ");
		String author = sc.nextLine().trim();
		
		Book book = bc.deleteBook(title, author);
		if(book==null) {
			System.out.println("삭제할 도서를 찾지 못했습니다.");
		} else {
			System.out.println("성공적으로 삭제되었습니다.");
		}
		
	}
	
	public void ascBook() {
		
		int result = bc.ascBook();
		if(result==1) {
			System.out.println("정렬에 성공하였습니다");
		} else {
			System.out.println("정렬에 실패하였습니다.");
		}
	}

}
