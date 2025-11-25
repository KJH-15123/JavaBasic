package com.hw.model.vo4;

public class MemberController {

	Member[] m = new Member[SIZE];
	public static final int SIZE = 10;

	public int existMemberNum() {

		int memNum = 0;

		for (int i = 0; i < m.length; i++) {
			if (m[i] != null) {
				memNum++;
			}
		}

		return memNum;
	}

	public boolean checkId(String inputId) {

		boolean result = true;

		for (int i = 0; i < m.length; i++) {
			if (m[i] != null && m[i].getId().equals(inputId)) {
				result = false; // 중복 있음- 생성 불가
				break;
			}
		}

		return result;
	}

	public void insertMember(String id, String name, String password, String email, String gender, int age) {

		int index = -1;

		for (int i = 0; i < m.length; i++) {
			if (m[i] == null) {
				index = i;
				break;
			}
		}

		m[index] = new Member();
		
		m[index].setId(id);
		m[index].setName(name);
		m[index].setPassword(password);
		m[index].setEmail(email);
		m[index].setGender(gender.charAt(0));
		m[index].setAge(age);

	}

	public String searchId(String id) {
		// 아이디로 회원 조회
		String search = "";

		for (int i = 0; i < m.length; i++) {
			if (m[i]!=null&&id.equals(m[i].getId()))
				search = m[i].inform();
		}
		
		if(search.equals("")) {
			System.out.println("없는 아이디 입니다.");
		}

		return search;
	}

	public String searchName(String name) {
		// 이름으로 회원 조회
		String search = "";

		for (int i = 0; i < m.length; i++) {
			if (m[i]!=null&&name.equals(m[i].getName()))
				search = m[i].inform();
		}
		
		if(search.equals("")) {
			System.out.println("없는 이름 입니다.");
		}
		return search;
	}

	public String searchEmail(String email) {
		// 이메일로 회원 조회
		String search = "";

		for (int i = 0; i < m.length; i++) {
			if (m[i]!=null&&email.equals(m[i].getEmail()))
				search = m[i].inform();
		}
		
		if(search.equals("")) {
			System.out.println("없는 이메일 입니다.");
		}

		return search;
	}

	public Boolean updatePassword(String id, String pass) {
		// 비밀번호 변경

		int index = -1;
		boolean result = false;

		for (int i = 0; i < m.length; i++) {
			if (m[i] != null &&m[i].getId().equals(id)) {
				index = i;
			}
		}

		if (index == -1) {
			System.out.println("존재하지 않는 아이디 입니다.");
			result = false;
		} else if (index != -1) {
			result = true;
			m[index].setPassword(pass);
		} else {
			System.out.println("오류!");
		}

		return result;
	}

	public Boolean updateName(String id, String name) {
		// 이름 변경
		int index = -1;
		boolean result = false;

		for (int i = 0; i < m.length; i++) {
			if (m[i] != null &&m[i].getId().equals(id)) {
				index = i;
			}
		}

		if (index == -1) {
			System.out.println("존재하지 않는 아이디 입니다.");
			result = false;
		} else if (index != -1) {
			result = true;
			m[index].setName(name);
			;
		} else {
			System.out.println("오류!");
		}

		return result;

	}

	public Boolean updateEmail(String id, String email) {
		// 이메일 변경
		int index = -1;
		boolean result = false;

		for (int i = 0; i < m.length; i++) {
			if (m[i] != null &&m[i].getId().equals(id)) {
				index = i;
			}
		}

		if (index == -1) {
			System.out.println("존재하지 않는 아이디 입니다.");
			result = false;
		} else if (index != -1) {
			result = true;
			m[index].setEmail(email);
			;
		} else {
			System.out.println("오류!");
		}

		return result;

	}

	public Boolean delete(String id) {
		// 회원 하나 삭제

		int index = -1;
		boolean result = false;

		for (int i = 0; i < m.length; i++) {
			if (m[i] != null &&m[i].getId().equals(id)) {
				index = i;
			}
		}

		if (index == -1) {
			System.out.println("존재하지 않는 아이디 입니다.");
			result = false;
		} else if (index != -1) {
			result = true;
			m[index] = null;
		} else {
			System.out.println("오류!");
		}

		return result;

	}

	public void delete() {
		// 전체 회원 삭제
		for (int i = 0; i < m.length; i++) {
			m[i] = null;
		}
	}

	public Member[] printAll() {
		// Member객체 반환
		return m;
	}

}
