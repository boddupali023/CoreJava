package ExceptionHandling;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		String str1 = "listen";
		String str2 = "silent";
		System.out.println(isAnagram(str1, str2)); //method calling
	}

	public static boolean isAnagram(String str1, String str2) { //method creation
		boolean value = false;
		char[] arr1 = str1.toCharArray();
		char[] arr2 = str2.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		if (Arrays.equals(arr1, arr2)) {
			value = true;
		}
		return value;

	}

}
