package exception;

public class App3_finally {

	public static void main(String[] args) {
		
		try {
			System.out.println("Inner try block");
			try {
				System.out.println(10/0);
			}
			catch(ArithmeticException e){
				System.out.println("inner catch block");
			}
		}
		catch(Exception e) {
			System.out.println("Outer catch block");
		}
		finally {
			System.out.println("Outer finally block");
		}
	}

}
