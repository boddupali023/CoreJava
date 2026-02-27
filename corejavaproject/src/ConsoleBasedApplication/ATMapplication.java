package ConsoleBasedApplication;

import java.util.Scanner;

public class ATMapplication {
	String name;
	double balance;
	double acountnumber;
	//withdraw
	//deposite
	//forgotpassword
	

	ATMapplication(String name, double balance, double acountnumber, int pin) {
		this.name = name;
		this.balance = balance;
		this.acountnumber = acountnumber;

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your pin");
		int PIN = sc.nextInt();
		int pin = 7890;
		if (PIN != pin) {
			System.out.println("In valid");
		}

		ATMapplication a = new ATMapplication("teja", 2000, 1234567899, 7890);
		System.out.println(a.name);
		System.out.println(a.balance);
		System.out.println(a.acountnumber);

	}

}
