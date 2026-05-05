abstract class Shipment {
    public final void processOrder() {
        validate();
        calculatePrice();
        printSummary();
    }
    protected void validate() {
        System.out.println("Order validated");
    }
    protected abstract void calculatePrice();
    protected abstract void printSummary();
}