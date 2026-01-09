package Enum;

public class Pizza {

    PizzaSize size;

    Pizza(PizzaSize size) {
        this.size = size;
    }

    public int getPrice() {  //method
        switch (size) {
            case SMALL:
                return 150;
            case MEDIUM:
                return 250;
            case LARGE:
                return 350;
            default:
                return 0;
        }
    }

    public void showInfo() 
    {
        System.out.println("Selected Pizza Size: " + size);
        System.out.println("Price: " + getPrice());
    }
}
