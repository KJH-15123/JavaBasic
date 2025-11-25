package com.kh.object.model.vo;

import java.util.Scanner;

public class BookController {

	Scanner sc = new Scanner(System.in);
	Book[] book = new Book[3];

	public void bookArrayTest1() {


		for (int i = 0; i < book.length; i++) {

			book[i] = new Book();

			System.out.println("===" + (i + 1) + "번 책을 등록합니다. ===");

			System.out.println(i + 1 + "번책의 이름 :");

			book[i].setTitle(sc.nextLine().trim());

			System.out.println(i + 1 + "번책의 출판사 :");

			// sysout //sysout두개를 만들면 이 자리는 됨. 위 코드랑 충돌나는건 아닌듯?

			// sysout //ctrl+space로 만드는게 이 자리만 안됨. 아래 줄이랑 충돌이 나나?

			book[i].setPublisher(sc.nextLine().trim());

			System.out.println(i + 1 + "번책의 저자 :");

			// sysout //여기도 안되네

			book[i].setAuthor(sc.nextLine().trim());
			
			System.out.println(i + 1 + "번책의 가격 :");

			// sysout //여기도 안되네

			book[i].setPrice(Integer.parseInt(sc.nextLine().trim()));

			System.out.println(book[i].shortInfo());

		}

	}

	public void bookArrayTest2() {

		Book[][] book = new Book[3][];

		for (int i = 0; i < book.length; i++) {

			book[i] = new Book[2];

			for (int j = 0; j < book[i].length; j++) {

				book[i][j] = new Book("감자" + i, "고구마" + j, "오렌지" + j);

				System.out.print(book[i][j].shortInfo() + " ");

			}

			System.out.println();

		}

	}

	
	public void bookPriceSearch() {
		
		System.out.println("찾으려는 책 제목 : ");
		
		String search = sc.nextLine();
		
		int index = -1; //인덱스에서 나올 수 없는 값
		
		Book selected = null;//찾은 객체 주소값담을 참조변수
		
		for (int i = 0; i < book.length; i++) {
			
			if(search.equals(book[i].getTitle())) {
				System.out.println("가격은 : " +book[i].getPrice());
				index = i; //인덱스로 찾기
				selected = book[i];
			}
			
		}
		
		System.out.println("==== 객체 주소값 대입으로 찾은 결과  ====");
		if(index != -1) {
		System.out.println("저자 : "+book[index].getAuthor());
		}
		if(selected != null) {
		System.out.println("저자 : "+selected.getAuthor());
		}
	}
}