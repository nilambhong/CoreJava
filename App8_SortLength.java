package strings;

public class App8_SortLength {
	public static void main(String[] args) {
		String[] str = { "abcd", "abc", "a", "abcdef", "abcde" ,"abcd"};

		System.out.println("Unsorted Array");
		for (String x : str) {
			System.out.print(" "+x);
		}
		
		for (int i = 0; i < str.length - 1; i++) {
			for (int j = i + 1; j < str.length; j++) {
				if (str[i].length() > str[j].length()) {
					String temp;
					temp = str[i];
					str[i] = str[j];
					str[j] = temp;

				}
				
			}

		}
		
		System.out.println();
		
		System.out.println("Sorted String Array");
		for (String x : str) {
			System.out.print(" "+x);
		}

	}

}
