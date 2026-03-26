package fit.se;

import fit.se.adapter.DataConverter;
import fit.se.adapter.WebService;
import fit.se.adapter.XmlSystem;
import fit.se.adapter.XmlToJsonAdapter;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   ADAPTER PATTERN - XML ↔ JSON");
        System.out.println("========================================\n");

        // Setup
        XmlSystem legacyXmlSystem = new XmlSystem();
        DataConverter adapter = new XmlToJsonAdapter(legacyXmlSystem);
        WebService webService = new WebService("PaymentAPI", adapter);

        // Case 1: XML → JSON
        System.out.println("--- Case 1: Single field XML → JSON ---\n");
        webService.receiveXml("<username>Alice</username>");

        System.out.println();

        // Case 2: JSON → XML
        System.out.println("--- Case 2: Single field JSON → XML ---\n");
        webService.sendJson("{\"city\":\"Hanoi\"}");

        System.out.println();

        // ---- Case 3: XML → JSON (multi-field) ----
        System.out.println("--- Case 3: Multi-field XML → JSON ---\n");
        String xmlData = "<data><name>Bob</name><age>30</age><email>bob@example.com</email></data>";
        webService.receiveXml(xmlData);

        System.out.println();

        // ---- Case 4: JSON → XML (multi-field) ----
        System.out.println("--- Case 4: Multi-field JSON → XML ---\n");
        webService.sendJson("{\"product\":\"Laptop\",\"price\":\"999\",\"stock\":\"50\"}");

        System.out.println("\n========================================");
        System.out.println("   Adapter Pattern demo complete!");
        System.out.println("========================================");
    }
}
