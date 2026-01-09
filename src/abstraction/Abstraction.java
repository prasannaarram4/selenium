package abstraction;

public abstract class Abstraction {

    public boolean orderReceive() {
        System.out.println("Trying to receive order...");

        // 🔥 You can change TRUE to FALSE to test
        //return true;   // order received SUCCESS
        return false;  // order FAILED
    }

    public void packOrder() {
        System.out.println("Order packed");
    }

    public abstract void deliver();
}
