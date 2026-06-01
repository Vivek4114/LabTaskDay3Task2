package com.nit.main;

import javax.security.auth.login.AppConfigurationEntry;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.nit.sbean.CarServiceBillGenerator;

public class DisplayCarBill {
	public static void main(String[] args) {
	ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nit/config/appconfig.xml");
	CarServiceBillGenerator csbg = ctx.getBean(CarServiceBillGenerator.class);
	double finalBill = csbg.generateFinalBill();
	System.out.println("Final Bill of Car Service Bill is : " + finalBill);
	}
}
