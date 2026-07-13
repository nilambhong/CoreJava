package wrapper;

public class App1_wrapperMethods {

	public static void main(String[] args) {

		Integer i = Integer.valueOf(10);
		System.out.println(i);

		Integer i1 = Integer.parseInt("130");
		System.out.println(i1);

		// xxxvalueOf
		System.out.println(i1.byteValue());
		System.out.println(i1.shortValue());
		System.out.println(i1.intValue());
		System.out.println(i1.longValue());
		System.out.println(i1.floatValue());
		System.out.println(i1.doubleValue());

		Double d = 10.5;
		String s = d.toString();
		System.out.println(s);

	}

}
