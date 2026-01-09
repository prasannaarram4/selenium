package Interface;

public class TestTraffic {
    public static void main(String[] args) {

        TrafficSignal red = new RedSignal();
        red.showSignal();

        TrafficSignal green = new GreenSignal();
        green.showSignal();

        TrafficSignal yellow = new YellowSignal();
        yellow.showSignal();
    }
}
