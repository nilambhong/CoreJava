package pattern;

public class Pattern2 {

	public static void main(String[] args) {
		int n = 5;
		System.out.println("First Way");
		for (int rows = 0; rows < n; rows++) {
			for (int colms = n; colms > rows; colms--) {
				System.out.print("*");
			}
			System.out.println();
		}

		System.out.println("Second Way");
		for (int rows = 0; rows < n; rows++) {
			for (int colms = 0; colms < n - rows; colms++) {
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
