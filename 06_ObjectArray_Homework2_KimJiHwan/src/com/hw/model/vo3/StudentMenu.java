package com.hw.model.vo3;

import java.util.Iterator;

public class StudentMenu {

	StudentController ssm = new StudentController();
	
	public StudentMenu() {
		
		System.out.println("===== 학생 정보 출력 =====");
		
		Student[] stu = ssm.printStudent();
			
		for (int i = 0; i < stu.length; i++) {
			System.out.println(stu[i].information());
		}
		
		
		System.out.println("===== 학생 성적 출력 =====");
		
		double[] d = ssm.avgScore();
		System.out.println("점수 합계 : "+d[0]);
		System.out.println("점수 평균 : "+d[1]);

		
		//ssm.avgScore(); double 배열
		
		System.out.println("===== 학생 결과 출력 =====");
		
		//System.out.println(ssm.printStudent().length); 5개를 뜻함
		
	
		for (int i = 0; i < ssm.printStudent().length; i++) {
			
			if(stu[i].getScore()<ssm.CUT_LINE) {
				System.out.println(stu[i].getName()+"학생은 재시험대상입니다.");
			} else {
				System.out.println(stu[i].getName()+"학생은 통과입니다.");
			}
		}
		
		
		
	}
}
