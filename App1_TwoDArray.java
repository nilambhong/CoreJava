package twodarray;

public class App1_TwoDArray {

	public static void main(String[] args) {

		int[][] arr = new int[3][2];
		arr[0][0] = 5;
		arr[0][1] = 10;
		arr[1][0] = 15;
		arr[2][0] = 25;
		arr[2][1] = 30;

		System.out.println("First way to print array Element");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();

		System.out.println("Second way to print array Element");

		int[][] arr2 = { { 15, 10 }, { 15, 20 }, { 25, 30 } };

		for (int x[] : arr2) {
			for (int x1 : x) {
				System.out.print(x1 + " ");
			}
			System.out.println();
		}

	}

}
