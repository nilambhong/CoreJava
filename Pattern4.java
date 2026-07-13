package pattern;

public class Pattern4 {

	public static void main(String[] args) {
		char ch = 'A';
		for (int rows = 0; rows < 5; rows++) {
			for (int colms = 0; colms <= rows; colms++) {
				System.out.print(ch);
				ch++;
			}
			System.out.println();
		}
	}

}
