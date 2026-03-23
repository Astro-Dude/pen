public class CapPen extends Pen {

    public CapPen(Refill refill) {
        super(refill);
    }

    @Override
    public void start() {
        System.out.println("Removing cap");
        isOpen = true;
    }

    @Override
    public void close() {
        System.out.println("Putting cap back on");
        isOpen = false;
    }
}
