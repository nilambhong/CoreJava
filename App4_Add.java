package twodarray;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App4_Add {

	public static void main(String[] args) {

		int[][] arr1 = new int[3][3];
		int[][] arr2 = new int[3][3];
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		try {
			for (int row = 0; row < arr1.length; row++) {
				for (int col = 0; col < arr1.length; col++) {
					System.out.println("Enter First array  Element  [" + row + "][" + col + "]");
					arr1[row][col] = Integer.parseInt(br.readLine());
				}
			}

		} catch (NumberFormatException e) {
			e.printStackTrace();

		} catch (IOException e) {
			e.printStackTrace();
		}

		try {
			for (int row = 0; row < arr2.length; row++) {
				for (int col = 0; col < arr2.length; col++) {
					System.out.println("Enter  Second array Elements   [" + row + "][" + col + "]");
					arr2[row][col] = Integer.parseInt(br.readLine());
				}
			}

		} catch (NumberFormatException e) {
			e.printStackTrace();

		} catch (IOException e) {
			e.printStackTrace();
		}

		System.out.println("Array 1");
		for (int row = 0; row < arr1.length; row++) {
			for (int col = 0; col < arr1.length; col++) {
				System.out.print("\t" + arr1[row][col]);
			}
			System.out.println();

		}

		System.out.println("Array 2");
		for (int row = 0; row < arr2.length; row++) {
			for (int col = 0; col < arr2.length; col++) {
				System.out.print("\t" + arr2[row][col]);
			}
			System.out.println();

		}

		
		int[][] sum = new int[arr1.length][arr1.length];
		for (int row = 0; row < arr1.length; row++) {
			for (int col = 0; col < arr2.length; col++) {
				sum[row][col] = arr1[row][col] + arr2[row][col];
			}
		}

		System.out.println("Sum of Array");
		for (int row = 0; row < arr1.length; row++) {
			for (int col = 0; col < arr2.length; col++) {
				System.out.print("\t" + sum[row][col]);
			}
			System.out.println();
		}

	}

}
