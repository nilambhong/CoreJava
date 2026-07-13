package arr;

import java.util.Arrays;

public class pivot3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer[] arr = { 11, 5, 3, 19, 17, 12 };

		Arrays.sort(arr);

		int pivot = 20;

		if (pivot < arr[0]) {
			System.out.println(arr[0]);
		} else if (pivot > arr[arr.length - 1]) {
			System.out.println(arr[arr.length - 1]);

		}
		// int pre=arr[0];
		// int post= arr[arr.length-1];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] == pivot) {
				System.out.println("Nearest Element : " + arr[i]);
			} 
			else if (arr[i] > pivot & arr[i - 1] < pivot) {
				int post = arr[i];
				int pre = arr[i - 1];
				int diff1 = Math.abs(pivot - pre);
				int diff2 = Math.abs(pivot - post);
				
				if (diff1 < diff2) {
					System.out.println("Nearest Element" + pre);

				}

				else {
					System.out.println("Nearest Element: " + post);

				}
			}

		}
		

	}

}
