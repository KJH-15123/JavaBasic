package com.kh.chap02_string.run;

import com.kh.chap02_string.StringMethod;
import com.kh.chap02_string.StringPoolTest;
import com.kh.chap02_string.StringTokenizerTest;

public class StringRun {

	public static void main(String[] args) {
		StringPoolTest spt = new StringPoolTest();
		//System.out.println(spt.hashCode());
		//spt.method01();
		//spt.method02();
		//spt.method03();
		
		StringMethod sm = new StringMethod();
		//sm.method01();
		
		StringTokenizerTest st = new StringTokenizerTest();
		//st.method01();
		st.method02();
		
		
		
	}

}
