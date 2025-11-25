package com.kh.dimension.practice;


import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;

public class DimensionPractice {

	
	public void method01() {
		
		String[][] arr = new String[3][3];
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				
				//(아래로 개선)arr[i][j]= "(" + i + "," + j + ")";
				arr[i][j]= String.format("(%d,%d)", i,j);
				
				System.out.print(arr[i][j]);
			}
			
			System.out.println();
		}
	}
	
	public void method02() {
		
		int[][]	arr = new int[4][4];
		
		int num = 0; // arr 내부 값
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				
				arr[i][j] = ++num;
				System.out.printf("%3d ",arr[i][j]);
			}
			System.out.println();
		}
	}
	
	public void method03() {
		
		int[][]	arr = new int[4][4];
		
		int num = 16; // arr 내부 값
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				
				arr[i][j] = num--;
				System.out.printf("%3d",arr[i][j]);
			}
			System.out.println();
		}

	}
	
	public void method04() {
		
		Random r = new Random();
		
		int[][]	arr = new int[4][4];		
		
		for (int i = 0; i < arr.length-1; i++) {
			for (int j = 0; j < arr[i].length-1; j++) {
	
				arr[i][j] = r.nextInt(10);	
			}	
		}
		
		
		for (int i = 0; i < arr.length-1; i++) {
			for (int j = 0; j < arr[i].length-1; j++) {
				
				int n = arr.length-1;
					arr[i][n] += arr[i][j];
					arr[n][j] += arr[i][j];
					arr[n][n] += arr[i][j];
			}	
		}
		
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				
				System.out.printf("%3d",arr[i][j]);
				
			}
			System.out.println();
		}
		
		
		
	}
	
	public void method05() {
		
		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		
		System.out.println("1~10사이의 정수만 입력해주세요");
		

		while(true) {
			System.out.println("2차원 배열의 행 : ");
			int row = sc.nextInt();
			
			System.out.println("2차원 배열의 열 : ");
			int col = sc.nextInt();
			
			if((row<1||row>10)||(col<1||col>10)) {
				System.out.println("1~10사이의 정수만 입력해주세요");
			}else {
				char[][] arr = new char[row][col];
				
				for (int i = 0; i < arr.length; i++) {
					for (int j = 0; j < arr[i].length; j++) {
						
						arr[i][j] = (char)(r.nextInt(26)+65);
						// (char)(int)(Math.random()*26+65)
						
						System.out.printf("%5c",arr[i][j]);
					}
					
					System.out.println();
				}
				
				sc.close();
				return;
			}
		}
		
		
	}
	
	public void method06() {
		
		String[][] origin = new String[][] {{"이", "까", "왔", "앞", "힘"}, {"차", "지", "습", "으", "냅"}, {"원",
			"열", "니", "로", "시"}, {"배", "심", "다", "좀", "다"}, {"열", "히", "! ", "더", "!! "}};

		String[][] copy = new String[5][5];
		
		for (int i = 0; i < origin.length; i++) {
			for (int j = 0; j < origin.length; j++) {
				
				copy[i][j] = origin[j][i];
				
				System.out.print(copy[i][j]+" ");
			}
			System.out.println();
		}
		
		
		
	}
	
	public void method07() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("배열의 행의 크기를 입력해주세요");
		
		int row = sc.nextInt(); //행의 크기
		
		char[][] arr = new char[row][];
		
		for (int i = 0; i < arr.length; i++) {
			
			System.out.printf("%d 행의 크기를 입력해주세요%n",i+1);
			
			int n = sc.nextInt();
			arr[i]= new char[n];
			
		}
		
		int n = 65; //A //char n = a로 해도 좋다
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				
				arr[i][j] = (char)n++;
								
				System.out.print (arr[i][j]+" ");
			}
			System.out.println();
		}
		

	
		
		sc.close();
	}
	
	public void method08() {
		
		String[] arr = new String[]{"강건강","남나나","도대담","류라라","문미미","박보배","송성실","윤예의","진재주","차천축","피풍표","홍하하"};
		
		String[][] arr1 = new String [3][2]; //1분단
		String[][] arr2 = new String [3][2]; //2분단
		
		System.out.println("== 1분단 ==");
		
		int studentN1 = 0; //배치용 변수
		
		for (int i = 0; i < arr1.length; i++) {
			for (int j = 0; j < arr1[i].length; j++) {
				arr1[i][j] = arr[studentN1++];
				System.out.printf("%s ",arr1[i][j]);
			}
			System.out.println();
			
		}
		
		System.out.println("== 2분단 ==");
		
		int studentN2 = 6; //배치용 변수2
		
		for (int i = 0; i < arr2.length; i++) {
			for (int j = 0; j < arr2[i].length; j++) {
				arr2[i][j] = arr[studentN2++];
				System.out.printf("%s ",arr2[i][j]);
			}
			System.out.println();
			
		}
		
		String[][][] arrAll = new String[arr.length/6][][];
		
		arrAll[0] = arr1;
		arrAll[1] = arr2;
		
		for (int i = 0; i < arrAll.length; i++) {
			System.out.println("==" +(i+1)+ "분단 ==");
			for (int j = 0; j < arrAll[i].length; j++) {
				for (int k = 0; k < arrAll[i][j].length; k++) {
					System.out.print(arrAll[i][j][k]+" ");
					
				}
				System.out.println(" ");
			}
			
		}
		
	}
	
	public void method09() {
	    Scanner sc = new Scanner(System.in);

	    String[] students = new String[]{
	        "강건강", "남나나", "도대담", "류라라", "문미미", "박보배",
	        "송성실", "윤예의", "진재주", "차천축", "피풍표", "홍하하"
	    };

	    int groupSize = 6; // 한 분단당 학생 수
	    int groupCount = students.length / groupSize; // 총 분단 수

	    String[][][] sClass = new String[groupCount][3][2]; // 3차원 배열로 분단 구성

	    // 학생 자동 배치
	    int index = 0;
	    for (int g = 0; g < groupCount; g++) {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 2; j++) {
	                sClass[g][i][j] = students[index++];
	            }
	        }
	    }

	    // 분단별 출력
	    for (int g = 0; g < sClass.length; g++) {
	        System.out.println("== " + (g + 1) + "분단 ==");
	        for (int i = 0; i < sClass[g].length; i++) {
	            System.out.print((i + 1) + "줄: ");
	            for (int j = 0; j < sClass[g][i].length; j++) {
	                System.out.print(sClass[g][i][j] + " ");
	            }
	            System.out.println();
	        }
	    }

	    System.out.println("================");

	    // 학생 검색
	    System.out.print("검색할 학생 이름을 입력하세요: ");
	    String name = sc.next().trim();

	    boolean found = false;

	    for (int g = 0; g < sClass.length; g++) {
	        for (int i = 0; i < sClass[g].length; i++) {
	            for (int j = 0; j < sClass[g][i].length; j++) {
	                if (name.equals(sClass[g][i][j])) {
	                    String rl = (j % 2 == 0) ? "왼쪽" : "오른쪽";
	                    System.out.printf("%s 학생은 %d분단 %d번째 줄 %s에 있습니다.\n", name, g + 1, i + 1, rl);
	                    found = true;
	                }
	            }
	        }
	    }

	    if (!found) {
	        System.out.println("해당 학생은 명단에 없습니다.");
	    }

	    sc.close();
	}
	
}
