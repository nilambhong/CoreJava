package number;

public class Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num = 12322;

		// prime number or not
		if (num <= 1) {
			System.out.println("It is  not prime");
		} else {
			for (int i = 2; i < num / 2; i++) {
				if (num % i == 0) {
					System.out.println("It is not prime");
					break;
				}

			}

		}

		// Reverse
		int rev = 0;

		while (num > 0) {
			int lastdigit = num % 10;
			rev = (rev * 10) + lastdigit;
			num = num / 10;

		}
		System.out.println(rev);

		// pallindromme
		if (num == rev) {
			System.out.println("Pallindrome");

		} else {
			System.out.println("Not Pallindrome");

		}

	}

}
