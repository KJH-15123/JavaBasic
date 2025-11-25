package com.kh.vo;

import java.util.Objects;

public class Music implements Comparable<Music> {
	String title;
	String singer;
	
	
	public Music() {
		
	}
	
	public Music(String title, String singer) {
		super();
		this.title = title;
		this.singer = singer;
	}

	@Override
	public int hashCode() {
		return Objects.hash(singer, title);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Music other = (Music) obj;
		return Objects.equals(singer, other.singer) && Objects.equals(title, other.title);
	}

	@Override
	public String toString() {
		return title +" - "+ singer;
	}
	
	@Override
	public int compareTo(Music o) {
		int result = o.getSinger().compareTo(this.getSinger());
		return result;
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
