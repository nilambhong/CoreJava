package exception;

public class App8_CustomizedException {

	public static void main(String[] args) throws Exception {
		
		int age = 17;

		if (age < 18) {
			throw new tooYoungException("plz wait.. some time. your age is too small to  drive vehicle. ");
		} else {
			System.out.println("You can drive vehicle");
		}
	}

}

class tooYoungException extends RuntimeException {

	tooYoungException(String msg) {
		super(msg);
	}
}
