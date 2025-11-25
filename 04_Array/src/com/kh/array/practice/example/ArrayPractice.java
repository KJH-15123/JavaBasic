package com.kh.array.practice.example;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class ArrayPractice {
	
	public void method01(){
		
		int[] arr = new int[10];
		
		for(int i=0 ; i<arr.length ; i++) {
			
			arr[i]=i+1;
			System.out.printf("%d ",arr[i]);
		}
		
		
	}
	
	public void method02() {
		
		int[] arr = new int[10];
		
		for(int i = 0; i<arr.length; i++) {
			
			arr[i] = 10-i;
			System.out.printf("%d ",arr[i]);
		}
		
	}
	
	public void method03() {
		
		
		try (Scanner sc = new Scanner(System.in);){
			System.out.println("배열 크기 : ");
			
			int num = sc.nextInt();
			
			int[] arr = new int[num];
			
			for(int i = 0; i<arr.length; i++) {
				
				arr[i] = i+1;
				System.out.printf("%d ",arr[i]);
			}
		}catch(Exception e){
			System.out.println("오류!");
		}finally {
			
		}
	}

	
	public void method04() {
			
			String[] arr = new String[]{"사과","귤","포도","복숭아","참외"};
			
			System.out.println(arr[1]);
				
	}

	public void method05() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("문자열 입력하기");
		
		String words = sc.nextLine();
		
		//System.out.println(words.length());
		
		char[] word = new char[words.length()];
					
		for(int i = 0; i<word.length; i++) {
			
			word[i] = words.charAt(i);
			//System.out.printf("%s ",word[i]);
		}
		
		System.out.println("문자의 위치 찾기");
		
		String w = sc.next();
		
		char a = w.charAt(0);
		
		for(int i = 0 ; i<word.length; i++) {
			if(word[i]==a) {
				System.out.println("문자의 위치는 : " +(i+1));					
			}
		}
		
		sc.close();

		
	}
	
	public void method06() {
		
		Scanner sc = new Scanner(System.in);
		
		String[] day = new String[] {"월","화","수","목","금","토","일"};
		
		System.out.println("0-6까지 숫자를 입력해주세요");
		
		int num = sc.nextInt();
		
		for(int i =0 ; i<day.length; i++) {
			if(num == i) {
				System.out.println(day[i]);
			}
			
		}
		
		
		
		sc.close();
	}
	
	public void method07(){
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("배열의 길이 : ");
		
		int num = sc.nextInt(); //배열의 길이
		
		int[] arr = new int[num];
		
		for(int i =0 ; i<num; i++ ) {
			
			System.out.println(i+"번 인덱스의 값 : ");
			arr[i] = sc.nextInt();
			
		}
		
		int sum=0;
		
		for(int i =0 ; i<num; i++ ) {
			
			System.out.println(i +"번째 인덱스의 값 : "+arr[i]);
			sum +=arr[i];		
		}
		
		System.out.println("저장된 값들의 합 : "+ sum);
		
		sc.close();
		
		
	}
	
	public void method08() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("3이상인 홀수 자연수를 입력해주세요");
		
		int num=0; 
		
		while(true) {
			if(num%2==0||num<3) {
				num = sc.nextInt();
				System.out.println("3이상인! 홀수!를 입력해주세요.");
			} else {
				break;
			}
		}
		int[] arr = new int[num];
		
		for(int i = 0 ; i<arr.length; i++) {
			
			if(i <= arr.length/2) { // length/2 는 최고점(분기점)일때의 i값이다.
				arr[i] = 1+i*3;
				System.out.println(arr[i]);
			} else { // i >arr.length/2인 시점부터 i는 (arr.length/2+i)
				arr[i] = arr[arr.length/2-(i-arr.length/2)]; //대칭형태
				//arr[i] = arr[i-1]-1;
				System.out.println(arr[i]);
			}
			
		}
		
		
		sc.close();
	}
	
	public void method09() {
		
		Scanner sc = new Scanner(System.in);
		
		String[] chicken = new String[] {"양념","간장","후라이드","반반"};
		
		System.out.println("원하시는 메뉴를 골라주세요");
		
		String pick = sc.next();
		
		boolean flag = false;
		
		for(int i = 0 ; i<chicken.length; i++) {
			if(pick.equals(chicken[i])) {
				flag = true;
			}
		}
		if(flag) {
			System.out.println(pick+"치킨 배달 가능");
			}else {
			System.out.println(pick+"치킨은 없는 메뉴입니다.");
			}
		sc.close();
	}
		
		
	
	public void method10() {
		
		int[] arr = new int[10];
		
		for(int i=0; i<10; i++) {
			
			arr[i]= (int)((Math.random()*10)+1);
		}
		
		System.out.print(Arrays.toString(arr));
		
		Random r = new Random();
		System.out.println(r.nextInt(10));
		
	}
	
	public void method11() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("주민등록번호를 입력해주세요 (-포함)");
		
		String num = sc.nextLine();
		
		char[] ch = new char[num.length()];
		
		for(int i =0 ; i<num.length(); i++) {
			
			ch[i] = num.charAt(i); //원본 배열
			
		}
		
		char[] copy = Arrays.copyOf(ch, ch.length);
		
		for(int i =0 ; i<copy.length; i++) {
			
			if(i>7) {
				copy[i] ='*';
			}
			
		}
		
		System.out.println(copy);
		
		sc.close();
		
	}


}
