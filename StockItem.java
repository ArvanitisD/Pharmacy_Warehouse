public interface StockItem {
    /**
     * Change stock by quantity (positive to add, negative to remove).
     * Implementations should ensure reserve doesn't become negative.
     */
    void stockChange(int quantity);

    int getReserve();

    String getName();
}
