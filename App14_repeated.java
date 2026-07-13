package strings;

public class App14_repeated {

	public static void main(String[] args) {
		String str = "StringBuffer";

		int[] count = new int[256];
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			count[ch]++;
		}
		System.out.println("Repeated Charactor : count ");
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (count[ch] > 1) {
				System.out.println(ch + " : " + count[ch]);
				count[ch] = 0;
			}
		}
		System.out.println("Non-Repeated charactors");
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (count[ch] == 1) {
				System.out.print(ch + "\t");

			}
		}

	}

}
