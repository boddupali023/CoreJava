package ExceptionHandling;

public class covertnwordtonumber {

	public static void main(String[] args) {
		String str = "aaaabbbcccc";
		int count = 1;
		String res = "";
		for (int i = 0; i < str.length(); i++) {

			if (i < str.length()-1 && str.charAt(i) == str.charAt(i + 1)) {
				count++;

			} else {
				res = res + str.charAt(i) + count;
				count = 1;
			}

		}
		System.out.print(res);
	}
}
