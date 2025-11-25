package com.kh.chap01.Poly.hw.run;

import java.util.Scanner;

import com.kh.chap01.Poly.hw.model.vo.Employee;
import com.kh.chap01.Poly.hw.model.vo.Person;
import com.kh.chap01.Poly.hw.model.vo.Student;

public class Run {
	static Scanner sc = new Scanner(System.in);

	// Person 객체 배열 10 크기로 생성 후
	// 사용자에게 1. 사원 2. 학생 선택받고
	// 해당 타입의 객체에 필요한 데이터를 입력받아 객체 생성하여
	// 객체배열 인덱스에 넣고
	// n을 입력받으면 그만 입력하기

	public static void main(String[] args) {

		int count = 0;
		Person[] p = new Person[10];
		String name = "";
		int age = 0;
		double height = 0;
		double weight = 0;
		int salary = 0;
		String dept = "";
		int grade = 0;
		String major = "";

		while (true) {
			if (count < 10) {
				System.out.println("현재 사용자 수 : " + count + "/" + "10");
				System.out.println("== 입력하려는 사용자 선택 ==");
				System.out.println("1. 사원");
				System.out.println("2. 학생");
				System.out.println("3. 사용자 리스트 보기");
				System.out.println("번호로 선택 : ");

				int input = sc.nextInt();

				if (input == 1 || input == 2) {
					System.out.println("이름 : ");
					name = sc.next();
					System.out.println("나이 : ");
					age = sc.nextInt();
					System.out.println("키 : ");
					height = sc.nextDouble();
					System.out.println("몸무게 : ");
					weight = sc.nextDouble();

				}
				switch (input) {
				case 1:
					System.out.println("급여 : ");
					salary = sc.nextInt();
					System.out.println("부서 : ");
					sc.next();
					dept = sc.nextLine();
					break;
				case 2:
					System.out.println("학년 : ");
					grade = sc.nextInt();
					System.out.println("전공 : ");
					major = sc.next();
					break;
				case 3:
					break;
				default:
					System.out.println("잘못된 번호 입력");
					continue;
				}

				for (int i = 0; i < p.length; i++) {

					if (p[i] == null && input == 1) {
						p[i] = new Employee(name, age, height, weight, salary, dept);
						count++;
						break;
					}

					if (p[i] == null && input == 2) {
						p[i] = new Student(name, age, height, weight, grade, major);
						count++;
						break;
					}
					
					
					if (p[i] != null && input == 3) {
						System.out.println(p[i].information());
						
					}

				}

			} else {
				System.out.println("사용자가 이미 꽉 찼습니다.");
				return;
			}
		}

	}

}
