package ua.edu.viti.military.exceptions;

public class MaintenanceOverdueException extends BusinessRuleException {
    public MaintenanceOverdueException(String regNum) {
        super("Експлуатація заборонена! ТЗ " + regNum + " прострочило ТО.");
    }
}
