public class BallRefillStrategy implements RefillStrategy {
    @Override
    public void refill(Pen pen, String color) {
        System.out.println("Refilling Ball Pen with " + color + " ink");
        pen.setColorInternal(color);
    }
}