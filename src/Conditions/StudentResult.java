package Conditions;
import java.util.Scanner;
public class StudentResult {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Marks (0-100): ");
	        int marks = sc.nextInt();

	        if (marks < 0 || marks > 100) {
	            System.out.println("Invalid Marks!");
	            
	        }
	        else if (marks < 35) {
	            System.out.println("FAIL");
	        }
	        else if (marks >= 80) {
	            System.out.println("FIRST CLASS");
	        }
	        else if (marks >= 50) {
	            System.out.println("SECOND CLASS");
	        }
	        else {  
	            System.out.println("THIRD CLASS");
	        }
	    }
}
