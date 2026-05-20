public abstract class ShipmentOrder implements SummaryPrintable {

    private String orderNumber;
    private String customerName;
    private double distanceKm;
    private double baseFee;
    private boolean insured;
    private double lastCalculatedPrice;

    public ShipmentOrder(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }

    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        lastCalculatedPrice = price;
        printProcessingResult();
    }

    private void validateOrder() {
        if (orderNumber == null || orderNumber.isBlank()) {
            throw new IllegalArgumentException("numer nie moze byc pusty");
        }
        if (distanceKm <= 0) {
            throw new IllegalArgumentException("odleglosc musi byc dodatnia");
        }
    }

    protected void validateSpecificRules() {
    }


    private double applyInsurance(double price) {
        if (insured) {
            price += price * 0.07;
        }
        return price;
    }

    protected double applyBusinessDiscount(double price) {
        return price;
    }

    private void printProcessingResult() {
        System.out.println("Processing: " + orderNumber + " " + customerName + ", Type: " + getShipmentType() + ", Final price: " + String.format("%.2f", lastCalculatedPrice) + " PLN");
    }

    protected abstract double calculateBasePrice();
    protected abstract double calculateAdditionalFee();
    public abstract String getShipmentType();

    public String getOrderNumber() { return orderNumber; }
    public String getCustomerName() { return customerName; }
    public double getDistanceKm() { return distanceKm; }
    public double getBaseFee() { return baseFee; }
    public boolean isInsured() { return insured; }
    public double getLastCalculatedPrice() { return lastCalculatedPrice; }
}