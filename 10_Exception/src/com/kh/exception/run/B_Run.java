package com.kh.exception.run;

import java.io.IOException;

import com.kh.exception.controller.B_checkedException;

public class B_Run {
	
	public static void main(String[]args) {
	
	B_checkedException b = new B_checkedException();
	
	
	try {
		b.method02();
	} catch (IOException e) {
		e.printStackTrace();
	}
	

	}
}
