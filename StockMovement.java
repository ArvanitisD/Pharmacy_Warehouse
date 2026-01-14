import java.time.LocalDate;

public class StockMovement {
    public enum MovementType { IMPORT, EXPORT }

    private final MovementType type;
    private final Drug drug;
    private final int quantity;
    private final LocalDate date;

    public StockMovement(MovementType type, Drug drug, int quantity, LocalDate date) {
        this.type = type;
        this.drug = drug;
        this.quantity = quantity;
        this.date = date;
    }

    public MovementType getType() { return type; }
    public Drug getDrug() { return drug; }
    public int getQuantity() { return quantity; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        return String.format("%s | %-12s | qty: %3d | date: %s",
                type, drug.getName(), quantity, date.toString());
    }
}
