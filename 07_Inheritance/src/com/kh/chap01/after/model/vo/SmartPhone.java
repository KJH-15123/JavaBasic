package com.kh.chap01.after.model.vo;

public class SmartPhone extends Product {


	private String mobileAgency;

	public SmartPhone() {
		
	}



	public SmartPhone(String brand, String pCode, String pName,int price, String mobileAgency) {
		//super(brand,pCode,pName,price);
		
		this.brand = super.getBrand();
		this.pCode = super.getpCode();
		this.pName = super.getpName();
		this.price = super.getPrice();
		this.mobileAgency = mobileAgency;
	}



	public String information() {
		return super.information() +", monileAgency="+ mobileAgency + "]";
	}


	public String getMobileAgency() {
		return mobileAgency;
	}

	public void setMobileAgency(String mobileAgency) {
		this.mobileAgency = mobileAgency;
	}

}
