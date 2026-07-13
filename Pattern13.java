package pattern;

public class Pattern13 {

	public static void main(String[] args) {
		int n = 4;
		for (int rows = 1; rows <= n; rows++) {
			for (int colms = 1; colms <= n - rows; colms++) {
				System.out.print(" ");
			}
			for (int colm = 1; colm <= (2 * rows) - 1; colm++) {
				System.out.print("*");
			}

			System.out.println();
		}
		for (int rows = n; rows >= 1; rows--) {
			for (int colms = 1; colms <= n - rows; colms++) {
				System.out.print(" ");
			}
			for (int colm = 1; colm <= (2 * rows) - 1; colm++) {
				System.out.print("*");
			}

			System.out.println();
		}
	}

}
