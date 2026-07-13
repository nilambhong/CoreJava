package pattern;

public class Pattern10_Butterfly {

	public static void main(String[] args) {

		int n = 4;
		for (int rows = 1; rows <= n; rows++) {

			for (int colms = 1; colms <= rows; colms++) {
				System.out.print("*");
			}
			for (int colms = 1; colms <= (n - rows) * 2; colms++) {
				System.out.print(" ");
			}
			for (int colms = 1; colms <= rows; colms++) {
				System.out.print("*");
			}
			System.out.println();

		}
		for (int rows = n; rows >= 1; rows--) {

			for (int colms = 1; colms <= rows; colms++) {
				System.out.print("*");
			}
			for (int colms = 1; colms <= (n - rows) * 2; colms++) {
				System.out.print(" ");
			}
			for (int colms = 1; colms <= rows; colms++) {
				System.out.print("*");
			}
			System.out.println();

		}

	}

}
