public class ClickPen extends Pen {

    public ClickPen(Refill refill) {
        super(refill);
    }

    @Override
    public void start() {
        System.out.println("Clicking pen open");
        isOpen = true;
    }

    @Override
    public void close() {
        System.out.println("Clicking pen closed");
        isOpen = false;
    }
}
