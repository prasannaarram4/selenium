package abstraction;

public class Deliveryapp {

    public static void main(String[] args) {

        Abstraction d1 = new Amazon();

        if (d1.orderReceive()) {   // TRUE or FALSE based on abstract class
            System.out.println("Order received successfully by Amazon");
            d1.packOrder();
            d1.deliver();
        } 
        else {
            System.out.println("Amazon failed. Trying other partners...");
            System.out.println("---------------------------");

            Abstraction d2 = new Flipkart();
            d2.orderReceive();
            d2.packOrder();
            d2.deliver();

            System.out.println("---------------------------");

            Abstraction d3 = new Meesho();
            d3.orderReceive();
            d3.packOrder();
            d3.deliver();
        }
    }
}

