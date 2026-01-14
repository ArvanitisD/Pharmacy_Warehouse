import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class WarehouseManager {
    private final List<Drug> drugs;
    private final List<StockMovement> movements;

    public WarehouseManager() {
        this.drugs = new ArrayList<>();
        this.movements = new ArrayList<>();
    }

    public void addDrug(Drug drug) {
        if (drug != null) drugs.add(drug);
    }

    public Drug findDrugByName(String name) {
        for (Drug d : drugs) {
            if (d.getName().equalsIgnoreCase(name)) return d;
        }
        return null;
    }

    /**
     * Register a movement by drug name. Returns true if movement applied, false otherwise.
     */
    public boolean registerMovement(StockMovement.MovementType type, String drugName, int quantity) {
        Drug d = findDrugByName(drugName);
        if (d == null) {
            System.out.println("Drug not found: " + drugName);
            return false;
        }
        if (type == StockMovement.MovementType.EXPORT && d.getReserve() < quantity) {
            System.out.println("Insufficient stock for export: " + d.getName());
            return false;
        }

        int delta = (type == StockMovement.MovementType.IMPORT) ? quantity : -quantity;
        d.stockChange(delta);
        StockMovement m = new StockMovement(type, d, quantity, LocalDate.now());
        movements.add(m);
        return true;
    }

    public List<Drug> getDrugs() { return drugs; }

    public List<StockMovement> getMovements() { return movements; }

    public void displayStock() {
        System.out.println("--- Current stock ---");
        for (Drug d : drugs) {
            System.out.println(d);
        }
    }

    public void listMovements() {
        System.out.println("--- Movements ---");
        if (movements.isEmpty()) {
            System.out.println("(no movements recorded)"); return;
        }
        for (StockMovement m : movements) {
            System.out.println(m);
        }
    }
}
