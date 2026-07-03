public class SmartMeter {
    // i. Private fields ensuring internal state protection
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    // Rate constant: UGX 50 per litre
    private static final double RATE_PER_LITRE = 50.0;

    // ii. Constructor initializing the meter ID, credit, and opening the valve
    public SmartMeter(String meterId, double creditBalance) {
        this.meterId = meterId;
        this.creditBalance = creditBalance;
        // The valve is open initially if there is positive credit
        this.valveOpen = creditBalance > 0;
    }

    // iii. Method to load a fresh credit token
    public double loadToken(double amount) {
        if (amount > 0) {
            this.creditBalance += amount;
            this.valveOpen = true; // Automatically re-open the valve
        }
        return this.creditBalance;
    }

    // iv. Method to record consumption and enforce automatic valve shutoffs
    public boolean recordConsumption(double litres) {
        // If the valve is closed or there is no balance, instantly block consumption
        if (!valveOpen || creditBalance <= 0) {
            return false;
        }

        double cost = litres * RATE_PER_LITRE;

        if (creditBalance >= cost) {
            // Full amount of water can be safely dispensed
            creditBalance -= cost;
            return true;
        } else {
            // Partial or out-of-credit scenario: exhaust remaining balance and shut down
            creditBalance = 0;
            valveOpen = false; // Automatically snap the valve shut
            return false;
        }
    }

    // Getters for testing and validation
    public String getMeterId() { return meterId; }
    public double getCreditBalance() { return creditBalance; }
    public boolean isValveOpen() { return valveOpen; }
}