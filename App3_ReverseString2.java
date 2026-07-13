package strings;

public class App3_ReverseString2 {

	public static void main(String[] args) {

		String str = "Java";
		String reverse = new StringBuffer(str).reverse().toString();
		System.out.println("Reverse String : " + reverse);

	}

}
