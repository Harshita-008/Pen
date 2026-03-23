public class ClickStrategy implements OpenStrategy {
    @Override
    public void start() {
        System.out.println("Clicking pen to open");
    }

    @Override
    public void close() {
        System.out.println("Clicking pen to close");
    }
}