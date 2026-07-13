package pattern;

public class Pattern7 {

	public static void main(String[] args) {
		int n = 5;
		for (int rows = 0; rows < n; rows++) {
			for (int colms = 0; colms <= n - rows; colms++) {
				System.out.print(colms);
			}
			System.out.println();
		}
	}

}
