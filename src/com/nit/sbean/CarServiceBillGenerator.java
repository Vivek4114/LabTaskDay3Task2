package com.nit.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("csbg")
public class CarServiceBillGenerator {
	double serviceCharge;
	double partsCost;
	double gstPercentage;
	
	public CarServiceBillGenerator() {
		serviceCharge = 1200;
		partsCost = 1800;
		gstPercentage = 18;
		
	}
//	public CarServiceBillGenerator(double serviceCharge, double partsCost, double gstPercentage) {
//		System.out.println("CarServiceBillGenerator.CarServiceBillGenerator() : 3 Param Constructor");
//		this.serviceCharge = serviceCharge;
//		this.partsCost = partsCost;
//		this.gstPercentage = gstPercentage;
//	}
	
	public double generateFinalBill() {
		double base = serviceCharge + partsCost;
		double gst = (base * gstPercentage)/100;
		 double total = base + gst;
		return total;
	}
	
	
}
