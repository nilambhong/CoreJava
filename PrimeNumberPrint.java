package temp;

public class PrimeNumberPrint {

	public static void main(String[] args) {

		for (int number = 3; number <= 100; number++) {
			boolean flag = false;
			for (int i = 2; i < number; i++) {
				if (number % i == 0) {
					flag = true;
					break;
				}

			}
			if (flag) {

			} else {
				System.out.println(" " + number);

			}
		}

	}

}
