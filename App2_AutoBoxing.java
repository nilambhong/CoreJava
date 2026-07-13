package wrapper;

import java.util.ArrayList;

public class App2_AutoBoxing {

	public static void main(String[] args) {

		ArrayList al = new ArrayList();
		al.add(10);
		System.out.println(al);

		Integer i = 10; // autoBoxing
		// Integer i = Integer.valueOf(10)
		System.out.println(i);

		Integer I = Integer.valueOf(10);
		int i1 = I; // AutoUnBoxing
		// int i1 = I.intValue();

	}

}
