class InternationalShipment extends Shipment implements SummaryPrintable {
    protected void calculatePrice() {
        System.out.println("International price calculated (expensive)");
    }
    protected void printSummary() {
        System.out.println("International shipment summary");
    }
    public String buildSummaryLine() {
        return "International shipment - expensive";
    }
}