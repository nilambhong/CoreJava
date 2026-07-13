package methodoverload;

public class MethodOverLoad {

	public static void Add(int a, int b) {
		int add = a + b;
		System.out.println("Sum of Two numbers is :" + add);
	}

	public static void Add(int a, int b, int c) {
		int add = a + b + c;
		System.out.println("Sum of Three numbers is :" + add);

	}

	public static void main(String[] args) {

		Add(2, 3);
		Add(1, 2, 3);

	}

}
