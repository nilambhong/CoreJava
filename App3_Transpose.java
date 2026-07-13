package twodarray;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App3_Transpose {

	public static void main(String[] args) {
		int[][] arr = new int[3][3];

		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		try {
			for (int row = 0; row < arr.length; row++) {
				for (int col = 0; col < arr.length; col++) {
					System.out.println("Enter array Element  [" + row + "][" + col + "]");
					arr[row][col] = Integer.parseInt(br.readLine());
				}
			}

		} catch (NumberFormatException e) {
			e.printStackTrace();

		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("Array");
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col < arr.length; col++) {
				System.out.print("\t" + arr[row][col]);
			}
			System.out.println();

		}
		int[][] arr2= new int[3][3];
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col < arr.length; col++) {
				arr2[col][row] = arr[row][col];
			}
		}
		System.out.println();
		System.out.println("Transposed Array");
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col < arr.length; col++) {
				System.out.print("\t" + arr2[row][col]);
			}
			System.out.println();
		}
		

	}

}
