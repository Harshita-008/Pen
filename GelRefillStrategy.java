public class GelRefillStrategy implements RefillStrategy {
    @Override
    public void refill(Pen pen, String color) {
        System.out.println("Refilling Gel Pen with " + color + " ink");
        pen.setColorInternal(color);
    }
}