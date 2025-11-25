package com.kh.object.model.vo;

public class Book {

	private String title; // 도서명

	private String publisher; // 출판사

	private String author; // 저자명

	private int price; // 가격

	private double discountRate; // 할인률

	public Book() {

	}

	public Book(String title, String publisher, String author) {

		super();

		this.title = title;

		this.publisher = publisher;

		this.author = author;

	}

	public Book(String title, String publisher, String author, int price, double discountRate) {

		super();

		this.title = title;

		this.publisher = publisher;

		this.author = author;

		this.price = price;

		this.discountRate = discountRate;

	}

	public String information() {

		return "Book [title=" + title + ", publisher=" + publisher + ", author=" + author + ", price=" + price

				+ ", discountRate=" + discountRate + "]";

	}

	public String shortInfo() {

		return "Book [title=" + title + ", publisher=" + publisher + ", author=\" + author + \"]";

	}

	public String getTitle() {

		return title;

	}

	public void setTitle(String title) {

		this.title = title;

	}

	public String getPublisher() {

		return publisher;

	}

	public void setPublisher(String publisher) {

		this.publisher = publisher;

	}

	public String getAuthor() {

		return author;

	}

	public void setAuthor(String author) {

		this.author = author;

	}

	public int getPrice() {

		return price;

	}

	public void setPrice(int price) {

		this.price = price;

	}

	public double getDiscountRate() {

		return discountRate;

	}

	public void setDiscountRate(double discountRate) {

		this.discountRate = discountRate;

	}

}