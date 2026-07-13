package strings;

public class App1_String {

	public static void main(String[] args) {
		String str1 = new String("Pune");
		String str2 = "Mumbai";
		System.out.println(str1 + str2);

		int num = 5;

		System.out.println(str1 + num);

		// String length
		System.out.println("Length of str1 " + str1.length());
		System.out.println("Length of str2 " + str2.length());

		String s1 = "pune";
		String s2 = "PUNE";
		String s3 = "Mumbai";
		// equals
		System.out.println("Equals :" + s1.equals(s2));
		System.out.println("Equals :" + s1.equals(s3));

		// equalsIgnoreCase
		System.out.println("Equals : " + s1.equalsIgnoreCase(s2));
		System.out.println("Equals : " + s1.equalsIgnoreCase(s3));

		// Compares equal or not
		System.out.println("Compares : " + s1.compareTo(s2));
		System.out.println("compares : " + s1.compareTo(s3));

		// compare by ignoring case
		System.out.println("Compares by ignoring case :" + s1.compareToIgnoreCase(s2));
		System.out.println("compares by ignoring case : " + s1.compareToIgnoreCase(s3));
		
		
		
	}

}
