public class InkPen extends Pen {
    public InkPen(String color, RefillStrategy refillStrategy, OpenStrategy openStrategy) {
        super(color, refillStrategy, openStrategy);
    }

    @Override
    protected void writeInternal() {
        System.out.println("Writing smoothly with Ink Pen in " + getColor());
    }
}