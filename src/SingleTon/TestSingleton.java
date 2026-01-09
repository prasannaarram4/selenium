package SingleTon;

public class TestSingleton {
	 public static void main(String[] args) {

	        // Getting singleton object
	        Singleton s1 = Singleton.getInstance();
	        Singleton s2 = Singleton.getInstance();

	        s1.showMessage();

	        // Checking whether both objects are same
	        System.out.println(s1 == s2);   // TRUE
	    }
}
