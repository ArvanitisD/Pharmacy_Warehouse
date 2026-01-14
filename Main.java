import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final WarehouseManager manager = new WarehouseManager();

    public static void main(String[] args) {
        seedData();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> manager.displayStock();
                case "2" -> handleRegisterMovement();
                case "3" -> manager.listMovements();
                case "4" -> { running = false; System.out.println("Goodbye!"); }
                default -> System.out.println("Invalid option. Please choose 1-4."); 
            }
            System.out.println(); // blank line between actions
        }
    }

    private static void printMenu() {
        System.out.println("Pharmacy Warehouse - Menu");
        System.out.println("1. Show all stock");
        System.out.println("2. Register stock movement (IMPORT or EXPORT)");
        System.out.println("3. List all movements");
        System.out.println("4. Exit");
        System.out.print("Select an option (1-4): ");
    }

    private static void handleRegisterMovement() {
        System.out.print("Enter movement type (IMPORT/EXPORT): ");
        String typeStr = scanner.nextLine().trim().toUpperCase();
        StockMovement.MovementType type;
        try {
            type = StockMovement.MovementType.valueOf(typeStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid movement type. Use IMPORT or EXPORT."); return;
        }

        System.out.print("Enter drug name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter quantity (integer): ");
        String qtyStr = scanner.nextLine().trim();
        int qty;
        try {
            qty = Integer.parseInt(qtyStr);
            if (qty <= 0) { System.out.println("Quantity must be positive."); return; }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number."); return;
        }

        boolean ok = manager.registerMovement(type, name, qty);
        if (ok) System.out.println("Movement registered successfully."); 
    }

    private static void seedData() {
        Drug aspirin = new Drug("Aspirin", 2.5, 100);
        Drug paracetamol = new Drug("Paracetamol", 1.8, 50);
        Drug amoxicillin = new Drug("Amoxicillin", 12.0, 20);

        manager.addDrug(aspirin);
        manager.addDrug(paracetamol);
        manager.addDrug(amoxicillin);
    }
}
