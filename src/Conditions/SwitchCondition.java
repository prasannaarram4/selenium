package Conditions;

import java.util.Scanner;

public class SwitchCondition {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		
		int result = num % 2;
		
		switch(result) {


		case 1:
			System.out.println("This is odd number");
			break;

		case 2:
			System.out.println("This is even number");
			break;

		default:
			System.out.println("this is invalid");
            break;
            

		}
	}
}