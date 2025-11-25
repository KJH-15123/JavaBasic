package com.kh.chap01.Poly.run;

import com.kh.chap01.Poly.model.vo.Animal;
import com.kh.chap01.Poly.model.vo.Bird;
import com.kh.chap01.Poly.model.vo.Cat;
import com.kh.chap01.Poly.model.vo.Dog;

public class PolyRun2 {

	public static void main(String[] args) {
		// 동물 클래스를 정의하여 임의의 기능 3가지 정의
		// 강아지 고양이 새 클래스를 정의하여 동물 클래스 상속
		// 각 클래스마다 고유기능 1개 추가 정의
		// 부모 클래스 참조 변수로 자식클래스 고유 기능 출력

		Animal bird = new Bird();
		Animal dog = new Dog();
		Animal cat = new Cat();

		System.out.println("== 새 ==");
		bird.sound();
		bird.eat();
		bird.walk();
		if (bird instanceof Bird) {
			((Bird) bird).fly();
		}

		System.out.println("== 강아지 ==");
		dog.sound();
		dog.eat();
		dog.walk();
		if (dog instanceof Dog) {
			((Dog) dog).picnic();
		}

		System.out.println("== 고양이 ==");
		cat.sound();
		cat.eat();
		cat.walk();
		if (cat instanceof Cat) {
			((Cat) cat).punch();
		}
		
		//다형성을 적용한 객체배열 생성하기
		
		System.out.println("=== 다형성을 적용한 객체배열 생성 ===");

		Animal[] ani = new Animal[5];
		ani[0] = new Bird();
		ani[1] = new Cat();
		ani[2] = new Bird();
		ani[3] = new Dog();
		ani[4] = new Cat();
		
		//부모클래스 자료형으로 객체배열을 생성했기 때문에
		//참조변수 또한 부모클래스 자료형이다. 때문에 부모클래스에 정의된 메소드만 접근 가능하다.
		//오버드라이브를 사용하는 이유
		for (int i = 0; i < ani.length; i++) {
			if(ani[i] instanceof Bird) {
				System.out.println("=새 발견=");
				((Bird)ani[i]).fly();
				System.out.println("=======");
			}
			ani[i].sound();
		}
	}

}
