package wrapper;

public class App1_wrapper {

	public static void main(String[] args) {
		Integer I1 = new Integer(10); // deprecated bcoz of valueOf method
		Integer i = Integer.valueOf(I1);
		System.out.println(i);
		
		String s ="123";
		Integer str = Integer.valueOf(s);
		System.out.println(str);

		Integer i1 = Integer.parseInt("130");
		System.out.println(i1);
		System.out.println(i1.byteValue());

	}

}
