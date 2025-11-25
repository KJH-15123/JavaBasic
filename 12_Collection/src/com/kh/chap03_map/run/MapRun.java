package com.kh.chap03_map.run;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.kh.chap03_map.model.vo.Snack;

public class MapRun {

	public static void main(String[] args) {
		
		//HashMap
		//[표현법] HashMap<key,value> map = new HashMap<>();
		Map map = new HashMap();
		
		//1.put(key,value) 
		map.put("키입니다", 10);
		map.put(10,"10키의 값");
		map.put('문', "문자열");
		
		System.out.println(map);
		
		//위와같이 제네릭 없이도 여러 자료형을 추가하며 사용 가능하지만 
		//제네릭 타입을 지정하여 형변환 없이도 다룰 수 있도록 한다.
		
		//key 자료형은 문자열만 허용 , value 는 int만 허용
		HashMap<String,Integer> map2 = new HashMap<>();
		
		map2.put("일", 1);
		map2.put("이", 2);
		map2.put("삼", 3);
		//map2.put(1, "일"); 제네릭 설정하면 자료형 제한 처리
		System.out.println(map2);//순서 유지 안됨
		
		map2.put("일", 100);//키 중복데이터 가능 확인
		//put 메소드 수행시 기존 key를 제시하면 해당 key에 value가 덮어쓰기된다.
		System.out.println(map2);//100 
		
		map2.put("백", 100);//value 중복데이터 확인
		//value 데이터는 중복 가능(key만 다르면 된다)
		System.out.println(map2);
		
		//key는 식별자의 역할이기 때문에 중복 불가능
		//value는 식별자인 key로 얻어오는 값이기 때문에 중복 상관 없음
		
		//2.get(Object o) : value타입
		System.out.println(map2.get("백"));
		System.out.println(map2.get("일"));
		
		//존재하지 않는 key를 입력하면 null이 반환된다
		System.out.println(map2.get("열쇠"));//null
		
		//3.size() : int
		System.out.println("담긴 데이터 개수 : "+map2.size());
		
		//4.replace(k,v) : v
		//해당 키값을 찾아서 value로 변경해주는 메소드
		int result = map2.replace("백", 1000);
		System.out.println(map2);
		System.out.println(result);//기존값(value) 반환
		
		//result = map2.replace("열쇠", 999);
		//System.out.println(map2);
		//System.out.println(result);
		
		//5.remove(Object o) : v
		int result2 = map2.remove("백");
		System.out.println(map2);
		System.out.println(result2);//삭제된 value 반환
		
		System.out.println("=========================");
		
		
		HashMap<String,Snack> sMap = new HashMap<>();
		sMap.put("빈츠", new Snack("초코",500));
		sMap.put("눈을감자", new Snack("감자맛",550));
		sMap.put("홈런볼", new Snack("티라미수맛",770));
		
		System.out.println(sMap);
		
		//get()
		System.out.println(sMap.get("빈츠"));
		//없는 키값 제시시 null 반환
		System.out.println(sMap.get("새우깡"));
		
		//size()
		System.out.println(sMap.size());//3
		
		//put() 메소드로 동일 키값 제시시 기존 키값에 value가 덮어쓰기
		sMap.put("홈런볼", new Snack("딸기티라미수맛",990));
		System.out.println(sMap);
		//replace() 기존 키값에 해당하는 value 변경
		sMap.replace("빈츠", new Snack("쿠키앤크림맛",560));
		System.out.println(sMap);
		
		//replace() 없는 키값 제시시 아무런 일도 일어나지 않음(반환값은 null)
		Snack s = sMap.replace("다이제", new Snack("초코비스킷",1500));
		System.out.println(sMap);
		System.out.println(s);//null
		
		//remove()
		Snack remove = sMap.remove("홈런볼");
		System.out.println(sMap);
		System.out.println(remove);
		
		remove = sMap.remove("초코하임");
		//없는 키값 제시시
		System.out.println(remove); //null
		
		System.out.println("========================");
		
		//Map 저장소에 담긴 데이터들을 순차적으로 접근해보기
		//for문, 향상된 for문
		
		//불가능 
//		for(Snack sn : sMap) {
//		}
		
		//list의 생성자에 넣어서 처리 불가능
		//ArrayList<Snack> list = new ArrayList<>(sMap);
		
		//Map을 Set계열로 바꿔서 iterator 또는 for-each문으로 키값 사용
		//2가지 방법
		
		//1.keySet() 메소드 이용
		//해당 map저장소의 key만 따로 모아 set 저장소에 담아 반환하는 메소드
		Set<String> keySet = sMap.keySet();
		
		//받아온 set을 iterator로 변환
		Iterator<String> itKey = keySet.iterator();
		
		//반복문 이용 
		while(itKey.hasNext()) {
			String key = itKey.next();
			Snack snack = sMap.get(key);
			
			//iterator 의 remove() 메소드 확인
			if(key.equals("눈을감자")) {
				itKey.remove();//반복자의 가장 마지막 접근 대상 삭제 
			}
			
			System.out.println("key : "+key);
			System.out.println("snack : "+snack);
		}
		
		System.out.println("set 확인");
		System.out.println(keySet);
		
		
		System.out.println("======for-each======");
		//또는 for each 사용
		for(String key : keySet) {
			Snack snack = sMap.get(key);
			
			System.out.println("key : "+key);
			System.out.println("snack : "+snack);
		}
		
		System.out.println("========entrySet=========");
		//2.entrySet() 메소드 이용
		
		//1)Map에 있는 key + Value 세트를 Entry 라는 형식으로 Set저장소에 담기
		//import java.util.Map.Entry;
		sMap.put("감자깡", new Snack("소금맛",255));
		sMap.put("짱구", new Snack("꿀맛",325));
		sMap.put("포카칩", new Snack("어니언맛",456));
		
		Set<Entry<String,Snack>> entrySet = sMap.entrySet();
		
		//Set저장소에 담았으니 for-each문 또는 iterator 이용하여 추출해보기 
		for(Entry<String,Snack> e : entrySet) {
			System.out.println(e.getKey()); // getKey() key 반환
			System.out.println(e.getValue()); // getValue() value 반환
		}
		
		
		//Iterator 변환해서 사용
		System.out.println("=====Iterator=====");
		Iterator<Entry<String,Snack>> itEntry = entrySet.iterator();
		
		while(itEntry.hasNext()) {
			Entry<String,Snack> e = itEntry.next();
			System.out.println(e.getKey());
			System.out.println(e.getValue());
		}
		
		/*
		 * Map계열 특성상 순차적으로 접근할 직접적인 방법이 없고 
		 * Map을 Set계열로 변환하여 반복문,list이용,iterator이용 방법으로 처리한다.
		 * 1.keySet() 
		 * 2.entrySet() 
		 * */
		
		
		
		
	}

}
