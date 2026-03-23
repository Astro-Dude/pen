public abstract class Pen {
    private Refill refill;
    protected boolean isOpen;

    public Pen(Refill refill) {
        this.refill = refill;
        this.isOpen = false;
    }

    public abstract void start();

    public abstract void close();

    public void write(String text) {
        if (!isOpen) {
            start();
        }
        System.out.println("Writing '" + text + "' with " + refill.getColor() + " ink");
        close();
    }

    public void refill(Refill newRefill) {
        if (isOpen) {
            close();
        }
        this.refill = newRefill;
        System.out.println("Refill changed to " + newRefill.getColor());
    }

    public Refill getRefill() {
        return refill;
    }
}
