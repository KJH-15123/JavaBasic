package com.kh.chap01.Poly.hw.model.vo;

public class Student extends Person {

	private int grade;
	private String major;

	public Student() {

	}

	public Student(String name, int age, double height, double weight, int grade, String major) {

		super(age, height, weight); // 내부 생성자 호출 구문은 가장 먼저 작성되어야 한다.
		super.name = name;
		this.grade = grade;
		this.major = major;
	}

	public String information() {
		return "name= " + name +super.information()+", grade=" + grade + ", major=" + major;
	}

	public int getGrade() {
		return grade;
	}

	public void setGrade(int grade) {
		this.grade = grade;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

}
