package Practiseproblems;

public class Variables {

	public static void main(String[] args) {
		String name = "srikanth";
		System.out.println(name);
		int num = 15;
		System.out.println(num);
		float floatn = 15.3f;
		System.out.println(floatn);
		double dnum = 23.4;
		System.out.println(dnum);
		char c = 'a';
		System.out.println(c);
		boolean b = true;
		System.out.println(b);

		// assign the new value to the existing value it will overwrite the previous value
		
		int n = 15;
		n = 20;
		System.out.println(n);

		// you declare the variable and not assigning the value it will alocate later
		int n1;
		n1 = 5;
		System.out.println(n1);

		// add one variable to the another variable
		String firstname = "Sri";
		String lastname = "kanth";
		System.out.println(firstname + lastname);

		// add the three variables with comma separated list
		int n2 = 3, n3 = 4, n5 = 10;
		System.out.println(n2 + n3 + n5);
	}

}
