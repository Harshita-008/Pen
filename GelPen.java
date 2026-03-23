public class GelPen extends Pen {
    public GelPen(String color, RefillStrategy refillStrategy, OpenStrategy openStrategy) {
        super(color, refillStrategy, openStrategy);
    }

    @Override
    protected void writeInternal() {
        System.out.println("Writing sharply with Gel Pen in " + getColor());
    }
}