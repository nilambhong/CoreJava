package temp;

public class PerfectNumberList {

	public static void main(String[] args) {
		
		for(int number=1;number<=1000;number++) {
			int sum=0;
			for(int i=1;i<number;i++) {
				if(number%i==0) {
					sum=sum+i;
				}
			}
			
			if(sum==number) {
				System.out.println(sum);
			}
			
		}


	}

}
