package pattern;

public class Pattern1 {

	public static void main(String[] args) {

		for (int rows = 0; rows < 5; rows++) {
			for (int colms = 0; colms <= rows; colms++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
