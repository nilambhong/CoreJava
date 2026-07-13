package strings;

import java.util.Arrays;

public class App10_Anagram {

	public static void main(String[] args) {

		String str1 = "MAMA";
		String str2 = "AMAM";

		char[] ch1 = str1.toCharArray();
		char[] ch2 = str2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		if (str1.length() == str2.length()) {

			boolean b = Arrays.equals(ch1, ch2);
			if (b) {
				System.out.println("Strings are Anagram");
			} else {
				System.out.println("Strings are Not Anagram");
			}

		} else {
			System.out.println("Strings are Not Anagram");
		}

	}

}
