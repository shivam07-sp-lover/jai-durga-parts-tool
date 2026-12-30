import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PartsReorderTool {

    static final int BUFFER_WEEKS = 2;
    static final int CRITICAL_STOCK_LIMIT = 2;
    static final String CSV_FILE = "data.csv";

    static class Part {
        String id, name, category, notes;
        double unitCost;
        int currentStock, minRequired, weeklyUsed, lastRestockedDays;

        Part(String id, String name, String category, double unitCost,
             int currentStock, int minRequired, int weeklyUsed,
             int lastRestockedDays, String notes) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.unitCost = unitCost;
            this.currentStock = currentStock;
            this.minRequired = minRequired;
            this.weeklyUsed = weeklyUsed;
            this.lastRestockedDays = lastRestockedDays;
            this.notes = notes;
        }
    }

    public static void main(String[] args) {
        String filePath = (args.length > 0) ? args[0] : CSV_FILE;
        List<Part> parts = new ArrayList<>();
        int skippedRows = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            int lineNum = 1;

            while ((line = br.readLine()) != null) {
                lineNum++;
                if (line.trim().isEmpty()) continue;

                String[] cols = line.split(",", -1);
                if (cols.length < 8) {
                    System.out.println("[WARNING] Row " + lineNum + " skipped (columns kam hain): " + line);
                    skippedRows++;
                    continue;
                }

                try {
                    String id = cols[0].trim();
                    String name = cols[1].trim();
                    String category = cols[2].trim();
                    double unitCost = Double.parseDouble(cols[3].trim());
                    int currentStock = Integer.parseInt(cols[4].trim());
                    int minRequired = Integer.parseInt(cols[5].trim());
                    int weeklyUsed = Integer.parseInt(cols[6].trim());
                    int lastRestockedDays = Integer.parseInt(cols[7].trim());
                    String notes = (cols.length >= 9) ? cols[8].trim() : "";

                    if (name.isEmpty() || unitCost < 0 || currentStock < 0 || minRequired < 0 || weeklyUsed < 0) {
                        System.out.println("[WARNING] Row " + lineNum + " skipped (invalid/negative value): " + line);
                        skippedRows++;
                        continue;
                    }

                    parts.add(new Part(id, name, category, unitCost, currentStock,
                            minRequired, weeklyUsed, lastRestockedDays, notes));
                } catch (NumberFormatException e) {
                    System.out.println("[WARNING] Row " + lineNum + " skipped (number format galat hai): " + line);
                    skippedRows++;
                }
            }
        } catch (IOException e) {
            System.out.println("Error: '" + filePath + "' file nahi mili ya read nahi hui. " + e.getMessage());
            return;
        }

        System.out.println("\n=== JAI DURGA ELECTRICALS - PARTS REORDER REPORT ===");
        System.out.println("Buffer Weeks: " + BUFFER_WEEKS + " | Critical Limit: <= " + CRITICAL_STOCK_LIMIT);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-5s %-28s %-8s %-8s %-10s %-10s %s%n",
                "ID", "Part Name", "Stock", "Order", "Est.Cost", "Status", "Notes");
        System.out.println("--------------------------------------------------------------------------------");

        double totalEstimatedCost = 0.0;
        int criticalCount = 0;
        int reorderCount = 0;

        for (Part p : parts) {
            int targetStock = Math.max(p.minRequired, p.weeklyUsed * BUFFER_WEEKS);
            int orderQty = Math.max(0, targetStock - p.currentStock);
            double estCost = orderQty * p.unitCost;

            String status;
            if (p.currentStock <= CRITICAL_STOCK_LIMIT) {
                status = "CRITICAL";
                criticalCount++;
            } else if (orderQty > 0) {
                status = "REORDER";
                reorderCount++;
            } else {
                status = "OK";
            }

            if (orderQty > 0) {
                totalEstimatedCost += estCost;
            }

            System.out.printf("%-5s %-28s %-8d %-8d Rs.%-7.0f %-10s %s%n",
                    p.id,
                    p.name.length() > 27 ? p.name.substring(0, 27) : p.name,
                    p.currentStock,
                    orderQty,
                    estCost,
                    status,
                    p.notes);
        }

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Total Valid Parts Checked : " + parts.size());
        System.out.println("Skipped Bad Rows          : " + skippedRows);
        System.out.println("CRITICAL Parts (Urgent)   : " + criticalCount);
        System.out.println("REORDER Parts             : " + reorderCount);
        System.out.printf ("Estimated Wholesale Budget: Rs. %.2f%n", totalEstimatedCost);
        System.out.println("================================================================================");
    }
}