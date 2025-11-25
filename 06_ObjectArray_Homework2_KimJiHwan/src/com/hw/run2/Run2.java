package com.hw.run2;

import java.util.Scanner;

import com.hw.model.vo2.Student;

public class Run2 {
	
	static final int numTest = 3; // 총 과목의 갯수

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Student[] students = new Student[10];

		int count = 0;
		
		while(true) {
			
				students[count] = new Student();
				
				try {
					System.out.println("학생 " + (count + 1) + "번의 정보 입력을 시작합니다.");
					System.out.println("학년 : ");
					students[count].setGrade(Integer.parseInt(sc.nextLine().trim()));
					System.out.println("반 : ");
					students[count].setClassroom(Integer.parseInt(sc.nextLine().trim()));
					System.out.println("이름 : ");
					students[count].setName(sc.nextLine().trim());
					System.out.println("국어 점수 : ");
					students[count].setKor(Integer.parseInt(sc.nextLine().trim()));
					System.out.println("영어 점수 : ");
					students[count].setEng(Integer.parseInt(sc.nextLine().trim()));
					System.out.println("수학 점수 : ");
					students[count].setMath(Integer.parseInt(sc.nextLine().trim()));
				} catch(Exception e) {
					System.out.println("정보 입력 오류, 다시 입력해주세요");
					continue;
				}
				
				count++;
				
				System.out.println("계속 입력하시겠습니까?(종료버튼 : n)");
				if (sc.nextLine().trim().equalsIgnoreCase("n")) {
					
					System.out.println("종료했습니다.");
					break;
				} else {
					System.out.println("계속 입력합니다.");
				}
		}

		System.out.println("== 각 학생의 정보 ==");
		for (int i = 0; i < students.length; i++) {
			if(students[i] != null) {
			System.out.println(students[i].information());
			}
		}
		System.out.println("== 각 학생의 평균 점수 ==");
		for (int i = 0; i < students.length; i++) {
			if(students[i] != null) {
			int result = students[i].getEng()+students[i].getKor()+students[i].getMath();
			System.out.println(students[i].getName()+"학생의 평균 점수 : " +result/numTest);
			}
		}
		
	sc.close();

	}

}
