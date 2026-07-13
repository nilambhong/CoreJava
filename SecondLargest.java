package arr;

import java.util.Arrays;

public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer[] arr = { 11, 5, 3, 19, 17, 12 };
		
		Arrays.sort(arr);
		

//		for (int i = 0; i < arr.length - 1; i++) {
//			for (int j = i + 1; j < arr.length; j++) {
//				if (arr[i] > arr[j]) {
//					int temp;
//					temp = arr[i];
//					arr[i] = arr[j];
//					arr[j] = temp;
//				}
//			}
//		}
		System.out.println("SecondLarge :" + arr[arr.length - 1]);
		System.out.println("SecondSmallest :" + arr[1]);

	}

}
