package strings;

public class App6_Immutable {

	public static void main(String[] args) {

		String s1 = "Java";
		System.out.println(s1);
		System.out.println("Hashcode of S1 : " + s1.hashCode());
		s1 = "Java8";
		System.out.println(s1);
		System.out.println("Hashcode of S1 : " + s1.hashCode());

	}

}
