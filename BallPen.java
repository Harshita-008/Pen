public class BallPen extends Pen {
    public BallPen(String color, RefillStrategy refillStrategy, OpenStrategy openStrategy) {
        super(color, refillStrategy, openStrategy);
    }

    @Override
    protected void writeInternal() {
        System.out.println("Writing consistently with Ball Pen in " + getColor());
    }
}