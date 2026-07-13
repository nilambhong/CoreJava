package strings;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App12_StringReverse {

	public static void main(String[] args) {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter a String :");
		try {
			String str1 = br.readLine();
			String[] str2 = str1.split(" ");

			for (int i = 0; i < str2.length; i++) {

				for (int j = 0; j < str2[i].length(); j++) {
					System.out.print(str2[i].toString().charAt(str2[i].length() - 1 - j));
				}
				System.out.print(" ");

			}
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

}
