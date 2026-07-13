package exception;

public class App7_multipleCatch {

	public static void main(String[] args) throws Exception {

		try {
			// System.out.println(10/0);
			String s = null;
			System.out.println(s.length());
		} catch (ArithmeticException | NullPointerException e) {
			e.printStackTrace();

		}

	}

}
