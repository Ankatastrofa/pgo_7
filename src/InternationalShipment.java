public class InternationalShipment extends ShipmentOrder {

    private String destinationCountry;
    private boolean customsDocumentsRequired;
    private boolean expressDelivery;

    public InternationalShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String destinationCountry, boolean customsDocumentsRequired, boolean expressDelivery) {super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.destinationCountry = destinationCountry;
        this.customsDocumentsRequired = customsDocumentsRequired;
        this.expressDelivery = expressDelivery;
    }

    @Override
    protected void validateSpecificRules() {
        if (destinationCountry == null || destinationCountry.isBlank()) {
            throw new IllegalArgumentException("Destination country cannot be empty.");
        }
    }

    @Override
    public String getShipmentType() {
        return "International";
    }

    @Override
    protected double calculateBasePrice() {
        return getBaseFee() + getDistanceKm() * 2.10;
    }

    @Override
    protected double calculateAdditionalFee() {
        double fee = 0.0;
        if (customsDocumentsRequired) {
            fee += 45.0;
        }
        if (expressDelivery) {
            fee += 80.0;
        }
        return fee;
    }

    @Override
    protected double applyBusinessDiscount(double price) {
        if (!expressDelivery && getDistanceKm() > 1000) {
            price *= 0.97;
        }
        return price;
    }

    @Override
    public String buildSummaryLine() {
        return String.format("[%s] %s | %s | %s | %.2f km | Customs: %s | Express: %s | Insured: %s | Price: %.2f PLN",
                getOrderNumber(), getCustomerName(), getShipmentType(),
                destinationCountry, getDistanceKm(),
                customsDocumentsRequired ? "yes" : "no",
                expressDelivery ? "yes" : "no",
                isInsured() ? "yes" : "no",
                getLastCalculatedPrice());
    }
}