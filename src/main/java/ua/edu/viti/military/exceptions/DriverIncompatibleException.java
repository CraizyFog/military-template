package ua.edu.viti.military.exceptions;

public class DriverIncompatibleException extends BusinessRuleException {
    public DriverIncompatibleException(String driverName, String category) {
        super("Водій " + driverName + " не має права керувати категорією " + category);
    }
}
