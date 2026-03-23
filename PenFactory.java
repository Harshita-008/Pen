public class PenFactory {

    public static Pen getPen(String type, String color, String openType) {

        OpenStrategy openStrategy = getOpenStrategy(openType);
        RefillStrategy refillStrategy = getRefillStrategy(type);

        switch (type.toLowerCase()) {
            case "ink_pen":
                return new InkPen(color, refillStrategy, openStrategy);

            case "gel_pen":
                return new GelPen(color, refillStrategy, openStrategy);

            case "ball_pen":
                return new BallPen(color, refillStrategy, openStrategy);

            default:
                throw new IllegalArgumentException("Invalid pen type");
        }
    }

    private static OpenStrategy getOpenStrategy(String openType) {
        switch (openType.toLowerCase()) {
            case "click":
                return new ClickStrategy();
            case "cap":
                return new CapStrategy();
            default:
                throw new IllegalArgumentException("Invalid open type");
        }
    }

    private static RefillStrategy getRefillStrategy(String type) {
        switch (type.toLowerCase()) {
            case "ink_pen":
                return new InkRefillStrategy();
            case "gel_pen":
                return new GelRefillStrategy();
            case "ball_pen":
                return new BallRefillStrategy();
            default:
                throw new IllegalArgumentException("Invalid pen type");
        }
    }
}