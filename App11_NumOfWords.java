package strings;

public class App11_NumOfWords {

	public static void main(String[] args) {

		String str1 = "I am learning java8 ";

		String[] str2 = str1.trim().split("\\s+");
		System.out.println("Number of words in String : " + str2.length);

		char[] ch = str1.toCharArray();
		int counter = 0;
		for (int i = 0; i < ch.length; i++) {
			if (ch[i] == '$' || ch[i] == '@' || ch[i] == '#') {
				System.out.println("Special Charactors in String : " + ch[i]);
				counter++;
			}
		}
		System.out.println("Number of Special Characters : " + counter);

		int counter2 = 0;
		System.out.print("Digits in String : ");
		for (int i = 0; i < ch.length; i++) {
			boolean b = Character.isDigit(ch[i]);
			if (b) {
				System.out.print(ch[i] + " ");
				counter2++;
			}
		}
		System.out.println();
		System.out.println("Number of Digits : " + counter2);

	}

}
