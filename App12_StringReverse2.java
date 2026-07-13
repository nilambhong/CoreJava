package strings;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App12_StringReverse2 {

	public static void main(String[] args) {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter a String :");
		try {
			String str1 = br.readLine();
			String[] str2 = str1.split(" ");

		for(String s:str2) {
			StringBuffer sb=new StringBuffer(s);
			System.out.print(sb.reverse().toString()+" ");
		}
		
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

}
