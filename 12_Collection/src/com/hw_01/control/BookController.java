package com.hw_01.control;

import java.util.ArrayList;
import java.util.Collections;

import com.hw_01.vo.Book;

public class BookController {
	
	ArrayList<Book> list = new ArrayList<>();
	
	public BookController() {
		
		list.add(new Book("자바의 정석","남궁 성","기타",20000));
		list.add(new Book("쉽게 배우는 알고리즘","문병로","기타",15000));
		list.add(new Book("대화의 기술","강보람","인문",17500));
		list.add(new Book("암 정복기","박신우","의료",21000));
	}
	
	public void insertBook(Book bk) {
		list.add(bk);
		
	}
	
	public ArrayList selectList() {
		

		return (ArrayList)list;
	}

	public ArrayList searchBook(String keyWord) {
		
		ArrayList<Book> searchList = new ArrayList<>();
		int num = list.size();
		for (int i = 0; i < num; i++) {
			if(list.get(i).getTitle().contains(keyWord)) {
				searchList.add(list.get(i));
			}
		}
		
		
		return searchList;
	}
	
	public Book deleteBook(String title,String author) {
		
		Book removeBook = null;
		int num = list.size();
		for (int i = 0; i < num; i++) {
			if(list.get(i).getTitle().equals(title)&&
					list.get(i).getAuthor().equals(author)) {

				removeBook = list.remove(i);
				break;
			}
		}
		
		return removeBook;

	}
	
	public int ascBook() {
		
		try {
		Collections.sort(list);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return 1;
	}
}
