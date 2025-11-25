package com.hw2.run;

import com.hw2.model.vo.Book;

public class BookTest {

	public static void main(String[] args) {

		Book book = new Book();
		
		Book book2 = new Book("자바의정석", 20000 , 0.2 ,"윤상섭");
		
		book.information();
		book2.information();
		
		System.out.println("=============================");
		System.out.println("수정된 결과 확인");
		book.setter("c언어", 30000 , 0.1 ,"홍길동");
		book.information();
		
		System.out.println("=============================");
		
		

		
		
		
		
		
		
		System.out.println("도서명 = "+ book.gettertitle());
		System.out.println("할인된 가격 = "+book.getterP());
		System.out.println("도서명 = "+book2.gettertitle());
		System.out.println("할인된 가격 = "+book2.getterP());
	}

}
