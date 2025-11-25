package com.hw3.controller;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Calendar;
import java.util.Scanner;

import com.hw3.model.vo.Book;

public class BookManager {

	Scanner sc = new Scanner(System.in);

	public BookManager() {

	}

	public void fileSave() { // 객체 배열과 Object스트림으로 파일에 도서정보 저장

		Book[] bk = new Book[5];
		bk[0] = new Book("C언어", "김씨", 10000, setCalendar(2012, 2, 2), 0.1);
		bk[1] = new Book("자바", "이씨", 20000, setCalendar(2013, 3, 3), 0.2);
		bk[2] = new Book("C++", "박씨", 30000, setCalendar(2014, 4, 4), 0.3);
		bk[3] = new Book("넛지", "서씨", 40000, setCalendar(2014, 5, 5), 0.4);
		bk[4] = new Book("개미", "최씨", 50000, setCalendar(2016, 6, 6), 0.5);

		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("BookManager.dat"))) {

			for (Book b : bk) {
				oos.writeObject(b);
			}

		} catch (IOException e) {

			e.printStackTrace();
		}

	}

	public Calendar setCalendar(int year, int month, int date) { // 지정된 날짜의 Calendar형 반환
		Calendar cal = Calendar.getInstance();
		cal.set(year, month, date);

		return cal;
	}

	public void fileRead() { // 파일의 도서정보를 콘솔에 출력함
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("BookManager.dat"))) {
		
		
		Book[] bk = new Book[10];
		for(Book b : bk) {
		b = (Book)ois.readObject();
		System.out.println(b);
		}
		
		int index = 0;
		 
		while(true) {			
			Book b = (Book)ois.readObject();
			System.out.println(b);
			bk[index++] = b;
		}
		
		
		} catch (EOFException e) {
			System.out.println("파일 읽기 완료!");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
