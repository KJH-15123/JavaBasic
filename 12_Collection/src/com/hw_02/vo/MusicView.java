package com.hw_02.vo;

import java.util.List;
import java.util.Scanner;

import com.hw_02.control.MusicController;

public class MusicView {

	Scanner sc = new Scanner(System.in);
	MusicController mc = new MusicController();

	public void mainMenu() {

		while (true) {
			System.out.println("**** 메인 메뉴 ****");
			System.out.println("1. 마지막 위치에 곡 추가");
			System.out.println("2. 첫 위치에 곡 추가");
			System.out.println("3. 전체 곡 목록 추가");
			System.out.println("4. 특정 곡 검색");
			System.out.println("5. 특정 곡 삭제");
			System.out.println("6. 특정 곡 정보 수정");
			System.out.println("7. 곡명 오름차순 정렬");
			System.out.println("8. 가수명 내림차순 정렬");
			System.out.println("9. 종료");
			System.out.println("메뉴 번호 선택 : ");

			int input = 0;

			try {
				input = sc.nextInt();
				sc.nextLine();
			} catch (Exception e) {
				e.printStackTrace();
			}

			switch (input) {
			case 1:
				addList();
				break;
			case 2:
				addAtZero();
				break;
			case 3:
				printAll();
				break;
			case 4:
				searchMusic();
				break;
			case 5:
				removeMusic();
				break;
			case 6:
				setMusic();
				break;
			case 7:
				ascTitle();
				break;
			case 8:
				descSinger();
				break;
			case 9:
				System.out.println("종료");
				return;
			default:
				System.out.println("없는 번호입니다. 다시 시작합니다.");
				continue;
			}
		}
	}

	public void addList() {
		System.out.println("== 곡 입력 메뉴 ==");
		System.out.println("곡명 :");
		String song = sc.nextLine();
		System.out.println("가수명 : ");
		String singer = sc.nextLine();

		int result = mc.addList(new Music(song, singer));
		if (result == 1) {
			System.out.println("추가 성공");
		} else {
			System.out.println("추가 실패");
		}

	}

	public void addAtZero() {
		System.out.println("== 곡 입력 메뉴 ==");
		System.out.println("곡명 :");
		String song = sc.nextLine();
		System.out.println("가수명 : ");
		String singer = sc.nextLine();

		int result = mc.addAtZero(new Music(song, singer));

		if (result == 1) {
			System.out.println("추가 성공");
		} else {
			System.out.println("추가 실패");
		}
	}

	public void printAll() {

		List list = mc.printAll();

		for (Object o : list) {
			System.out.println(o);
		}

	}

	public void searchMusic() {
		System.out.println("**** 특정 곡 검색 ****");
		System.out.println("곡명 :");
		String song = sc.nextLine();

		Music result = mc.searchMusic(song);
		if (result == null) {
			System.out.println("검색한 곡이 없습니다.");
		} else {
			System.out.println("검색한 곡은 " + result + "입니다.");
		}

	}

	public void removeMusic() {
		System.out.println("**** 특정 곡 삭제 ****");
		System.out.println("곡명 :");
		String song = sc.nextLine();

		Music result = mc.removeMusic(song);
		if (result == null) {
			System.out.println("삭제할 곡이 없습니다.");
		} else {
			System.out.println(result + "를 삭제했습니다.");

		}

	}

	public void setMusic() {
		System.out.println("**** 특정 곡 정보 수정 ****");

		System.out.println("검색할 곡 명 :");
		String song = sc.nextLine();

		System.out.println("수정할 곡 명 :");
		String song2 = sc.nextLine();
		System.out.println("수정할 가수 명 :");
		String author2 = sc.nextLine();

		Music result = mc.setMusic(song, new Music(song2, author2));

		if (result == null) {
			System.out.println("삭제할 곡이 없습니다.");
		} else {
			System.out.println(result + "를 변경했습니다.");

		}

	}

	public void ascTitle() {
		int result = mc.ascTitle();

		if (result == 0) {
			System.out.println("정렬 실패");
		} else {
			System.out.println("정렬 성공");
		}
	}

	public void descSinger() {
		int result = mc.descSinger();

		if (result == 0) {
			System.out.println("정렬 실패");
		} else {
			System.out.println(result + "정렬 성공");
		}
	}
}
