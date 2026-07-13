package arr;

import java.util.Scanner;

public class Search {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of  array : ");
		int n= sc.nextInt();
		Integer[] arr = new Integer[n];
		for(int i=0; i<arr.length;i++) {
			System.out.println("Enter the "+ i +"th element :");
			int num=sc.nextInt()
;			arr[i]=num;
		}
		
		System.out.println("Iterting Array Elements Way-1");
		for(int i=0;i<arr.length;i++) {
			System.out.print(" "+arr[i]);
		}
		System.out.println();

		System.out.println("Iterting Array Elements Way-2");
		for(int x : arr) {
			System.out.print(" "+x);
		}
		System.out.println();
		System.out.println("Enter the number which you want to search");
		int m = sc.nextInt();
		
		int counter= 0; 
		for(int i=0;i<arr.length;i++) {
			if(m==arr[i]) {
				System.out.println(m +"  is at location "+ i);
				counter++;
			}
			
		}
		if(counter==0) {
			System.out.println("Entered number is not in array");
		}
		

	}

}
