import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Parses export data from CSV files and provides methods to query country exports.
 * CSV format: Country, Exports (comma-separated items), Value (dollars) e.g. "$400,000,000"
 *
 * Uses standard Java only (no Duke library required).
 */
public class ExportData {

    /** Folder where CSV data files live; use "." for same directory. */
    private static final String DATA_FOLDER = ".";

    /**
     * Part 1: Creates CSVParser and calls each method from parts 2, 3, 4, and 5.
     * Resets parser before each method call.
     */
    public void tester() {
        String path = DATA_FOLDER.equals(".") ? "exports_small.csv" : DATA_FOLDER + "/exports_small.csv";
        List<Map<String, String>> records = loadCSV(path);
        if (records == null) {
            System.out.println("Error: Could not load exports_small.csv");
            return;
        }

        // Part 2: countryInfo - info about a country's exports
        System.out.println("=== Part 2: countryInfo ===");
        System.out.println(countryInfo(records, "Nauru"));
        System.out.println(countryInfo(records, "Malawi"));
        System.out.println();

        // Part 3: listExportersTwoProducts - countries that export both items
        System.out.println("=== Part 3: listExportersTwoProducts (coffee, tea) ===");
        listExportersTwoProducts(records, "coffee", "tea");
        System.out.println();

        // Part 4: numberOfExporters - count countries exporting an item
        System.out.println("=== Part 4: numberOfExporters ===");
        System.out.println("Countries exporting gold: " + numberOfExporters(records, "gold"));
        System.out.println("Countries exporting coffee: " + numberOfExporters(records, "coffee"));
        System.out.println();

        // Part 5: bigExporters - countries with exports above amount
        System.out.println("=== Part 5: bigExporters (above $999,999,999) ===");
        bigExporters(records, "$999,999,999");
    }

    /**
     * Loads CSV from path (relative to current working directory).
     */
    private List<Map<String, String>> loadCSV(String filename) {
        List<Map<String, String>> records = new ArrayList<>();
        String[] headers = null;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            int row = 0;
            while ((line = br.readLine()) != null) {
                List<String> values = parseCSVLine(line);
                if (row == 0) {
                    headers = values.toArray(new String[0]);
                } else if (headers != null && values.size() == headers.length) {
                    Map<String, String> record = new HashMap<>();
                    for (int i = 0; i < headers.length; i++) {
                        record.put(headers[i], values.get(i));
                    }
                    records.add(record);
                }
                row++;
            }
        } catch (IOException e) {
            return null;
        }
        return records;
    }

    /**
     * Parses a CSV line, handling quoted fields that may contain commas.
     */
    private List<String> parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(current.toString().trim());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        result.add(current.toString().trim());
        return result;
    }

    /**
     * Part 2: Returns info about a country's exports and value, or "NOT FOUND".
     */
    public String countryInfo(List<Map<String, String>> records, String country) {
        for (Map<String, String> record : records) {
            String recordCountry = record.get("Country");
            if (recordCountry != null && recordCountry.equalsIgnoreCase(country)) {
                String exports = record.get("Exports");
                String value = record.get("Value (dollars)");
                return country + ": " + exports + ": " + value;
            }
        }
        return "NOT FOUND";
    }

    /**
     * Part 3: Prints countries that export both exportItem1 and exportItem2.
     */
    public void listExportersTwoProducts(List<Map<String, String>> records,
            String exportItem1, String exportItem2) {
        for (Map<String, String> record : records) {
            String exports = record.get("Exports");
            if (exports != null && exports.contains(exportItem1) && exports.contains(exportItem2)) {
                System.out.println(record.get("Country"));
            }
        }
    }

    /**
     * Part 4: Returns the number of countries that export the given exportItem.
     */
    public int numberOfExporters(List<Map<String, String>> records, String exportItem) {
        int count = 0;
        for (Map<String, String> record : records) {
            String exports = record.get("Exports");
            if (exports != null && exports.contains(exportItem)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Part 5: Prints countries whose export value string is longer than amount string.
     * Compare by string length only (no parsing). amount format: "$999,999,999"
     */
    public void bigExporters(List<Map<String, String>> records, String amount) {
        int amountLen = amount.length();
        for (Map<String, String> record : records) {
            String valueStr = record.get("Value (dollars)");
            if (valueStr != null && valueStr.length() > amountLen) {
                System.out.println(record.get("Country") + " " + valueStr);
            }
        }
    }

    public static void main(String[] args) {
        ExportData exportData = new ExportData();
        exportData.tester();
    }
}
