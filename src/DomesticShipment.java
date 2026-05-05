class DomesticShipment extends Shipment implements SummaryPrintable {

    protected void calculatePrice() {

        System.out.println("Domestic price calculated");

    }

    protected void printSummary() {

        System.out.println("Domestic shipment summary");

    }

    public String buildSummaryLine() {

        return "Domestic shipment - cheap";

    }

}
 