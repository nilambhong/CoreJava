package pattern;

public class Pattern11 {

	public static void main(String[] args) {
		int n = 5;
		for(int rows = 1 ;rows<=n;rows++) {
			//space
			for(int colms=1;colms<=(n-rows);colms++) {
				System.out.print(" ");
			}
			//star
			for(int colm=1;colm<=n;colm++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
