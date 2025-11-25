package com.kh.chap03_map.run;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.kh.chap03_map.model.vo.Snack;

public class Run {

	public static void main(String[] args) {

		// HashMap
		// [표현법] HashMap<key,value> map = new HashMap<>();

		Map map = new HashMap();

		// 1. put(key,value)
		map.put("키값", "밸류값");
		map.put(1, "1키의 값");
		map.put(2, "2키의 값");
		map.put('문', 10);

		System.out.println(map);

		// 위와같이 제네릭 없이도 여러 자료형을 추가하며 사용 가능하지만
		// 제네릭 타입을 지정하여 형변환 없이도 다룰 수 있도록 한다.

		System.out.println("=====");
		HashMap<String, Integer> map2 = new HashMap<>();

		map2.put("일", 1);
		map2.put("이", 2);
		map2.put("삼", 3);
		// map2.put(1,"일");제네릭 설정하면 자료형 제한 처리
		System.out.println(map2); // 순서 유지 안됨

		map2.put("일", 100); // 키 중복데이터 가능 확인
		System.out.println(map2); // 중복이 아니라 덮어쓰기가 된다.

		map2.put("백", 100);// value 중복 데이터 확인
		System.out.println(map2);// value 중복은 가능하다.

		// key는 식별자의 역할이기 때문에 중복 불가능
		// value는 식별자인 key로 얻어오는 값이기 때문에 중복 상관 없음

		// 2. get(Object o) : value타입
		System.out.println(map2.get("백"));
		System.out.println(map2.get("삼"));

		// 존재하지 않는 key를 입력하면 null이 반환된다.

		System.out.println(map.get("열쇠"));

		//3. size() : int
		System.out.println("담긴 데이터 개수 : "+map2.size());
		
		//4. replace(k,v) : v - key값 재배치하기
		//해당 키값을 찾아서 value로 변경해주는 메서드
		int result = map2.replace("일", 1);
		System.out.println("일 재배치 : "+map2);
		System.out.println("일 기존 값 : "+result);
		
		//키 값이 없으면 null이 뜬다
		System.out.println("==key값 없음");
		Integer result2 = map2.replace("열쇠", 999);
		System.out.println(map2);
		System.out.println(result2);
		
		
		//5. remove() : v
		int result3 = map2.remove("백");
		System.out.println("백 삭제 : "+map2);
		System.out.println("백 기존 값 : "+result3);
		
		System.out.println("=================");
		
		HashMap<String,Snack> sMap = new HashMap<>();
		sMap.put("새우깡", new Snack("매운",1500));
		sMap.put("홈런볼", new Snack("티라미수",2000));
		sMap.put("스윙칩", new Snack("달콤한",1200));
		
		System.out.println(sMap);
		//get() : s
		System.out.println(sMap.get("새우깡"));
		System.out.println(sMap.get("홈런볼"));
		System.out.println(sMap.get("프링글스"));
		
		//size()
		System.out.println("과자 종류 : "+sMap.size());
		
		//put() 메서드로 동일 키값 제시시
		sMap.put("홈런볼", new Snack("딸기 티라미수",2500));
		System.out.println(sMap.get("홈런볼"));
		
		//replace()
		sMap.replace("새우깡", new Snack("쿠키앤크림",1900));
		System.out.println(sMap.get("새우깡"));
		
		//replace() 없는 키값 제시
		System.out.println("==없는 키 제시");
		Snack s = sMap.replace("다이제", new Snack("초코비스킷",1850));
		System.out.println(sMap);
		System.out.println(s);
		
		//remove()
		Snack rSnack = sMap.remove("새우깡");
		System.out.println(sMap);
		System.out.println(rSnack);
		
		//없는 키 제시
		Snack rSnack2 = sMap.remove("초코하임");
		System.out.println(sMap);
		System.out.println(rSnack2);
		
		//Map 저장소에 담긴 데이터들을 순차적으로 접근해보기
		//for문-인덱스 없어서 불가, 향상된 for문 - 자료형이 없어서 불가,iterator도 불가
		
		//list에 복사하는 방식도 불가능
		//ArrayList<Snack>list = new ArrayList<>(sMap);
		
		//Map을 Set 계열로 바꿔서 iterator 또는 for-each문으로 키값 사용
		//2가지 방법
		
		//1. keySet 메서드 이용
		//해당 map저장소의 key만 따로 모아 set저장소에 담아 반환하는 메서드
		Set<String> keySet = sMap.keySet();
		
		//받아온 set을 iterator로 변환
		
		Iterator<String> it4 = keySet.iterator();
		//Iterator<String> it5 = new Iterator<>(); 인터페이스라 직접 생성 불가
		while(it4.hasNext()) {
			String key = it4.next();
			Snack snack = sMap.get(key);
			
			//iterator 의 remove()메서드 확인
			if(key.equals("스윙칩")){
				it4.remove(); //반복자 가장 마지막 접근 대상 상제
			}
			
			System.out.println("key :"+key);
			System.out.println("snack :"+snack);
		}
		
		//또는for each 사용
		for(String key :keySet) {
			Snack snack = sMap.get(key);
			
			System.out.println("key :"+key);
			System.out.println("snack :"+snack);
		}
		
		System.out.println("==========entrySet");
		
		sMap.put("감자깡", new Snack("소금",1250));
		sMap.put("짱구", new Snack("꿀",1450));
		sMap.put("포카칩", new Snack("어니언",1250));

		
		//2. entrySet()	메서드 이용
		
		//1) Map에 있는 Key + Value 세트를 Entry 라는 형식으로 Set저장소에 담기
		//import java.util.Map.Entry
		
		Set<Entry<String,Snack>> entrySet = sMap.entrySet();
		
		//Set 저장소에 담았으니 for-each문 또는 Iterator 이용하여 추출하기
		for(Entry ent : entrySet) {
		System.out.println(ent.getKey()); //key 반환
		System.out.println(ent.getValue()); //value 반환
		}
		
		//Iterator 변환해서 사용
		System.out.println("===Iterator");
		Iterator<Entry<String,Snack>> itEntry = entrySet.iterator();
		
		while(itEntry.hasNext()) {
			Entry<String,Snack> e = itEntry.next();
			System.out.println(e.getKey());
			System.out.println(e.getValue());
		}
		
		
		/*
		 * Map계열 특성상 순차적으로 접근할 직접적인 방법이 없고
		 * Map을 Set계열로 변환하여 반복문,list이용,iterator이용 방법으로 처리한다.
		 * 1. keySet()
		 * 2. entrySet()
		 * */
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
