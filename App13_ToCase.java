package strings;

public class App13_ToCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "java";
		System.out.println("String in upper Caase : " + str1.toUpperCase());

		String str2 = "JAVA";
		System.out.println("String in Lower Case : " + str2.toLowerCase());

		String s11 = "nilam";
		String s12=s11.toLowerCase();
		String s13 =s11.toUpperCase();
		String s14 = s11.toString();		
		System.out.println(s12==s11);
		System.out.println(s13==s11);
		System.out.println(s14==s11);
		System.out.println(s12.hashCode());
		System.out.println(s11.hashCode());
		System.out.println(s14.hashCode());
	}

}
