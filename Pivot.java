package arr;

import java.util.Arrays;

public class Pivot {
	public static void main(String[] args) {

		Integer[] arr = { 11, 5, 3, 19, 17, 12 };

		Arrays.sort(arr);
		System.out.println("Sorted Array");
		for (int x : arr) {
			System.out.print(x + " ");
		}

		System.out.println();
		int pivot = 16;
		System.out.println("Pivot is : " + pivot);

		if (pivot < arr[0]) {
			System.out.println("Nearest small Element: " + arr[0]);
		} else if (pivot > arr[arr.length - 1]) {
			System.out.println("Nearest Large Element: " + arr[arr.length - 1]);

		}

		int start = 0;
		int end = arr.length - 1;
		int mid = 0;

		while (start <= end) {

			mid = (start + end) / 2;

			if (pivot == arr[mid]) {
				System.out.println(arr[mid]);
				break;
			} else if (pivot > arr[mid]) {

				start = mid + 1;
			} else if (pivot < arr[mid]) {

				end = mid - 1;
			}

		}
		System.out.println("Start : " + arr[start]);
		System.out.println("End : " + arr[end]);

		if ((pivot - arr[start]) > arr[end] - pivot) {
			System.out.println("Nearest  Element : " + arr[start]);
		} else if ((arr[end] - pivot) > (pivot - arr[start])) {
			System.out.println("Nearest  Element : " + arr[end]);
		}

	}

}
