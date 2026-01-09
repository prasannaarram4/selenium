package NonStatic;

public class TestNonStatic {
	public static void main(String[] args) {

        // Non-static needs object 
        Student s1 = new Student();
        s1.name = "Prasuu";
        s1.marks = 90;

        Student s2 = new Student();
        s2.name = "Sai";
        s2.marks = 88;

        s1.showDetails();
        s2.showDetails();
    }
}
