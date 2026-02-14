/*
 * Versión para el curso Duke (usa FileResource y CSVParser).
 * Requiere: edu.duke (courserajava.jar) y Apache Commons CSV (apache-csv.jar).
 * Compilar: javac -cp ".;courserajava.jar;apache-csv.jar" ExportDataDuke.java
 * Ejecutar: java -cp ".;courserajava.jar;apache-csv.jar" ExportDataDuke
 */
import edu.duke.FileResource;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

public class ExportDataDuke {

    /**
     * Part 1: Crea CSVParser y llama cada método de las partes 2, 3, 4 y 5.
     * Resetea el parser antes de cada llamada (fr.getCSVParser() de nuevo).
     */
    public void tester() {
        FileResource fr = new FileResource("exports_small.csv");
        CSVParser parser = fr.getCSVParser();

        // Part 2
        System.out.println("=== Part 2: countryInfo ===");
        System.out.println(countryInfo(parser, "Nauru"));
        parser = fr.getCSVParser();
        System.out.println(countryInfo(parser, "Malawi"));
        System.out.println();

        // Part 3
        parser = fr.getCSVParser();
        System.out.println("=== Part 3: listExportersTwoProducts (coffee, tea) ===");
        listExportersTwoProducts(parser, "coffee", "tea");
        System.out.println();

        // Part 4
        parser = fr.getCSVParser();
        System.out.println("=== Part 4: numberOfExporters ===");
        System.out.println("Countries exporting gold: " + numberOfExporters(parser, "gold"));
        parser = fr.getCSVParser();
        System.out.println("Countries exporting coffee: " + numberOfExporters(parser, "coffee"));
        System.out.println();

        // Part 5
        parser = fr.getCSVParser();
        System.out.println("=== Part 5: bigExporters (above $999,999,999) ===");
        bigExporters(parser, "$999,999,999");
    }

    public String countryInfo(CSVParser parser, String country) {
        for (CSVRecord record : parser) {
            if (record.get("Country").equalsIgnoreCase(country)) {
                return country + ": " + record.get("Exports") + ": " + record.get("Value (dollars)");
            }
        }
        return "NOT FOUND";
    }

    public void listExportersTwoProducts(CSVParser parser, String exportItem1, String exportItem2) {
        for (CSVRecord record : parser) {
            String exports = record.get("Exports");
            if (exports.contains(exportItem1) && exports.contains(exportItem2)) {
                System.out.println(record.get("Country"));
            }
        }
    }

    public int numberOfExporters(CSVParser parser, String exportItem) {
        int count = 0;
        for (CSVRecord record : parser) {
            if (record.get("Exports").contains(exportItem)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Part 5: Prints countries whose export value string is longer than amount string.
     * Compare by string length only (no parsing).
     */
    public void bigExporters(CSVParser parser, String amount) {
        int amountLen = amount.length();
        for (CSVRecord record : parser) {
            String valueStr = record.get("Value (dollars)");
            if (valueStr.length() > amountLen) {
                System.out.println(record.get("Country") + " " + valueStr);
            }
        }
    }

    public static void main(String[] args) {
        ExportDataDuke exportData = new ExportDataDuke();
        exportData.tester();
    }
}
