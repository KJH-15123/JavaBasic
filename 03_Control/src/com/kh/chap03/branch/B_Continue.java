package com.kh.chap03.branch;

public class B_Continue {

	public void method01() {
		
		for(int i=0; i<10; i++) {
			if((i+1)%2 ==0) {
				continue;
			}
			System.out.println(i+1);
		}
	}
	
	public void method02(){
		
		int dan;
		int i;
		
		for(dan=2;dan<10;dan++) {
			if(dan%4==0) {
				continue;
			}
			System.out.println("== 구구단 ===");
			
			for(i=1;i<10;i++) {
				System.out.printf("%d * %d = %d%n",dan,i,i*dan);
			}
		}
	}
	
}
