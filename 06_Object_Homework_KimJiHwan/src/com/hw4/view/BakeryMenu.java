package com.hw4.view;

import java.util.Scanner;

import com.hw4.controller.BakeryController;
import com.hw4.model.vo.Bread;

public class BakeryMenu {
	
	Scanner sc = new Scanner(System.in);
	BakeryController bc = new BakeryController();
	
	public BakeryMenu() {
				
	}
	
	public void mainMenu() {
		
		while(true) {
			System.out.println("===== 메인 메뉴 =====");
			System.out.println("1. 현재 내 정보 보기");
			System.out.println("2. 빵 검색하기");
			System.out.println("3. 빵 구매하기");
			System.out.println("9. 프로그램 종료하기");
			System.out.println("메뉴 선택 : ");
			
			int i = 0;
			try {
			i = Integer.parseInt(sc.nextLine().trim());
			} catch(Exception e) {
				System.out.println("숫자를 입력해주세요.");
				continue;
			}
			
			switch(i){
				
			case 1 : 
				System.out.println("이름 : " + bc.selectMem().getName());
				System.out.println("가진 돈 : " +bc.selectMem().getMoney());
				System.out.println("남은 칼로리 : " +bc.selectMem().getMetabolism());
				break;
			case 2 : searchBread();break;
			case 3 : buyBread();break;
			case 9 : System.out.println("프로그램을 종료합니다.");return;
			default : System.out.println("없는 메뉴입니다. 다시 입력해주세요.");
			}
			System.out.println();
		}
	}
	
	public void searchBread() {
		
		System.out.println("검색할 빵 이름 : ");
		
		String search = sc.nextLine();
				
		Bread searchBread = bc.searchBread(search);
		
		if(searchBread == null) {
			System.out.println("검색된 빵이 없습니다.");
		} else {
			System.out.println("빵 이름 : " +searchBread.getBreadName());
			System.out.println("빵 가격 : "+searchBread.getPrice());
			System.out.println("빵 칼로리 : "+searchBread.getCalory());

		}
		
		
	}
	
	public void buyBread() {
		
		while(true) {
			System.out.println("====== 빵 메뉴 ======");
			System.out.println("1. 소라빵");
			System.out.println("2. 단팥빵");
			System.out.println("3. 샌드위치");
			System.out.println("9. 이전 메뉴로");
			System.out.println("구매하고싶은 빵 번호 : ");
			
            int select;
            try {
                select = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("숫자를 입력해주세요.");
                continue;
            }
			
			if(select==9) {
				return;
			}
			
			int result = bc.buyBread(select);
			
			switch(result) {
			case BakeryController.BUY_OK : System.out.println("성공적으로 구매되었습니다.");break;
			case BakeryController.BUY_CAL_OVER : System.out.println("하루 섭취량을 넘었슴니다 살쪄욧");break;
			case BakeryController.BUY_MONEY_SHORT : System.out.println("돈이 모자랍니다..ㅠㅠ");break;
			case BakeryController.BUY_BOTH_ISSUE : System.out.println("돈도 없고 하루 섭취량도 넘어섰습니다.ㅠㅠ");break;
			case BakeryController.BUY_INVALID : System.out.println("존재하지 않는 빵 입니다.");
			default : 
			}
		}
	}

}
