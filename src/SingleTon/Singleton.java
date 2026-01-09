package SingleTon;

public class Singleton {
	  // Step 1: Create a static variable to store single object
    private static Singleton instance;

    // Step 2: Make constructor private (so object cannot be created from outside)
    private Singleton() {
        System.out.println("Singleton Object Created");
    }

    // Step 3: Provide a public static method to return the object
    public static Singleton getInstance() {
        if (instance == null) {       // create only once
            instance = new Singleton();
        }
        return instance;               // return same object every time
    }

    void showMessage() {
        System.out.println("Hello from Singleton!");
    }
}

