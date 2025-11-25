package com.kh.chap05_object.model.dao;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import com.kh.chap05_object.model.vo.Phone;

public class ObjectDao {
	
	//파일 출력
	
	public void fileSave() {
		//데이터들을 객체에 담아 해당 객체를 파일에 출력해보기
		
		Phone p = new Phone("아이폰17",1390000,"애플");
		
		//객체 데이터를 파일로 내보낼 스트림
		//ObjectOutputStream
		
		try(ObjectOutputStream oos
				= new ObjectOutputStream(new FileOutputStream("d_object.txt"))){
			
			//객체 데이터를 파일로 출력하는 메서드
			//oss.writeObject(객체)
			
			oos.writeObject(p);
			
		} catch(IOException e){
			e.printStackTrace();
		}
		
		
	}
	
	public void fileRead() {
		
		//객체 입력용 스트림
		//보조스트림 : ObjectInputStream
		//기반스트림 : FileInputStream
		
		try(ObjectInputStream ois = 
				new ObjectInputStream(new FileInputStream("d_object.txt"))){
			//객체 타입을 읽어오는 메서드
			//ois.readObject : Object
			
			Phone p = (Phone)ois.readObject(); //반환타입이 Object이기 때문에 다운캐스팅
			
			System.out.println(p);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
