package com.hw1.run;

import java.util.Scanner;

import com.hw1.model.vo.Employee;
import com.hw1.model.vo.Student;

public class Run {

	public static void main(String[] args) {

		Student[] sArr = new Student[3];

		sArr[0] = new Student("홍길동", 20, 178.2, 70.0, 1, "정보시스템공학과");
		sArr[1] = new Student("김말똥", 21, 186.3, 80.0, 2, "경영학과");
		sArr[2] = new Student("강개순", 23, 167.0, 45.0, 4, "정보통신공학과");

		for (int i = 0; i < sArr.length; i++) {
			System.out.println(sArr[i].information());
		}

		System.out.println("=========================");

		Employee[] eArr = new Employee[10];
		Scanner sc = new Scanner(System.in);

		int count = 0; // 몇명의 직원이 있는지, 어디에 직원정보를 넣을지 정하는 변수

		while (true) {
			System.out.println("사원을 추가하시겠습니까? (y/n)");
			String answer = sc.nextLine();
			System.out.println(answer);

			//int res;
			//res = answer.toLowerCase().equals("y")? 1 : 2; //재미로 써봄

			if (answer.equalsIgnoreCase("y") && count < eArr.length) {
				System.out.println("이름 : ");
				String name = sc.nextLine();

				System.out.println("나이 : ");
				int age = sc.nextInt();

				System.out.println("키 : ");
				double height = sc.nextDouble();

				System.out.println("몸무게 : ");
				double weight = sc.nextDouble();

				System.out.println("급여 : ");
				int salary = sc.nextInt();

				System.out.println("부서 : ");
				sc.nextLine();
				String dept = sc.nextLine();

				eArr[count++] = new Employee(name, age, height, weight, salary, dept);
			} else {
				break;
			}

		}
		
		for (int i = 0; i < count; i++) {

			System.out.println(eArr[i].information());
		}

	}

}
