package HotelApp;

public class DeluxeRoom extends Room {

    @Override
    public String getRoomType() {
        return "Deluxe Room";
    }

    @Override
    public int getCostPerDay() {
        return 2000;  // cost per day
    }
}
