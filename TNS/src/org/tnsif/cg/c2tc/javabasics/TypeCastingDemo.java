package org.tnsif.cg.c2tc.javabasics;

public class TypeCastingDemo {
	public static void main(String[] args) {
		
		int quantity=3;
		double pricePeritem= 99.50;
		double totalPrice=quantity*pricePeritem;
		
		
		
		
		
		
		
		
		
		
		double discount=10.75;
		int roundedDiscount= (int)discount;
		double finalAmount= totalPrice - roundedDiscount;
		
		System.out.println("Online shopping summary");
		System.out.println("Items Bought: "+quantity);
		System.out.println("Price per item:"+ pricePeritem);
		System.out.println("Total price: "+totalPrice);
		System.out.println("Discount: "+discount);
		System.out.println("Rounded discount: "+roundedDiscount);
		System.out.println("Final Amount: "+finalAmount);
		
	}

}
