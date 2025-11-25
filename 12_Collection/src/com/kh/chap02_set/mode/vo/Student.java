package com.kh.chap02_set.mode.vo;

import java.util.Objects;

public class Student {

	private String name;
	private int age;
	private int score;
	private String studentNo;

	public Student() {
	}

	public Student(String name, int age, int score, String studentNo) {
		this.name = name;
		this.age = age;
		this.score = score;
		this.studentNo = studentNo;
	}
	/*
	 * 객체 내부에 있는 값들을 기반으로 같은 객체인지 다른 객체인지 판별하기 위한 작업(중복처리) equls 메서드와 hashCode 메서드를
	 * 재정의하자 기본적으로 equals 메서드와 hashCode 메서드는 최상위 클래스인 Object클래스의 메서드를 상속받아 사용하게 되고
	 * 이때 해당 메서드들은 주소값을 기반으로 처리된다.
	 * 
	 */
	
	

//	@Override
//	public boolean equals(Object obj) {
//
//		// 전달받은 객체와 현재 객체의 값이 같은지 다른지에 따라 판별하는 메서드로 재정의 하기
//		// 전달받은 객체와 현재 객체의 주소값이 같다면? 같은 객체 true
//		if (this == obj) {
//			// 같은 객체 판별(주소값)
//			return true;
//		}
//		// 같은 주소값이 아닌 상황
//		// 내부 필드값을 비교하여 같은지 판별시키기
//
//		// 전달받은 obj가 null일 경우 비교 필요 없음(false)
//		if (obj == null) {
//			return false;
//		}
//
//		// 해당 객체의 타입 확인하기
//		// 같은 클래스 타입인지 확인
//		if (this.getClass() != obj.getClass()) {
//			return false;
//		}
//
//		// 내부필드값 비교하기
//		// 전달받은 obj를 Student 타입으로 다운캐스팅 처리하기
//		// 원래는 예외가 나오지만 위 구문에서 예외사항을 없애버림
//		Student other = (Student) obj;
//
//		if (this.name == null) {// 현재 객체 name 필드가 null인 경우
//			if (other.name != null) {// 전달 객체 name 필드는 null이 아닌경우
//				return false;
//			}
//
//		} else if (!this.name.equals(other.name)) {
//			return false;
//		} // name 필드값 통과
//
//		// 나머지 필드 비교하기
//		if (this.age != other.age) {
//			return false;
//		}
//
//		if (this.score != other.score) {
//			return false;
//		}
//
//		if (this.studentNo == null) {
//			if (other.studentNo != null) {
//				return false;
//			}
//		} else if (!this.studentNo.equals(other.studentNo)) {
//			return false;
//		}
//
//		// 모든 상황을 통과한 경우 같은 객체로 판별
//		return true;
//
//	}
//
//	// hashcode 재정의하기
//	// Objext의 hashcode 메서드는 주소값을 기반으로 코드를 생성하기 때문에
//	// 객체 내부 필드값으로 비교하려면 해당 필드값을 기반으로 코드 생성해주기
//	@Override
//	public int hashCode() {
//		//내부 필드값 모두 더한 후 해당 문자열로 해시코드 생성
//		return (name+score+studentNo).hashCode();
//	}

	@Override
	public String toString() {
		return "[name=" + name + ", age=" + age + ", score=" + score + ", StudentNo=" + studentNo + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(age, name, score, studentNo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) //한줄이면 중괄호 생략 가능
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && Objects.equals(name, other.name) && score == other.score
				&& Objects.equals(studentNo, other.studentNo);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public String getStudentNo() {
		return studentNo;
	}

	public void setStudentNo(String studentNo) {
		studentNo = studentNo;
	}

}
