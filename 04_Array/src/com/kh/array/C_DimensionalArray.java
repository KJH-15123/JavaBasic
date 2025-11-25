package com.kh.array;

import java.util.Random;

public class C_DimensionalArray {
	
	public void method01() {
		
		
		//배열 선언
		int[][] arr;
		int arr2[][];
		int[] arr3[];
		
		//배열 할당
		arr = new int[3][5];
		
		//주소
		System.out.println(arr);
		
		//기본 값
		System.out.println(arr[0]);
		System.out.println(arr[0][0]);
		
		//길이
		System.out.println(arr.length); //행의 길이 :3
		System.out.println(arr[0].length); //열의 길이 :5
		
		//행을 순환접근하는 반복문
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j]);
			}
			System.out.println();
		}
	}
	
	public void method02() {
		
		int[][] arr = new int[3][5];
		int num = 0 ;
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				num++;
				arr[i][j]= num;
			}
		}
			
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.printf("%3d",arr[i][j]);
			}
			System.out.println();
		}
		
	}
	
	public void method03() {
		
		int[] exArr = {1,2,3,4,5};
		int[][]	arr = {
				{1,2,3,4,5}
				,{10,20,30,40,50}
				,{100,200,300,400,500}
				};
		System.out.println(arr.length);
		System.out.println(arr[0].length);
		System.out.println(arr[1].length);
		System.out.println(arr[2].length);
		//System.out.println(arr[3].length);
		
		System.out.println("===");
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.printf("%3d",arr[i][j]);
			}
			System.out.println();
		}
		
	}
	
	public void method04() {
		
		Random random = new Random();
		
		int[][] score = new int[4][4]; //행은 반 열은 학생을 의미한다.
		int scoreN = 0; //점수
		int sum[] = new int[4]; //각 반의 합계를 배열로 저장 sum[0]은 score[0]반의 합계를 지정할 것이다.
		
		System.out.println(" ==학생들의 점수==");
		
		for (int i = 0; i < score.length; i++) {
			System.out.print("ㅣ");
			for (int j = 0; j < score[i].length; j++) {
				
				scoreN = random.nextInt(100);
				score[i][j] = scoreN;
				sum[i]+=score[i][j];
				
				System.out.printf("%3d",score[i][j]);
			}
			System.out.print(" ㅣ");
			System.out.println();
		}
		
		
		System.out.println(" ==학생들의 점수==");
		
		for (int i = 0; i < score.length; i++) {
			
			System.out.printf("========%d반========%n",i+1);
			System.out.printf("%d반의 점수 합계 : %d%n",(i+1),sum[i]);
			System.out.printf("%d반의 인원 수 : %d%n",i+1,score[i].length);
			System.out.printf("%d반의 평균 : %d%n",(i+1),sum[i]/score[i].length);
			
		}
		
		
	}
	
	public void method05() {
		
		int[][] arr = new int [3][];
		
		System.out.println(arr); //주소값
		System.out.println(arr[0]); //arr[0]에 지정한 열이 존재 X
		
		arr[0] = new int[7];
		arr[1] = new int[3];
		arr[2] = new int[5];
		
		System.out.println(arr[0]); //arr[0]에 지정한 열이 존재
		
		for (int i = 0; i < arr.length; i++) { //i 는 행 순환용 변수
			for (int j = 0; j < arr[i].length; j++) { //j는 열 순환용 변수
				System.out.printf("%-5d",arr[i][j]);
			}
			System.out.println();
		}
		
		
	}

}
