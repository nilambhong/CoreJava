package strings;

public class App4_Method {

	public static void main(String[] args) {

		String s1 = "Hello World";

		// split
		String[] s2 = s1.split("l");
		System.out.println("Split ");
		for (String s : s2) {
			System.out.println(s);
		}

		System.out.println("Split");
		String[] s3 = s1.split("l", 1);
		
		for (String s : s2) {
			System.out.println(s);
		}

		// contains
		System.out.println(s1.contains("W"));

		// replace
		System.out.println(s1.replace("Hello", "Hiii"));

		// substring
		System.out.println("Substring : " + s1.substring(1, 4));

		// concatenation
		String s4 = "Hii";
		System.out.println("Concatination: " + s1.concat(s4));
		
		
		

		
		
	}

}
