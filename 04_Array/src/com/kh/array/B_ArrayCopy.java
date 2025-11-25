package com.kh.array;

import java.util.Arrays;
import java.util.Scanner;

public class B_ArrayCopy {
	
	public void method01() {
		
		System.out.println("== arr 배열 값 ==");
		
		int[] arr = new int[] {1,6,3,9,5};
		
		for(int i =0 ; i<arr.length ; i++) {
			System.out.println(arr[i]);
		}
		
		int[] arr2 = new int[5];
		
		for(int i=0; i<arr2.length ; i++) {
			arr2[i] = arr[i];
		}
		
		System.out.println("=== arr2 배열 값 ===");
		
		for(int i=0; i<arr2.length ; i++) {
			System.out.println(arr2[i]);
		}
	}
	
	public void method02() {
		
		Scanner sc = new Scanner(System.in);
		
		String[] fruit = new String[] {"사과","배","귤","바나나"};
		String[] place = new String[] {"냉장고","선반","창고","상자"};
		
		while(true) {
			System.out.println("=== 메뉴 ===");
			System.out.println("사과,배,귤,바나나");
			System.out.println("=== 메뉴 ===");
			
			System.out.println("과일을 입력해 진열 위치 찾기 또는 (종료)입력");
			
			String pick = sc.next();
			
			if(pick.equalsIgnoreCase("종료")) {
				System.out.println("종료합니다.");
				break;
			}
			
			String result="";
			
			for(int i = 0 ; i<fruit.length ; i++) {
				
				if(pick.equals(fruit[i])) {
					result = place[i];
				}
				
			}
			
			if(!result.equals("")){
			System.out.printf("%s-> %s에 있습니다.%n",pick,result);
			} else {
				System.out.printf("%S는 없습니다.%n",pick);
			}
		}
		sc.close();
				
	}
	
	public void method03() {
		
		int[] arr = {1,2,3,4,5};
		
		System.out.println("===원본 배열 출력 ===");
		
		for(int i =0 ; i<arr.length; i++) {
			
			System.out.println(arr[i]);
		}
		
		int[] copy = arr; //arr참조변수에 담긴 배열의 주소값을 copy 참조변수에 대입
		
		System.out.println("===복사본 배열 출력 ===");
		
		for(int i = 0 ; i<copy.length; i++) {
			
			System.out.println(copy[i]);
		}
		
		arr[2] = 100;
		
		System.out.println("===원본 변경 후 원본 배열 출력===");
		
		for(int i =0 ; i<arr.length; i++) {
			
			System.out.println(arr[i]);
		}
		
		System.out.println("===원본 변경 후 카피 배열 출력===");
		
		for(int i = 0 ; i<copy.length; i++) {
			
			System.out.println(copy[i]);
		}
		
		System.out.println("===원본과 복사본의 주소값===");
		
		System.out.println("원본 : "+arr);
		System.out.println("복사본 : "+copy);

	}
	
	public String[] test() {
		
		String[] sArr = {"주소값","전달","테스트"};
		
		return sArr;
	}
	
	public void method04() {
		
		int[] origin = {10,20,30,40,50};
		
		int[] copy = new int[origin.length];
		
		for(int i =0; i<origin.length; i++) {
			
			copy[i] = origin[i];
		}
		
		for(int i = 0; i<copy.length; i++) {
			
			System.out.println(origin[i]);
		}
		
		origin[2] = 99;
		
	}
	
	public String[] method05() {
		
		String[] sArr = {"딸기","참외","메론","귤","낑깡"};
		
		String[] cArr = new String[sArr.length];
		
		for(int i =0; i<sArr.length; i++) {
			
			cArr[i]= sArr[i];
			
		}
		
//		for(int i =0; i<sArr.length; i++) {
//			System.out.println(sArr[i]);
//			
//		}
		
		sArr[1] = "배";
		
		
		return cArr;
		
	}
	
	public void method06() {
		
		String[] origin = {"치킨","피자","햄버거","국밥","국수"};
		
		String[] copy = new String[origin.length];
		
		System.arraycopy(origin, 1, copy, 1, 3);
		
		System.out.println("=== 원본 ===");
		
		for(int i=0 ; i<origin.length; i++) {
			System.out.println(origin[i]);
		}
		
		System.out.println("=== 복사본 ===");
		
		for(int i=0 ; i<copy.length; i++) {
			System.out.println(copy[i]);
		}
		
	}
	
	public void method07() {
		
		try {
			
			String[] origin = {"문","자","배","열","만"};
			
			String[] copy = new String[10];
			
			System.arraycopy(origin, 0, copy, 3, 5);
			
			for(int i=0; i<copy.length ; i++) {
				System.out.print(copy[i]);
			}
		}catch(Exception e){
			System.out.println("==오류!==");
		}finally {
			System.out.println("");
			System.out.println("==종료==");
		}
		
	}
	
	public void method08() {
		
		int[] origin = {1,2,3,4,5};
		
		int[] copy = Arrays.copyOf(origin, 10);
		
		for(int i =0 ; i<copy.length ; i++) {
			System.out.println(copy[i]);
		}
		
		System.out.println(Arrays.toString(copy));
		
		System.out.println(origin);
		System.out.println(copy);
	}
	
	public void method09() {
		
		int[] origin = {1,2,3,4,5};
		int[] copy = origin.clone();
		
		System.out.println(Arrays.toString(origin));
		System.out.println(Arrays.toString(copy));
		
		System.out.println("원본 주소값 : "+ origin);
		System.out.println("복사 주소값 : "+ copy);
	}

}
