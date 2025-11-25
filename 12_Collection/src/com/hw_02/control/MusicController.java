package com.hw_02.control;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.hw_02.vo.AscTitle;
import com.hw_02.vo.Music;

public class MusicController {

	List list = new ArrayList();

	public int addList(Music music) {

		try {
			if (list.contains(music)) {
				return 0;
			}

			list.add(music);

		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
		return 1;
	}

	public int addAtZero(Music music) {

		try {
			list.add(0, music);
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
		return 1;
	}

	public List printAll() {

		return list;
	}

	public Music searchMusic(String title) {

		int num = list.size();

//		for(Object o : list) {
//			if(((Music)o).getTitle().equals(title)){
//			return (Music)o;
//			}	
//		}
//		이런 식으로 찾을 수도 있음

		for (int i = 0; i < num; i++) {

			if (((Music) list.get(i)).getTitle().equals(title)) {
				return (Music) list.get(i);
			}
		}

		return null;
	}

	public Music removeMusic(String title) {

		int num = list.size();

		for (int i = 0; i < num; i++) {

			if (((Music) list.get(i)).getTitle().equals(title)) {
				return (Music) list.remove(i);
			}
		}

		return null;
	}

	public Music setMusic(String title, Music music) {

		int num = list.size();

		for (int i = 0; i < num; i++) {

			if (((Music) list.get(i)).getTitle().equals(title)) {
				Music result = (Music) list.get(i);
				list.set(i, music);
				return result;
			}
		}

		return null;
	}

	public int ascTitle() {

		Collections.sort(list, new AscTitle());

		return 1;
	}

	public int descSinger() {

		Collections.sort(list, new Comparator<Music>() {

			@Override
			public int compare(Music o1, Music o2) {
				return o2.getSinger().compareTo(o1.getSinger());
			}

		});

		return 1;
	}

}
