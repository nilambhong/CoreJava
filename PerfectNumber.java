package temp;

public class PerfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 28;
		int sum=0;
		for(int i=1;i<number;i++) {
			if(number%i==0) {
				sum=sum+i;
			}
		}
		System.out.println(sum);
		if(sum==number) {
			System.out.println("Perfect");
		}
		else {
			System.out.println("Not Perfect");

		}

	}

}
