package com.kh.array;

import java.util.Scanner;

public class A_Array {
	
	public void method01() {
		
		int num1 = 10;
		int num2 = 20;
		int num3 = 30;
		int num4 = 40;
		
		System.out.println(num1);
		System.out.println(num2);
		System.out.println(num3);
		System.out.println(num4);
		
		for(int i = 0; i<4 ; i++) {
			System.out.println("numi"); //제대로 동작하지 않음- stack에서 변수의 한계
			
		}
		
	}
	
	public void method02() {
		
	
		int[] arr; //자주 사용되는 방식 - 
		
		//int arr2[]; 비추천하지만 작동은 되는 방식
		
		arr = new int[5]; //5칸짜리 정수형 배열 생성
		arr[0] =10;
		arr[1] =20;
		arr[2] =30;
		arr[3] =40;
		arr[4] =50;
		
		System.out.println("arr 객체의 주소값");
		System.out.println(arr); //arr객체의 주소값
		
		System.out.println("arr 객체의 내부 배열값");
		
		System.out.println(arr[1]);	//arr내부 배열값
		
		
		System.out.println("== for로 배열 표시 ==");
		for(int i =0;i<5; i++) {
			System.out.println(arr[i]);
		}
		
		try {
			System.out.println(arr[5]);
		} catch(Exception e) {
			System.out.println("arr[5]는 표현범위 오류!");
		}
		
		
		
	}
	
	public void method03(){
		
		int[] arr = new int[3];
		
		arr = new int[5]; //재할당
		
		for(int i = 0 ; i<arr.length ; i++){
			
			arr[i] = 10;
			
		}
		
		System.out.println("배열의 크기 : "+ arr.length);
		
		for(int i = 0 ; i<arr.length ; i++) {
			
			System.out.println(arr[i]);
			
		}
	}
	
	int num =10; //배열 증감수
	int a = 6; //배열의 크기
	
	public void method04() {
		
		int[] arr = new int[a];
		
		for(int i = 0; i<arr.length ; i++) {
			
			arr[i] = (i+1)*num;
			System.out.println(arr[i]);
			
		}
		
	}
	
	public void method05() {
		
		int[] arr = {13,17,20};
		
		for(int i = 0;i<arr.length ; i++) {
			System.out.println(arr[i]);
		}
		
		System.out.println("======");
	
		double[] arr2 = {1.3,1.7,2.1};
		
		for(int i = 0;i<arr.length ; i++) {
			System.out.println(arr2[i]);		
		}
		
		System.out.println("======");
		
		String[] arr3 = {"아이스크림","과자","음료수"};
		
		for(int i = 0;i<arr.length ; i++) {		
			System.out.println(arr3[i]);			
		}
		
		System.out.println("======");
		
		char[] arr4 = {'가','나','다'};
		
		for(int i = 0;i<arr.length ; i++) {			
			System.out.println(arr4[i]);			
		}
		
	}
	
	public void method06() {
		
		Scanner sc = new Scanner(System.in);
		
		int num = 5; //배열의 크기
		
		String[] arr = new String[num];
		
		for(int i = 0; i<arr.length ; i++) {
			
			System.out.println(i+1+"번째 좋아하는 음식 입력");
			arr[i] = sc.next();
			sc.nextLine();
		}
		
		System.out.println("== 좋아하는 음식 리스트 ==");
		
		for(int i = 0; i<arr.length ; i++) {
			
			System.out.printf("%d 번째 좋아하는 음식 : %s%n",i+1,arr[i]);
		}
		
		sc.close();
		
	}
	
	public void method07() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("배열의 크기를 입력하세요");
		
		int num=1;
		
		try {
		num = sc.nextInt();
		} catch(Exception e) {
			System.out.println("오류!");
		}
		
		String[] arr = new String[num];
		
		sc.nextLine();
		
		for(int i =0 ;i <num ; i++) {
			
			System.out.printf("%d번째로 좋아하는 영화 : %n",i+1);
			arr[i] = sc.nextLine();
						
		}
		
		for(int i =0 ; i<num ; i++) {
			
			System.out.printf("%d번째로 좋아하는 영화 : %s%n",i,arr[i]);
		}
		
		sc.close();
		
	}
	
	public void method08() {
		
		
		
		int[] arr;
		arr = new int[3];
		
		System.out.println(arr);
		
		System.out.println("===int===");
		
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		
		System.out.println("===double===");
		
		double[] dArr;
		dArr = new double[3];
		
		for(int i = 0 ; i<dArr.length; i++) {
			
			System.out.println(dArr[i]);
		}
		
		System.out.println("===String===");
		
		String[] sArr;
		sArr = new String[3];
		
		for(int i = 0 ; i<sArr.length; i++) {
			
			System.out.println(sArr[i]);
		}
		
		System.out.println("===boolean===");
		
		boolean[] bArr;
		bArr = new boolean[3];
		
		for(int i = 0 ; i<bArr.length; i++) {
			
			System.out.println(bArr[i]);
		}

		System.out.println("===char===");
		
		char[] cArr;
		cArr = new char[3];
		
		for(int i = 0 ; i<cArr.length; i++) {
			
			System.out.println(cArr[i]);
		}

		System.out.println("=========");

	}
	
	public void method09() {
		
		
		
	}

}




























