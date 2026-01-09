import java.util.Scanner;

public class Nestedif {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name: ");
		String name = sc.nextLine();
		
		
		System.out.println("Enter marks: ");
		int marks = sc.nextInt();


		System.out.print("Do you want to write Betterment Exam? (yes/no): ");
		String option = sc.next();

		if (option.equalsIgnoreCase("yes")) {

			System.out.print("Enter Betterment Marks: ");
			int bettermentMarks = sc.nextInt();

			if ( bettermentMarks > marks) {
				System.out.println("Highest Marks of " + name + " is: " + bettermentMarks);
			} else {
				System.out.println("Highest Marks of " + name + " is: " + marks);
			}

		} else if (option.equalsIgnoreCase("no")) {

			System.out.println("Exam not attempted.");
			System.out.println("Final Marks of " + name + " is: " + marks);

		} else {
			System.out.println("Invalid option entered.");
		}

	}
}