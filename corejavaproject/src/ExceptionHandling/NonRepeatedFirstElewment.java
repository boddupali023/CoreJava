package ExceptionHandling;

public class NonRepeatedFirstElewment {

	public static void main(String[] args) {
		String str = "swiss";//0 1 2 4
		char r = 0;
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (str.indexOf(ch) == str.lastIndexOf(ch)) {
				r = ch;
				// System.out.println(r); o/p: w i
				 break;

			}

		}
		System.out.println(r);

	}
}
