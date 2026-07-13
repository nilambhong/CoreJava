package temp;

public class MinMaxNumber {
	public static void main(String[] args) {
		int a = 121;
		int b = 26;
		int c = 25;

		if (a > b) {
			if (a > c) {
				System.out.println("a is Max");
			} else {
				System.out.println("c is Max");

			}
		} else if (b > c) {
			System.out.println("b is Max");

		} else {
			System.out.println("c is Max");

		}
	}

}
