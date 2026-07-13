package strings;

public class App9_vowels {

	public static void main(String[] args) {

		String str = "Education";

		char[] ch = str.toCharArray();
		System.out.println("Vowels in String are : ");
		
		for (int i = 0; i < ch.length; i++) {
			if (ch[i] == 'A' || ch[i] == 'E' || ch[i] == 'I' || ch[i] == 'O' || ch[i] == 'U' || ch[i] == 'a'
					|| ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u') {
				System.out.print(ch[i] + " ");
			}
		}

	}

}
