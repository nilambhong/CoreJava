package strings;

public class App2_Pallindrome {

	public static void main(String[] args) {
		
		
		String str = new String ("racecar");
		boolean flag= true;
		for(int i=0;i<str.length()/2;i++) {
			if(str.charAt(i)!=str.charAt(str.length()-1-i)){
				 flag=false;
				 break;
			}
				
			
		}
		if(flag) {
			System.out.println("String is Pallindrome");
		}
		else {
			System.out.println("String is not  Pallindrome");
		}
		

	}

}
