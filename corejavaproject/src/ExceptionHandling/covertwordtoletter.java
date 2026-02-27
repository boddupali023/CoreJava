package ExceptionHandling;

public class covertwordtoletter {

	public static void main(String[] args) {

//		String str="raju welcome to hyderabad";
//		String[] s=str.split(" ");
//		int n=s.length;
//		System.out.println(n);

		String str = "a2b3c4";
		StringBuilder sb = new StringBuilder();// for adding the one by one then we will use the this referal sb to the
												// append
		// String res="";
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);// charAt(i) returns the char

			if (Character.isDigit(c)) {
				int count = c-'0';
				char prev = str.charAt(i - 1);

				for (int j = 0; j < count; j++) {
					sb.append(prev);
				}
			}

		}
		System.out.println(sb);

	}
}
