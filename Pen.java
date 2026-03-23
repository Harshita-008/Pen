public abstract class Pen {
    private String color;
    private boolean isStarted;

    protected RefillStrategy refillStrategy;
    protected OpenStrategy openStrategy;

    public Pen(String color, RefillStrategy refillStrategy, OpenStrategy openStrategy) {
        this.color = color;
        this.refillStrategy = refillStrategy;
        this.openStrategy = openStrategy;
        this.isStarted = false;
    }

    // Only strategies can change color
    void setColorInternal(String color) {
        this.color = color;
    }

    public void start() {
        openStrategy.start();
        isStarted = true;
    }

    public void close() {
        openStrategy.close();
        isStarted = false;
    }

    public void refill(String color) {
        refillStrategy.refill(this, color);
    }

    public void write() {
        if (!isStarted) {
            System.out.println("Cannot write. Please start the pen first.");
            return;
        }
        writeInternal();
    }

    protected abstract void writeInternal();

    public String getColor() {
        return color;
    }
}