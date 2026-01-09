
public class BioData {
public static void main(String[] args) {
	String name = "Prasanna";
	int age = 22;
	char gender = 'F';
	float height = 5.7f;
	double  weight = 40;
	boolean married = false;
	String[] skills = {"Java", "SQL", "Python"};
	
	 System.out.println("Name   : " + name);
     System.out.println("Age    : " + age);
     System.out.println("Gender : " + gender);
     System.out.println("Height :" + height);
     System.out.println("Weight :" + weight);
     System.out.println("Married:" + married);
     System.out.println("Skills : " + String.join(", ",skills));
     }
}
