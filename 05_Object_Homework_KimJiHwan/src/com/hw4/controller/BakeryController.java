package com.hw4.controller;

import com.hw4.model.vo.Bread;
import com.hw4.model.vo.Member;

public class BakeryController {
	public static final int BUY_OK = 1;
	public static final int BUY_CAL_OVER = 2;
	public static final int BUY_MONEY_SHORT = 3;
	public static final int BUY_BOTH_ISSUE = 4;
	public static final int BUY_INVALID = 0;


	private Member mem = new Member("홍길동",10000,'M');
	private Bread br1 = new Bread("소라빵", 1800, 410); 
	private Bread br2 = new Bread("단팥빵", 2000, 500); 
	private Bread br3 = new Bread("샌드위치", 4500, 450);

	public BakeryController() {
		
	}
	
	public Member selectMem() {

		return mem;
	}
	
	public Bread searchBread(String search) {
		
		if(search.equals("소라빵")) {
			return br1;
			
		} else if(search.equals("단팥빵")) {
			return br2;
			
		} else if(search.equals("샌드위치")) {
			return br3;
		} else {
			return null;
		}
		
	}
	
	public int buyBread(int num) {
		
		int result = 0;
		
		Bread select = null;
		
		switch(num) {
		case 1 : select = br1;break;
		case 2 : select = br2;break;
		case 3 : select = br3;break;
		default :
			return BUY_INVALID;
		}
		
		int sPrice = select.getPrice();
		int sCal = select.getCalory();
		int mMoney = mem.getMoney();
		int mMeta = mem.getMetabolism();
		
		
		if(sPrice<=mMoney&&sCal<=mMeta) {
			result =BUY_OK;
			mem.setMoney(mMoney-sPrice);
			mem.setMetabolism(mMeta-sCal);
		} else if(mMoney>=sPrice&&mMeta<sCal) {
			result = BUY_CAL_OVER;
		} else if(mMoney<=sPrice&&mMeta>sCal) {
			result = BUY_MONEY_SHORT;
		} else {
			result =BUY_BOTH_ISSUE;
		}
		
		return result;
	}
}
