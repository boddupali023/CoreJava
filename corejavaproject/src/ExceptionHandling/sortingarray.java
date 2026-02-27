package ExceptionHandling;

public class sortingarray {
//sorting means accending order
	public static void main(String[] args) {
		/*
		 * String[] arr= {"cat","act","apple","banana"}; Arrays.sort(arr);
		 * System.out.println(Arrays.toString(arr)); }
		 */
//another method
		String[] str = { "cat", "act", "apple", "banana" };

		for (int i = 0; i < str.length; i++) {
			for (int j = 0; j < str.length; j++) {
				if (str[i].compareTo(str[j]) < 0) {
					String temp = str[i];
					str[i] = str[j];
					str[j] = temp;
				}
			}
		}

		for (String s : str) {
			System.out.print(s + " ");
		}
	}
}
