package pattern;

public class Pattern5 {

	public static void main(String[] args) {
		int n = 4;
		int m = 5;
		for (int rows = 0; rows <= n; rows++) {
			for (int colm = 0; colm <= m; colm++) {
				if (rows == 0 || rows == n || colm == 0 || colm == m) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

}
