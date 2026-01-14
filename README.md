# Pharmacy Warehouse - Console App (Java 17)

Simple console application that simulates a small pharmacy warehouse. It supports:
- managing drugs (name, price, reserve)
- registering stock movements (IMPORT / EXPORT)
- listing current stock and movement history

## Requirements
- Java 17 (JDK)

## Compile & Run
From the project root (folder that contains `src/`), run:

```bash
javac src/*.java -d out
java -cp out Main
```

## Example usage
- Choose `1` to view current stock.
- Choose `2` to register a movement. Enter `IMPORT` or `EXPORT`, drug name and quantity.
- Choose `3` to list all movements.
- Choose `4` to exit.

## Notes for interviews
- Clean OOP design with `Drug`, `DrugCategory`, `WarehouseManager`, and `StockMovement`.
- Uses `LocalDate` (Java 8+ date/time API).
- Ready to be extended (persistence, REST API, unit tests).
