package Conditions;
import java.util.Scanner;
public class DaySwitch {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter day name: ");
	        String day = sc.nextLine();
	        switch (day) {

            case "monday":
            case "tuesday":
            case "wednesday":
            case "thursday":
            case "friday":
            	System.out.println(day + " Its a weekday");
            	break;
            
            	case "saturday":
            	case "sunday": 
            		System.out.println(day + " its a weekend");
            
            default:
                System.out.println("Invalid day name!");
        }
    }
}

