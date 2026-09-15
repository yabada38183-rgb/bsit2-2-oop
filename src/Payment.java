public abstract class Payment {

    private final int id; // given to you - do not change
    private String payerName;
    private double amount;

    public Payment(int id, String payerName, double amount) {
        this.id = id;
        this.payerName = payerName;
        this.amount = amount;
    }

    public int getId() { return id; }
    public String getPayerName() { return payerName; }
    public double getAmount() { return amount; }

    // TODO 4
    public abstract void pay();
    public abstract String provider();

    // Version 1 of serviceFee
    // The standard fee is 2% of the amount.
    public double serviceFee() {
        return amount * 0.02;
    }

    // TODO 5
    // Overloaded serviceFee method
    public double serviceFee(double rate) {
        return amount * rate;
    }

    // TODO 6
    public void printReceipt() {
        System.out.printf("[%d] %-6s %-10s PHP %10.2f%n",
                id, provider(), payerName, amount);
        pay();
    }

    // Already written for you
    public void printThankYou() {
        System.out.println(" Thank you for your payment.");
    }
}