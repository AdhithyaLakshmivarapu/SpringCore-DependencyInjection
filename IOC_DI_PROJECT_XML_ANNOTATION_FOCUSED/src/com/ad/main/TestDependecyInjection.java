package com.ad.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.ad.sbeans.WishMessageGenerator;

public class TestDependecyInjection {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/ad/cnfg/applicationContext.xml");
		Object obj = ctx.getBean("wmg");
		WishMessageGenerator generator = (WishMessageGenerator) obj;
		String msg = generator.MessageGenerator("Aditya");
		System.out.println(msg);
	}
}
