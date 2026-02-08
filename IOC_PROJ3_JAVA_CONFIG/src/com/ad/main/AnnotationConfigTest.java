package com.ad.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ad.cnfg.AppConfig;
import com.ad.sbeans.WishMessageGenerator;

public class AnnotationConfigTest {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		WishMessageGenerator gen = (WishMessageGenerator) ctx.getBean("wmg");
		String msg = gen.generator("Aditya");
		System.out.println(msg);
		ctx.close();

	}

}
