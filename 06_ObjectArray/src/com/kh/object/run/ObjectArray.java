package com.kh.object.run;

import com.kh.object.model.vo.Book;

public class ObjectArray {

	public static void main(String[] args) {
		Book[] bookArr = new Book[3];
		
		System.out.println(bookArr);
		System.out.println(bookArr[0]);
		
		//객체 배열이의 각 인덱스 위치에는 선언할때 작성한 클래스 자료형으로 만든 객체가 들어간다
		bookArr[0] = new Book("일번책","일번출판사","김일번");
		bookArr[1] = new Book("이번책","이번출판사","김이번");
		bookArr[2] = new Book("삼번책","삼번출판사","김삼번");
		
		System.out.println(bookArr[0]);
		System.out.println(bookArr[0].information());
		

	}

}
