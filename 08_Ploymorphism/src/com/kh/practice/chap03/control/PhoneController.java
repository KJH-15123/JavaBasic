package com.kh.practice.chap03.control;

import com.kh.practice.chap03.inter.Phone;
import com.kh.practice.chap03.member.GalaxyNote9;
import com.kh.practice.chap03.member.V40;

public class PhoneController {

	String[] result = new String[2];

	public String[] method() {

		Phone[] ph = new Phone[2];

		Phone gx = new GalaxyNote9();
		Phone v40 = new V40();
		ph[0] = gx;
		ph[1] = v40;

		String[] s = new String[2];

		for (int i = 0; i < s.length; i++) {

			if (ph[i] instanceof GalaxyNote9) {
				s[i] = ((GalaxyNote9) ph[i]).printinformation();
			}
			if (ph[i] instanceof V40) {
				s[i] = ((V40) ph[i]).printinformation();
			}
		}

		return s;
	}

}
