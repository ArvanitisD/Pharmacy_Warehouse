import java.util.ArrayList;
import java.util.List;

public class DrugCategory {
    private final String name;
    private final List<Drug> drugs;

    public DrugCategory(String name) {
        this.name = name;
        this.drugs = new ArrayList<>();
    }

    public String getName() { return name; }

    public List<Drug> getDrugs() { return drugs; }

    public void addDrug(Drug d) { if (d != null) drugs.add(d); }

    @Override
    public String toString() {
        return String.format("%s (drugs: %d)", name, drugs.size());
    }
}
