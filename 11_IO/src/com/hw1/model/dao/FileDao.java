package com.hw1.model.dao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileDao {

	Scanner sc = new Scanner(System.in);

	public FileDao() { // 기본 생성자

	}

	public void FileSave() { // 내용 입력받아 파일에 출력

		StringBuilder sb = new StringBuilder();

		System.out.println("파일에 저장할 내용을 반복해서 입력하시오");
		System.out.println("(\"exit\"를 입력하면 내용 입력 끝)");
		while (true) {
			String input = sc.nextLine();
			if (input.equals("exit")) {
				break;
			} else {
				sb.append(input);
				sb.append("\n");
			}

		}

		System.out.println("저장하시겠습니까?(y/n)");
		String input = sc.next();
		sc.nextLine();
		if (input.equalsIgnoreCase("y")) {
			System.out.println("저장할 파일명을 입력해주세요");
			String name = sc.nextLine();

			try (BufferedWriter bw = new BufferedWriter(new FileWriter(name + ".txt"))) {
				bw.write(sb.toString());
				System.out.println("\"" + name + ".txt" + "\"" + "파일에 해당\n" + sb + "\n데이터 출력");
				System.out.println("\"" + name + ".txt" + "\"" + "파일에 성공적으로 저장하였습니다.");

			} catch (IOException e) {
				e.printStackTrace();
			} finally {

			}
		} else {
			System.out.println("다시 메뉴로 돌아갑니다.");
			return;
		}

	}

	public void fileOpen() { // 파일 결과를 콘솔에 춝력

		System.out.println("열기 할 파일명 : ");
		String name = sc.nextLine();

		try (BufferedReader br = new BufferedReader(new FileReader(name + ".txt"))) {

			String result = "";
			while ((result = br.readLine()) != null) {
				System.out.println(result);
			}

		} catch (FileNotFoundException e) {
			System.out.println("존재하는 파일이 없습니다.");
		} catch (IOException e) {
			e.printStackTrace();
		} finally {

		}

	}

	public void fileEdit() { // 입출력을 통해 내용을 추가해 수정

		System.out.println("수정할 파일 명 : ");
		String name = sc.nextLine();

		try (BufferedReader br = new BufferedReader(new FileReader(name + ".txt"))) {

			String result = null;
			StringBuilder sb = new StringBuilder();
		
			while ((result = br.readLine()) != null) {
				System.out.println(result);
				sb.append(result);
				sb.append("\n");
			}
			System.out.println("파일에 추가할 내용을 입력하시오 : ");
			System.out.println("(종료는 exit 입력)");
			while (true) {
				String input = sc.nextLine();

				if (input.equals("exit")) {
					break;
				} else {
					sb.append(input+"\n");
				}
			}
			
			
			System.out.println("변경된 내용을 파일에 추가하시겠습니까?(y/n)");
			String y = sc.next();
			sc.nextLine();
			
			
			try (BufferedWriter bw = new BufferedWriter(new FileWriter(name + ".txt"))) {
				if (y.equalsIgnoreCase("y")) {
					bw.write(sb.toString());
					System.out.println("\"" + name + ".txt" + "\"" + "파일에 성공적으로 변경되었습니다.");
				} else {
					System.out.println("내용 수정 취소");
				}
			}

		} catch (FileNotFoundException e) {
			System.out.println("존재하는 파일이 없습니다.");
		} catch (IOException e) {
			e.printStackTrace();
		} finally {

		}

	}

}
