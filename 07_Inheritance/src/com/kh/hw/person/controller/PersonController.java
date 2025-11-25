package com.kh.hw.person.controller;

import com.kh.hw.person.model.vo.Employee;
import com.kh.hw.person.model.vo.Student;

public class PersonController {

	private Student[] s = new Student[3];

	private Employee[] e = new Employee[10];

//	public PersonController() {
//		s[0] = new Student("강건강",20,178.2,70.0,1,"정보시스템공학과");
//		s[1] = new Student("남나눔",21,186.3,80.0,2,"경영학과");
//		s[2] = new Student("류라라",23,167.0,45.0,4,"정보통신공학과");
//		e[0] = new Employee("박보배",26,180.3,72.0,1000000,"영업부");
//		e[1] = new Employee("숭성실",28,182.0,76.0,2000000,"기획부");
//		}
	
	public int[] personCount() {

		int counts = 0; // 입력된 학생 수
		int counte = 0;

		for (int i = 0; i < s.length; i++) {
			if (s[i] != null) {
				counts++;
			}
		}

		for (int i = 0; i < e.length; i++) {
			if (e[i] != null) {
				counte++;
			}
		}
		
		int[] count = new int[] { counts, counte };

		return count;
	}

	public void insertStudent(String name, int age, double height, double weight, int grade, String major) {
		
		s[personCount()[0]] = new Student(name, age, height, weight, grade, major);


	}

	public Student[] printStudent() {

		int count = personCount()[0];
		
		Student[] result = new Student[count];

		for (int i = 0; i < count; i++) {
			result[i] = s[i];
		}

		return result;
	}

	public void insertEmployee(String name, int age, double height, double weight, int salary, String dept) {

		e[personCount()[1]] = new Employee(name, age, height, weight, salary, dept);
	}

	public Employee[] printEmployee() {

		int count = personCount()[1];
		Employee[] result = new Employee[count];

		for (int i = 0; i < count; i++) {
			result[i] = e[i];
		}

		return result;
	}
}
