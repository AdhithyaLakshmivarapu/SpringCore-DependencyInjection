package com.ad.sbeans;

import java.time.LocalTime;

public class WishMessageGenerator {
	LocalTime lt;
	public void setLt(LocalTime lt) {
		this.lt = lt;
	}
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
