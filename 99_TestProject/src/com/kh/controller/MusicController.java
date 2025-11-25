package com.kh.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import com.kh.vo.AscTitle;
import com.kh.vo.Music;

public class MusicController {

	List<Music> list = new ArrayList<>();

	public int addList(Music music) {

		boolean result = list.add(music);
		return result ? 1 : 0;

	}

	public int addAtZero(Music music) {

		list.add(0, music);
		if (list.get(0) == music) {
			return 1;
		} else {
			return 0;
		}

	}

	public List<Music> printAll() {

		return list;
	}

	public Music searchMusic(String title) {

		Iterator<Music> e = list.iterator();
		while (e.hasNext()) {
			Music song = e.next();
			if (song.getTitle().equals(title)) {
				return song;
			}
		}

		return null;
	}

	public Music removeMusic(String title) {

		Iterator<Music> e = list.iterator();
		while (e.hasNext()) {
			Music song = e.next();
			if (song.getTitle().equals(title)) {
				e.remove();
				return song;
			}
		}

		return null;

	}

	public Music setMusic(String title, Music music) {
		
		for (int i = 0; i < list.size(); i++) {
			if(list.get(i).getTitle().equals(title)) {
				list.set(i, music);
				return list.get(i);
			}
		}
		return null;
	}

	public int ascTitle() {
		
		Collections.sort(list, new AscTitle());
		return 1;

	}

	public int descSinger() {

		Collections.sort(list);

		return 1;

	}

}
