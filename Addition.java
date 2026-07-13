package sum;

import java.util.Scanner;

public class Addition {
	
	public static void sum(int num1,int num2) {
		int add= num1+num2;
		System.out.println("Addition of two number is :"+add);
	}
	
	public static void main(String[] args) {
		int num1=2;
		int num2=5;
		int add=num1+num2;
		System.out.println("Sum is "+ add);
		
		sum(4,5);
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter First Number:");
		int number1=sc.nextInt();
		System.out.println("Enter Second Number:");
		int number2 = sc.nextInt();
		int addition=number1+ number2;
		System.out.println("Addition of two numbers"+ addition);
		
		
		
	}

}
