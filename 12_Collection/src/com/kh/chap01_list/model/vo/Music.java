package com.kh.chap01_list.model.vo;

//정렬기준을 잡을 수 있는 인터페이스 Comparable을 구현해야한다.
public class Music implements Comparable<Music>{
	private String title;
	private String singer;
	
	//기본 생성자는 생략함
	
	public Music(String title, String singer) {
		super();
		this.title = title;
		this.singer = singer;
	}
	
	// 정렬 기준 잡아주기 - 어떠한 필드를 기준으로 정렬할 것인지 정의
	@Override
	public int compareTo(Music o) {
		
		int result = -3;
		//정렬 기준을 제목으로 잡기
		//현재 객체 제목.compareTo(비교대상 제목)
		result = this.getTitle().compareTo(o.getTitle());
		
		return result;
	}

	@Override
	public String toString() {
		return "Music [title=" + title + ", singer=" + singer + "]";
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSinger() {
		return singer;
	}

	public void setSinger(String singer) {
		this.singer = singer;
	}


}
