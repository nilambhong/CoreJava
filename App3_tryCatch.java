package exception;

public class App3_tryCatch {

	public static void main(String[] args) {

		System.out.println("stmt-1");
		// System.out.println(10/0); Abnormal termination

		try {
			System.out.println(10 / 0); // Normal termination
		} catch (ArithmeticException e) {
			System.out.println(10 / 2);
		}
		System.out.println("stmt-2");
	}

}
