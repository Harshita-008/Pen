public class Main {
    public static void main(String[] args) {
        Pen pen = PenFactory.getPen("gel_pen", "blue", "click");

        pen.write();   // will not write (not started)

        pen.start();
        pen.write();
        pen.close();

        pen.refill("red");

        pen.start();
        pen.write();
        pen.close();
    }
}