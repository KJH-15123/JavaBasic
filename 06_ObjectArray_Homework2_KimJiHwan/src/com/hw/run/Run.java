package com.hw.run;

import com.hw.model.vo.Employee;

public class Run {

	public static void main(String[]args) {
		
		Employee[] e = new Employee[3];
		
		e[0] = new Employee();
		e[1] = new Employee(1,"김지환",31,'남',"010-6899-4376","수풍로 38");
		e[2] = new Employee(3,"김지3","행정","부장",40,'여',9000,31.4,"010-6999-8526","서울");
		
		System.out.println(e[0].information());
		System.out.println(e[1].information());
		System.out.println(e[2].information());
		
		System.out.println("==================================================");
		

		e[0].setEmpNo(1);
		e[0].setEmpName("김지1");
		e[0].setDept("영업");
		e[0].setJob("사원");
		e[0].setAge(20);
		e[0].setGender('여');
		e[0].setSalary(2000);
		e[0].setBonusPoint(15.1);
		e[0].setPhone("010-6992-5683");
		e[0].setAddress("수지");
		
		e[1].setEmpNo(2);
		//e[1].setEmpName("김지2");
		e[1].setDept("인사");
		e[1].setJob("사원");
		//e[1].setAge(25);
		//e[1].setGender('남');
		e[1].setSalary(4000);
		e[1].setBonusPoint(16.8);
		//e[1].setPhone("010-9947-9907");
		//e[1].setAddress("분당");
		
		
		System.out.println(e[0].information());
		System.out.println(e[1].information());
		
		System.out.println("==================================================");
		
			for (int i = 0; i < e.length; i++) {

				int money = (int)(e[i].getSalary()+(e[i].getSalary()*e[i].getBonusPoint())*12);
				System.out.println(e[i].getEmpName()+"의 연봉 :"+ money);
		}
		
	}
}
