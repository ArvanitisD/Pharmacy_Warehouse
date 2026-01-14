public class Drug implements StockItem {
    private final String name;
    private final double price;
    private int reserve;

    public Drug(String name, double price, int reserve) {
        this.name = name;
        this.price = price;
        this.reserve = Math.max(0, reserve);
    }

    @Override
    public void stockChange(int quantity) {
        int newReserve = this.reserve + quantity;
        if (newReserve < 0) {
            System.out.println("Warning: not enough stock for '" + name + "'. Operation aborted.");
            return;
        }
        this.reserve = newReserve;
    }

    @Override
    public int getReserve() {
        return reserve;
    }

    @Override
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("%s (price: %.2f, reserve: %d)", name, price, reserve);
    }
}
