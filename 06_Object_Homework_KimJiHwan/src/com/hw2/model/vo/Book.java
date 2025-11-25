package com.hw2.model.vo;

public class Book {
	private String title;
	private int price;
	private double discountRate;
	private String author;
	
	public Book() {
	}
	
	public Book(String title,int price, double discountRate,
					String author) {
		
		this.title = title;
		this.price = price;
		this.discountRate = discountRate;
		this.author = author;
		
	}
	
	public void information() {
		System.out.println(title+ "   " + price+ "   "
							+ discountRate+ "   " + author);
		
		
	}
	
	public void setter(String title,int price, double discountRate,
					String author) {
		
		this.title = title;
		this.price = price;
		this.discountRate = discountRate;
		this.author = author;
	}
	
	public int getterP() {
		
		double price2;
		price2 = price *(1-discountRate);
		return (int)price2;
	}
	
	public String gettertitle() {
		return title;
	}
	
	public String getterauthor() {
		return author;
	}

	public int getterprice() {
		return price;
	}

	
}


