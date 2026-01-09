package Methods;
	import java.util.Scanner; 
	public class othermethod {
	 
	    static Scanner sc = new Scanner(System.in);

	    public static String getStudentName() {
	        System.out.print("Enter Student Name: ");
	        return sc.nextLine();
	    }

	    public static int getMarks() {
	        System.out.print("Enter Subject Marks: ");
	        return sc.nextInt();
	    }
	    
	    public static String getBettermentOption() {
	        System.out.print("Do you want to write Betterment Exam? (yes/no): ");
	        return sc.next();
	    }

	    public static int getBettermentMarks() {
	        System.out.print("Enter Betterment Exam Marks: ");
	        return sc.nextInt();
	    }

	    public static void displayMarks(String name, int marks) {
	        System.out.println("Final Marks of " + name + " is: " + marks);
	    }

	    public static void checkBetterment(String name, int marks, String option) {
	 
	        if (option.equalsIgnoreCase("yes")) {
	 
	            int bettermentMarks = getBettermentMarks();
	 
	            if (bettermentMarks > marks) {
	                displayMarks(name, bettermentMarks);
	            } else {
	                displayMarks(name, marks);
	            }
	 
	        } else if (option.equalsIgnoreCase("no")) {
	 
	            System.out.println("Betterment exam not attempted.");
	            displayMarks(name, marks);
	 
	        } else {
	            System.out.println("Invalid option entered.");
	        }
	    }
	
	    public static void main(String[] args) {
	 
	        String name = getStudentName();
	        int marks = getMarks();
	        String option = getBettermentOption();
	 
	        checkBetterment(name, marks, option);
	 
	        sc.close();
	    }
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

