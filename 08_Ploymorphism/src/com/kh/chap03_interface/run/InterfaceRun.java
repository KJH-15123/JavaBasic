package com.kh.chap03_interface.run;

import com.kh.chap03_interface.model.vo.Animal;
import com.kh.chap03_interface.model.vo.Cat;
import com.kh.chap03_interface.model.vo.Dog;
import com.kh.chap03_interface.model.vo.Eagle;
import com.kh.chap03_interface.model.vo.Ground;
import com.kh.chap03_interface.model.vo.Sea;
import com.kh.chap03_interface.model.vo.Squid;

public class InterfaceRun {

	public static void main(String[] args) {

		// 인터페이스는 객체 생성 불가
		// Animal animal = new Animal();

		// 참조 변수로는 사용 가능
		Animal dog = new Dog();
		Animal cat = new Cat();

		cat.speak();
		cat.eat();
		cat.run();

		dog.speak();
		dog.eat();
		dog.run();

		dog.test();

		// 참조변수가 Animal 이므로 Animal에 있는 기능만 사용 가능
		Animal eagle = new Eagle();
		eagle.eat();
		eagle.speak();
		eagle.run();

		// eagle.lungBreath(); -접근 불가 : 다운캐스팅 필요
		((Ground) eagle).lungBreath();

		// Groud 자료형내부 자료만 접근
		Ground eagle2 = new Eagle();
		eagle2.lungBreath();
		// ealge2.speak(); - Ground 자료형에서 기능하지 않음

		// 전부 접근 가능
		Eagle eagle3 = new Eagle();
		eagle3.eat();
		eagle3.speak();
		eagle3.speak();
		eagle3.lungBreath();

		Animal squid = new Squid();
		squid.eat();
		squid.speak();
		squid.run();
		
		//예외 확인은 똑같다.
		if (squid instanceof Sea) {
			((Sea) squid).gillRespiration();
		}
	}

}
