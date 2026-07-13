package wrapper;

public class App2_internal {

	public static void main(String[] args) {

		Integer x = new Integer(10); //deprecated
		Integer y = new Integer(10);
		System.out.println(x == y); // false

		Integer x1 = new Integer(10);
		Integer y1 = 10;
		System.out.println(x1 == y1);// false

		Integer x2 = 10;
		Integer y2 = 10;
		System.out.println(x2 == y2); // true

		Integer x3 = 100;
		Integer y3 = 100;
		System.out.println(x3 == y3); // true

		Integer x4 = 1000;
		Integer y4 = 1000;
		System.out.println(x4 == y4); // false

		Float f1 = 10.0f;
		Float f2 = 10.0f;
		System.out.println(f1 == f2); // false

		Boolean b1 = false;
		Boolean b2 = false;
		System.out.println(b1 == b2); // true

		Integer i1 = Integer.valueOf(100);
		Integer i2 = Integer.valueOf(100);
		System.out.println(i1 == i2);

	}

}
