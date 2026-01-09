package NonStatic;

public class Student {
	 // NON-STATIC variables (each student ki separate)
    String name;
    int marks;

    // NON-STATIC method
    void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}
