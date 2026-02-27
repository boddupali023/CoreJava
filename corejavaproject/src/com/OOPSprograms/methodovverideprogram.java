package com.OOPSprograms;

class vechile{
	   void rent(int hours) {
		   System.out.println("vehicle hours+:hours");
	   }
}

class car extends vechile{
	@Override
	   void rent(int hours) {
		   int cost =100*hours;
		   System.out.println("car hors+:hours");
		   System.out.println("Car Rent For "+hours+" is"+cost);
	   }
}
class bike extends vechile{
	  
	   void rent(int hours) {
		   int cost=50*hours; 
		   System.out.println("bike Rent For "+hours+" is"+cost);
	   }
}

public class methodovverideprogram {

	public static void main(String[] args) {
       vechile v=new car();
       v.rent(4);
       vechile v1=new bike();
       v1.rent(4);
	}

}