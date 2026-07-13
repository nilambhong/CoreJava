package arr;

import java.util.Arrays;

public class App2_ClosestElement {

	public static void main(String[] args) {

		int A[] = { 1, 2, 33, 4, 55, 66, 77, 41, 22, 654, 6, 7 };
		Arrays.sort(A);
		System.out.println("_____Sorted Array____________\n");
		for (int i : A) {
			System.out.print("\t" + i);
		}
		System.out.println();

		int pivot = 34;

		System.out.println(" pivot element =" + pivot);

		if (pivot < A[0]) {
			System.out.println("Closest Elemet=" + A[0]);
		} else if (pivot > A[A.length - 1]) {
			System.out.println("Closest Elemet=" + A[A.length - 1]);
		}

		int low = 0;
		int high = A.length - 1;
		int mid = 0;

		while (low <= high) {
			mid = (low + high) / 2;

			if (pivot == A[mid]) {
				System.out.println("Closest element =" + A[mid]);
				break;

			} else if (pivot > A[mid]) {
				low = mid + 1;

			} else if (pivot < A[mid]) {

				high = mid - 1;

			}

		}

		System.out.println("Smaller " + A[low]);
		System.out.println("Larger " + A[high]);
		if ((pivot - A[low]) > A[high] - pivot) {
			System.out.println("Nearest Large Element : " + A[low]);
		} else if ((A[high] - pivot) > (pivot - A[low])) {
			System.out.println("Nearest Small Element : " + A[high]);
		}

	}

}
