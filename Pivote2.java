package arr;


public class Pivote2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer[] arr = { 11, 5, 3, 19, 17, 12 };
		int pivot = 15;
		int closest = arr[0];
		int minDiff=Math.abs(arr[0]-pivot);
		for(int x : arr) {
			int diff = Math.abs(x-pivot);
			if(diff<minDiff) {
				minDiff= diff;
				closest= x;
			}
		}
		System.out.println(closest);
		
	}

}
