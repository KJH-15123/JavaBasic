package com.kh.chap03_map.model.vo;

public class Snack {
	private String flavor;
	private int calory;
	
	
	public Snack() {
		super();
	}


	public Snack(String flavor, int calory) {
		super();
		this.flavor = flavor;
		this.calory = calory;
	}


	@Override
	public String toString() {
		return " "+flavor + "맛 " + calory+"칼로리";
	}


	public String getFlavor() {
		return flavor;
	}


	public void setFlavor(String flavor) {
		this.flavor = flavor;
	}


	public int getCalory() {
		return calory;
	}


	public void setCalory(int calory) {
		this.calory = calory;
	}
	
	
	

}
