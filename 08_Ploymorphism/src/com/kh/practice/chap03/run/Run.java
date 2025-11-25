package com.kh.practice.chap03.run;

import com.kh.practice.chap03.control.PhoneController;

public class Run {
	
	public static void main(String[]args) {
		
		PhoneController pc = new PhoneController();
		
		String[] s = pc.method();
		
		for (int i = 0; i < s.length; i++) {
			System.out.println(s[i]);
			System.out.println("");
		}
	}

}
