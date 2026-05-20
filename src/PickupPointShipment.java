public class PickupPointShipment extends ShipmentOrder {

    private String lockerSize;
    private boolean fragile;

    public PickupPointShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String lockerSize, boolean fragile) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.lockerSize = lockerSize;
        this.fragile = fragile;
    }

    @Override
    protected void validateSpecificRules() {
        if (!lockerSize.equals("S") && !lockerSize.equals("M") && !lockerSize.equals("L")) {throw new IllegalArgumentException(
                    "zla wielkosc lockera " + lockerSize + "musi byc S, M lub L");
        }
    }

    @Override
    public String getShipmentType() {
        return "Pickup point";
    }

    @Override
    protected double calculateBasePrice() {
        return getBaseFee() + getDistanceKm() * 0.75;
    }

    @Override
    protected double calculateAdditionalFee() {
        double fee = switch (lockerSize) {
            case "S" -> 5.0;
            case "M" -> 10.0;
            case "L" -> 18.0;
            default  -> 0.0;
        };
        if (fragile) {
            fee += 12.0;
        }
        return fee;
    }

    @Override
    public String buildSummaryLine() {
        return String.format("[%s] %s | %s | %.2f km | Size: %s | Fragile: %s | Insured: %s | Price: %.2f PLN",
                getOrderNumber(), getCustomerName(), getShipmentType(),
                getDistanceKm(), lockerSize,
                fragile ? "yes" : "no",
                isInsured() ? "yes" : "no",
                getLastCalculatedPrice());
    }
}
