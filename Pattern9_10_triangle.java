package pattern;

public class Pattern9_10_triangle {

	public static void main(String[] args) {
		int n = 4;
		for (int rows = 1; rows <= n; rows++) {
			for (int colms = 1; colms <= rows; colms++) {
				if ((rows + colms) % 2 == 0) {
					System.out.print("1");
				} else {
					System.out.print("0");
				}
			}
			System.out.println();
		}
	}

}
