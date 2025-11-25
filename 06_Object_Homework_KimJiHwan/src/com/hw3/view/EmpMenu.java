package com.hw3.view;

import java.util.Scanner;

import com.hw3.model.vo.Employee;

public class EmpMenu {
	
	private Scanner sc = new Scanner(System.in);
	
	public EmpMenu() {
		
	}
	
	public void mainMenu() {
		
		Employee user = null;
		
		while(true) {
			System.out.println("==== 사원 정보 관리 프로그램 ====");
			System.out.println("1. 새 사원 정보 입력");
			System.out.println("2. 사원 정보 수정");
			System.out.println("3. 사원 정보 삭제");
			System.out.println("4. 사원 정보 출력");
			System.out.println("9. 프로그램 종료");
			System.out.println("메뉴 번호 선택 : ");
			
			int input = sc.nextInt();
			
			switch(input){
			case 1 :
				user = inputEmployee();break;
			case 2 :if(user != null) {
				modifyEmployee(user);
			} else {
				System.out.println("사원 정보를 먼저 등록해주세요.");
			}
			break;
			case 3 :
				user = null;
				System.out.println("사원 정보 삭제 완료");
				break;
			case 4 :
				if (user != null) {
	                System.out.println(user.information());
	            } else {
	                System.out.println("입력된 사원 정보가 없습니다.");
	            }
				break;
			case 9 :
				System.out.println("프로그램을 종료합니다.");
				return;
			default : System.out.println("없는 메뉴 선택 다시 입력하세요.");
			}
		}
		
	}
	
	public Employee inputEmployee() {
		
		while(true) {
			try {
				System.out.println("==== 새 사원 정보 입력 ====");
				System.out.println("사원명 : ");
				String empName = sc.next();
				System.out.println("부서명 : ");
				String dept = sc.next();
				System.out.println("직급 : ");
				String job = sc.next();
				System.out.println("나이 : ");
				int age = sc.nextInt();
				System.out.println("성별 : ");
				char gender = sc.next().charAt(0);
				System.out.println("급여 : ");
				int salary = sc.nextInt();
				System.out.println("보너스 포인트 : ");
				double bonusPoint = sc.nextDouble();
				System.out.println("전화번호 : (-입력)");
				String phone = sc.next();
				System.out.println("주소 : ");
				sc.nextLine();
				String address = sc. nextLine();
				Employee e = new Employee(empName,dept,job,age,gender,salary,bonusPoint,phone,address);
				return e;
			} catch(Exception e) {
				System.out.println("오류입니다.");
				sc.nextLine();
			}
		}
		
	}
	
	public void modifyEmployee(Employee emp) {
		

		while(true) {
			System.out.println("==== 사원 정보 수정 메뉴 ====");
			System.out.println("1. 이름 변경");
			System.out.println("2. 급여 변경");
			System.out.println("3. 부서 변경");
			System.out.println("4. 직급 변경");
			System.out.println("9. 이전 메뉴로");
			System.out.println("메뉴 입력 : ");
			
			int input = sc.nextInt();
			
			switch(input){
				case 1 : 
					System.out.println("이름을 변경해주세요");
					emp.setEmpName(sc.next()); ; break;
				case 2 : 
					System.out.println("급여를 변경해주세요");
					emp.setSalary(sc.nextInt()); ; break;
				case 3 : 
					System.out.println("부서를 변경해주세요");
					emp.setDept(sc.next()); ; break;
				case 4 : 
					System.out.println("직급을 변경해주세요");
					emp.setJob(sc.next()); ; break;
				case 9 : 
					System.out.println("종료합니다.");
					return;
			}
		}	
	}

}

