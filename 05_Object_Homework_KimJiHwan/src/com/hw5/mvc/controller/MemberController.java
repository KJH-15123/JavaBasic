package com.hw5.mvc.controller;

import com.hw5.mvc.model.vo.Member;

public class MemberController {
	
	private Member mem = new Member("admin","1234","홍길동","901022-1562334",163.0);
	
	public MemberController() {
		
	}
	
	public int login(String id, String pwd) {
			
		if(id.equals(mem.getMemberId())&&pwd.equals(mem.getMemberPwd())) {
			return 1;
		} else {
			return 0;
		}

	}
	
	public Member readInfo() {
		return mem;
	}
	
	public int readAge() {
		
		String year = mem.getCitizenNo().substring(0, 2);
		
		int age = 25-Integer.parseInt(year);
		
		if (Integer.parseInt(year)<=25) {
			age = 25-Integer.parseInt(year);
		} else {
			age = 25 + 100 -Integer.parseInt(year);
		}
		
		
		return age;
	}
	
	public void updateHeight(double height) {
		
		mem.setHeight(height);
		
		
	}
	
}
