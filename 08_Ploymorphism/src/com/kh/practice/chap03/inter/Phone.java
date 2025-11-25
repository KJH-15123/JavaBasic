package com.kh.practice.chap03.inter;

public interface Phone {
	
	public static char[] NUMBERPAD = new char[]{
		'1','2','3','3','4','5','6','7','8','9','*','0','#'};
	
	public abstract String makeCall();
	public abstract String takeCall();

}
