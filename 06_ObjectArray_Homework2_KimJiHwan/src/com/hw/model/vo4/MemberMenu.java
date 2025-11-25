package com.hw.model.vo4;

import java.util.Scanner;

public class MemberMenu {

	Scanner sc = new Scanner(System.in);

	MemberController mc = new MemberController();

	public MemberMenu() {

	}

	public void mainMenu() {
		// 메인 메뉴
		System.out.println("최대 등록 가능한 회원 수는 " + MemberController.SIZE + "명입니다.");
		System.out.println("현재 등록된 회원 수는 " + mc.existMemberNum() + "명입니다.");

		while (true) {
			if (mc.existMemberNum() < MemberController.SIZE) {
				System.out.println("=== 메인 메뉴 ===");
				System.out.println("1. 새 회원 등록");
				System.out.println("2. 회원 검색");
				System.out.println("3. 회원 정보 수정");
				System.out.println("4. 회원 삭제");
				System.out.println("5. 모두 출력");
				System.out.println("9. 끝내기");
				System.out.println("메뉴 번호 : ");

				int insert = -1;

				try {
					insert = Integer.parseInt(sc.next());
					sc.nextLine(); //개행 제거
				} catch (Exception e) {
					System.out.println("입력 오류 - 다시 돌아갑니다.");

				}

				switch (insert) {
				case 1:
					insertMember();
					break;
				case 2:
					searchMember();
					break;
				case 3:
					updateMember();
					break;
				case 4:
					deleteMember();
					break;
				case 5:
					printAll();
					break;
				case 9:
					System.out.println("프로그램을 종료합니다.");
					return;
				default:
					System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
				}

			} else if (mc.existMemberNum() == MemberController.SIZE) {
				System.out.println("회원 수가 모두 찼기 때문에 가능한 메뉴만 오픈됩니다.");
				System.out.println("=== 메인 메뉴 ===");
				System.out.println("2. 회원 검색");
				System.out.println("3. 회원 정보 수정");
				System.out.println("4. 회원 삭제");
				System.out.println("5. 모두 출력");
				System.out.println("9. 끝내기");

				int insert = -1;

				try {
					insert = Integer.parseInt(sc.next().trim());
				} catch (Exception e) {
					System.out.println("입력 오류 - 다시 돌아갑니다.");
				}

				switch (insert) {

				case 2:
					searchMember();
					break;
				case 3:
					updateMember();
					break;
				case 4:
					deleteMember();
					break;
				case 5:
					printAll();
					break;
				case 9:
					System.out.println("프로그램을 종료합니다.");
					return;
				default:
					System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
				}

			} else {
				System.out.println("오류");
			}
		}
	}

	public void insertMember() {
		// 회원 등록 데이터 사용자에게 입력 받기

		System.out.println("==== 회원 등록을 시작합니다.==== ");
		
		String id = "";
		while(true) {
			System.out.println("아이디 : ");
	
			id = sc.next();
			if (mc.checkId(id) == true) { // 생성 가능
				break;
			} else {
				System.out.println("중복된 아이디입니다. 다시 입력해주세요.");
			}
		}
		
		System.out.println("이름 : ");
		String name = sc.next();
		System.out.println("비밀번호 : ");
		String pass = sc.next();
		System.out.println("이메일 : ");
		String email = sc.next();
		
		String gen= "" ;
		while(true) {
			System.out.println("성별(M/F) : ");
			gen = sc.next().charAt(0)+"";
			
			if(gen.equalsIgnoreCase("m")||gen.equalsIgnoreCase("f")) {
			break;
			}else {
				System.out.println("성별을 다시 입력하세요");
			}
		}
		int age;
		while(true) {
			System.out.println("나이 : ");
			try {
				age = sc.nextInt();
				break;
			} catch(Exception e) {
				System.out.println("나이는 정수만 가능");
			}
		}
		
		mc.insertMember(id,name,pass,email,gen,age);

	}

	public void searchMember() {
		// 검색 메뉴 출력
		
		System.out.println("=== 검색 메뉴 ===");
		System.out.println("1. 아이디로 검색하기");
		System.out.println("2. 이름으로 검색하기");
		System.out.println("3. 이메일로 검색하기");
		System.out.println("9. 메인으로 돌아가기");
		System.out.println("메뉴번호 : ");
		
		
		int result = Integer.parseInt(sc.next().trim());
		
		switch(result) {
			case 1 : searchId();return;
			case 2 : searchName();return;
			case 3 : searchEmail();return;
			case 9 : System.out.println("메인으로 돌아갑니다.");return;
			default : System.out.println("잘못 입력하셨습니다.");return;
		}
	}

	public void searchId() {
		// 입력 - 아이디 검색
		System.out.println("아이디로 검색 : ");
		String id = sc.next();
		String search = mc.searchId(id);
		if (search.equals("")){
			System.out.println("없는 아이디 입니다.");
		}else {
			System.out.println("== 찾은 회원정보 ==");
			System.out.println(search);
		}
		
	}

	public void searchName() {
		// 입력 - 이름 검색
		System.out.println("이름으로 검색 : ");
		String name = sc.next();
		String search = mc.searchName(name);
		
		if (search.equals("")){
			System.out.println("없는 이름 입니다.");
		}else {
			System.out.println("== 찾은 회원정보 ==");
			System.out.println(search);
		}
	}

	public void searchEmail() {
		// 입력 - 이메일 검색
		System.out.println("이메일로 검색 : ");
		String email = sc.next();
		String search = mc.searchEmail(email);
		
		if (search.equals("")){
			System.out.println("없는 이메일 입니다.");
		}else {
			System.out.println("== 찾은 회원정보 ==");
			System.out.println(search);
		}
	}

	public void updateMember() {
		// 수정 메뉴 출력
		
		System.out.println("=== 수정 메뉴 ===");
		System.out.println("1. 비밀번호 수정하기");
		System.out.println("2. 이름 수정하기");
		System.out.println("3. 이메일 수정하기");
		System.out.println("9. 메인으로 돌아가기");
		System.out.println("번호 입력 : ");
		
		int result = Integer.parseInt(sc.nextLine().trim());
		
		switch(result) {
			case 1 : updatePassword();return;
			case 2 : updateName();return;
			case 3 : updateEmail();return;
			case 9 : System.out.println("메인으로 돌아갑니다.");return;
			default : System.out.println("잘못 입력하셨습니다.");return;
		}
	}

	public void updatePassword() {
		// 입력 - 비밀번호 수정
		System.out.println("==비밀번호 수정 시작==");
		System.out.println("수정할 회원의 아이디 : ");
		String id = sc.next();
		System.out.println("수정할 비밀번호 : ");
		String pass = sc.next();
		
		if(mc.updatePassword(id, pass)==true) {
		System.out.println("수정이 성공적으로 되었습니다.");
		} else {
			System.out.println("존재하지 않는 계정입니다.");
		}
	}

	public void updateName() {
		// 입력 - 이름 수정
		System.out.println("==이름 수정 시작==");
		System.out.println("수정할 회원의 아이디 : ");
		String id = sc.next();
		System.out.println("수정할 이름 : ");
		String name = sc.next();
		
		if(mc.updateName(id, name)==true) {
		System.out.println("수정이 성공적으로 되었습니다.");
		}else {
			System.out.println("존재하지 않는 계정입니다.");
		}
	}

	public void updateEmail() {
		// 입력 - 이메일 수정
		System.out.println("==이메일 수정 시작==");
		System.out.println("수정할 회원의 아이디 : ");
		String id = sc.next();
		System.out.println("수정할 이메일 : ");
		String email = sc.next();
		
		if(mc.updateEmail(id, email)==true) {
		System.out.println("수정이 성공적으로 되었습니다.");
		}else {
			System.out.println("존재하지 않는 계정입니다.");
		}
	}
	public void deleteMember() {
		// 삭제 출력 메뉴
		System.out.println("=== 삭제 메뉴 ===");
		System.out.println("1. 특정 회원 삭제하기");
		System.out.println("2. 모든 회원 삭제하기");
		System.out.println("9. 메인으로 돌아가기");
		
		int result = Integer.parseInt(sc.nextLine().trim());
		
		switch(result) {
			case 1 : deleteOne();return;
			case 2 : deleteAll();return;
			case 9 : System.out.println("메인으로 돌아갑니다.");return;
			default : System.out.println("잘못 입력하셨습니다.");return;
		}

	}

	public void deleteOne() {
		// 회원 한명 삭제 결과 출력
		System.out.println("==회원 삭제 시작==");
		System.out.println("삭제할 회원의 아이디 : ");
		String id = sc.next();
		
		System.out.println("정말 삭제하시겠습니까?(Y/N)");
		String yesNo = sc.next();
		
		if(yesNo.equalsIgnoreCase("n")) {
			System.out.println("삭제를 취소하셨습니다.");
			return;
		}
		
		if(mc.delete(id)==true) {
			System.out.println("삭제가 성공적으로 되었습니다.");
			}
		}
		

	

	public void deleteAll() {
		// 전체 회원 삭제 결과 ㅜㄹ력
		System.out.println("=== 회원 전체 삭제 ===");
		System.out.println("!!!정말 모든 정보를 삭제하시겠습니까?!!!(Y/N)");
		String yesNo = sc.next();
		sc.nextLine();
		if(yesNo.equalsIgnoreCase("y")) {
			mc.delete();
			System.out.println("삭제가 성공적으로 되었습니다.");
		}
		
	}

	public void printAll() {
		
		Member[] members = mc.printAll();
		
		for (int i = 0; i < members.length; i++) {
			if(members[i] != null) {
				System.out.println(members[i].inform());
				} 
		}
		
		if(mc.existMemberNum() ==0) {
			System.out.println("회원이 없습니다.");
		}
		// 전체 회원 출력
		}
	
}
	
