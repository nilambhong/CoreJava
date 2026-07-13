package pattern;

public class Pattern3 {

	public static void main(String[] args) {

		for (int rows = 1; rows < 5; rows++) {
			for (int colms = 1; colms <= rows; colms++) {
				System.out.print(colms);
			}
			System.out.println();
		}
	}

}
