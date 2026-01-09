package Enum;

public class MainOrder {
    public static void main(String[] args) {

        Pizza p1 = new Pizza(PizzaSize.SMALL);
        p1.showInfo();

        Pizza p2 = new Pizza(PizzaSize.LARGE);
        p2.showInfo();
    }
}
