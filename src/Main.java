public class Main {

    public static void main(String[] args) {

        Shipment s1 = new DomesticShipment();

        s1.processOrder();

        System.out.println("----------");

        Shipment s2 = new InternationalShipment();

        s2.processOrder();

        System.out.println("----------");

        SummaryPrintable sp = new InternationalShipment();

        System.out.println(sp.buildSummaryLine());

    }

}
