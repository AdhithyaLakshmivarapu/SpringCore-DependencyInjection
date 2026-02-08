package com.ad.sbeans;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("wmg")
public class WishMessageGenerator {
	@Autowired
	private  LocalTime lt;
	
	public String MessageGenerator(String user) {
		
		int hour = lt.getHour();
		if(hour<12) {
			return "Good Morning "+user;
		}else if(hour<16){
			return "Good Afternoon "+user;
		}else {
			return "Good Evening "+user;
		}
	}
	
	
}
