package arr;

import java.util.Arrays;

public class App2_ClosestElement2 {

	public static void main(String[] args) {

		int A[] = { 1, 2, 33, 4, 55, 66, 77, 41, 22, 654, 6, 7 };
		Arrays.sort(A);
		
		System.out.println("_____Sorted Array____________");
		for (int i : A) {
			System.out.print(i + "\t");
		}
		System.out.println();

		int pivot = 34;
		System.out.println("Pivot element = " + pivot);

		if (pivot <= A[0]) {
			System.out.println("Closest Element = " + A[0]);
			return;
		} else if (pivot >= A[A.length - 1]) {
			System.out.println("Closest Element = " + A[A.length - 1]);
			return;
		}

		int low = 0;
		int high = A.length - 1;
		int mid = 0;

		while (low <= high) {
			mid = (low + high) / 2;

			if (A[mid] == pivot) {
				System.out.println("Closest Element = " + A[mid]);
				return;
			} else if (A[mid] < pivot) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}
		System.out.println("Smaller "+ A[low]);
		System.out.println("Larger "+ A[high]);

		// After loop, low is the index of the smallest element > pivot
		// high is the largest element < pivot
		int closest = (pivot - A[high] <= A[low] - pivot) ? A[high] : A[low];

		System.out.println("Closest Element = " + closest);
	}
}
