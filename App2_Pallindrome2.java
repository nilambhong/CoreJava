package strings;

public class App2_Pallindrome2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = new String("racecar");
		StringBuilder sb = new StringBuilder(str).reverse();
		//sb.reverse();
		System.out.println(sb.toString().equals(str));

	}

}
