package com.kh.chap02.hw.controller;

import com.kh.chap02.hw.model.vo.Animal;
import com.kh.chap02.hw.model.vo.Cat;
import com.kh.chap02.hw.model.vo.Dog;

public class AnimalManager {

	public static void main(String[] args) {

		Animal[] ani = new Animal[5];

		ani[0] = new Cat("고양이2", "집냥이", "마당", "갈색");
		ani[1] = new Dog("강아지1", "리트리버", 15);
		ani[2] = new Cat("고양이1", "길냥이", "종로", "검정색");
		ani[3] = new Dog("강아지2", "푸들", 5);
		ani[4] = new Dog("강아지3", "시바", 8);

		for (int i = 0; i < ani.length; i++) {
			if (ani[i] != null) {
				ani[i].speak();
			}
		}
		if(ani[2] instanceof Cat) { 
		((Cat)ani[2]).catWhell();
		}
	}
}
