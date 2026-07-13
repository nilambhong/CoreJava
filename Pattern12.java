package pattern;

public class Pattern12 {

	public static void main(String[] args) {
		int n = 5;
		for(int rows = 1 ;rows<=n;rows++) {
			//space
			for(int colms=1;colms<=(n-rows);colms++) {
				System.out.print(" ");
			}
			//star
			for(int colm=1;colm<=n;colm++) {
				if(rows==1 || rows==n ||colm==1 ||colm==n) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

}
