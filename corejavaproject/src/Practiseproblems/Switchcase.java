package Practiseproblems;

import java.util.Scanner;

public class Switchcase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("these are the orders");
		System.out.println("1.pizza");
		System.out.println("2.burger");
		System.out.println("3.biryani");
		System.out.println("choose your option");
		int choose = sc.nextInt();
		switch (choose) {
		case 1:
			String order = sc.next();
			System.out.println("pizza is ready");
			break;
		case 2:
			System.out.println("burger is ready");
			break;
		case 3:
			System.out.println("biryani is ready");
			break;
		}
	}
}