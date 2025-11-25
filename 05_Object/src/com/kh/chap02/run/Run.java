package com.kh.chap02.run;

//import java.util.Scanner;

import com.kh.chap02.encapsulation.model.vo.Student;

public class Run {
	
	public static void main(String[]args) {
		//Scanner sc = new Scanner(System.in);
		
		Student[] students = new Student[100];
		
		for (int i = 0; i < students.length; i++) {
			students[i] = new Student();
		}
		
		students[0].input();
		students[0].info();
		
		students[1].input();
		students[1].info();

		//sc.close();
	}

}
