public class InkRefillStrategy implements RefillStrategy {
    @Override
    public void refill(Pen pen, String color) {
        System.out.println("Refilling Ink Pen with " + color + " ink");
        pen.setColorInternal(color);
    }
}