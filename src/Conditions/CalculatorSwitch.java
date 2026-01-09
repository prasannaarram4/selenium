package Conditions;

import java.util.Scanner;

public class CalculatorSwitch {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter first number: ");
	int num1 = sc.nextInt();
	
	System.out.println("Enter second number: ");
	int num2 = sc.nextInt();
	
	System.out.println("Enter the target operator(+,-,*,/,%): ");
	char op = sc.next().charAt(0);
	
	 switch (op) {

     case '+':
         System.out.println("Result = " + (num1 + num2));
         break;

     case '-':
         System.out.println("Result = " + (num1 - num2));
         break;

     case '*':
         System.out.println("Result = " + (num1 * num2));
         break;

     case '/':
         if (num2 != 0)
             System.out.println("Result = " + (num1 / num2));
        else
             System.out.println("Cannot divide by zero!");
         break;

     case '%':
         System.out.println("Result = " + (num1 % num2));
         break;

     default:
         System.out.println("Invalid operation!");
 }
}
}
