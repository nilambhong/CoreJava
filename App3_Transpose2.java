package twodarray;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App3_Transpose2 {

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
		System.out.println();
		System.out.println("Transposed Array");
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col < arr.length; col++) {
				System.out.print("\t" + arr[col][row]);
			}
			System.out.println();
		}
		

	}

}
