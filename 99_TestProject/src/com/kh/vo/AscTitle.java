package com.kh.vo;

import java.util.Comparator;

public class AscTitle implements Comparator<Music> {

	@Override
	public int compare(Music o1, Music o2) {
		int result = o1.getTitle().compareTo(o2.getTitle());
		return result;
	}

}
