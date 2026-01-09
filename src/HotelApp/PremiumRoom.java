package HotelApp;

public class PremiumRoom extends Room {

    @Override
    public String getRoomType() {
        return "Premium Room";
    }

    @Override
    public int getCostPerDay() {
        return 3500;  // cost per day
    }
}
