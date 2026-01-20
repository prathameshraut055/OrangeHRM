package com.crm.javauitlity;

import java.time.LocalDateTime;
import java.util.Random;

public class GenerateDynamicData {

	
	public static String nameWithDateAndTime(String name) {
		
		String data = LocalDateTime.now().toString().replace(';', '-');
		return name+data;
		
	}
	
	public static String dynamicName(String name) {
		
		Random r = new Random();
		int num = r.nextInt(10000);
		return name+num;
	}
}
