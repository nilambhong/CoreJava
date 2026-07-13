package pattern;

public class Pattern6 {

	public static void main(String[] args) {
		int n = 4;
		for (int rows = 0; rows <= n; rows++) {
			// space
			for (int colm = 0; colm <= n - rows; colm++) {
				System.out.print(" ");
			}
			for (int colm = 0; colm <= rows; colm++) {

				System.out.print("*");
			}
			System.out.println();

		}
	}

}
