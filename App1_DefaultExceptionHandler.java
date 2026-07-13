package exception;

public class App1_DefaultExceptionHandler {

	public static void main(String[] args) {
		doStuff();
		System.out.println(10 / 0);

	}

	public static void doStuff() {
		doMoreStuff();
		//System.out.println(10 / 0);
		System.out.println("Hiii");

	}

	public static void doMoreStuff() {
		System.out.println("Hello");
		 System.out.println(10 / 0);
	}

}
