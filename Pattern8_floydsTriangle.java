package pattern;

public class Pattern8_floydsTriangle {

	public static void main(String[] args) {
		int n = 5;
		int num = 1;
		for (int rows = 1; rows <= n; rows++) {
			for (int colms = 1; colms <= rows; colms++) {
				System.out.print(num);
				num++;
			}
			System.out.println();
		}
	}

}
