package com.kh.chap04_constructor.run;

import java.util.Scanner;

import com.kh.chap04_constructor.model.vo.User;

public class Run {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		
//		User user = new User();
//		
//		User user2 = new User("qwe123","pass01","김유저",20,'남');
//		
//		user2.info();
//		
//		//user.info();
//		
//		User user3 = new User("kim4376","rlawlghks","김지환",31,'남');
//		
//		user3.info();
//		
		User user4 = new User("kim50504376","rlawlghks1");
		
		user4.setAge(sc);
		
		user4.setGender(sc);
		
		user4.info();
		
		sc.close();
	}

}
