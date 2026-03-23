public class Main {
    public static void main(String[] args) {
        System.out.println("=== Cap Pen ===");
        Pen capPen = new CapPen(new Refill(Color.BLUE));
        capPen.write("Hello World");

        System.out.println();
        capPen.refill(new Refill(Color.RED));
        capPen.write("Now in red");

        System.out.println();
        System.out.println("=== Click Pen ===");
        Pen clickPen = new ClickPen(new Refill(Color.BLACK));
        clickPen.write("Click pen writing");

        System.out.println();
        clickPen.refill(new Refill(Color.GREEN));
        clickPen.write("Now in green");
    }
}
