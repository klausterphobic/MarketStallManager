package console;

import java.util.Arrays;
import exception.DataFileException;
import model.Payment;
import model.Permit;
import model.Vendor;
import service.MarketManager;
import service.OverdueRecord;

import java.util.ArrayList;
import java.util.List;

public class ReportMenu {
    private final MarketManager manager;

    public ReportMenu(MarketManager manager) {
        this.manager = manager;
    }

    public void run() {
        while (true) {
            ConsoleUtils.header("REPORTS");
            System.out.println("  [1] Overdue vendors");
            System.out.println("  [2] Expiring / expired permits");
            System.out.println("  [3] Occupancy summary");
            System.out.println("  [4] Monthly collection");
            System.out.println("  [0] Back");
            int choice = ConsoleUtils.readInt("\n  Choose: ", 0, 4);
            switch (choice) {
                case 0 -> { return; }
                case 1 -> overdue();
                case 2 -> permits();
                case 3 -> occupancy();
                case 4 -> collection();
            }
        }
    }

    private void overdue() {
        List<OverdueRecord> records = manager.getOverdueRecords();
        ConsoleUtils.subheader("OVERDUE VENDORS (sorted by amount)");
        List<String[]> rows = new ArrayList<>();
        for (OverdueRecord r : records) {
            rows.add(new String[]{
                    r.getVendor().getName(),
                    r.getStall().getId(),
                    String.valueOf(r.getPeriods()),
                    ConsoleUtils.money(r.getAmount()),
                    r.getDaysOverdue() + "d"
            });
        }
        ConsoleUtils.table(
                new String[]{"Vendor", "Stall", "Periods", "Amount", "Days Overdue"},
                rows);
        maybeExport("overdue_vendors",
                new String[]{"Vendor", "Stall", "Periods", "Amount", "Days Overdue"},
                rows);
    }

    private void permits() {
        List<Permit> permits = manager.getPermitsNeedingRenewal(30);
        ConsoleUtils.subheader("EXPIRING / EXPIRED PERMITS (within 30 days)");
        List<String[]> rows = new ArrayList<>();
        for (Permit p : permits) {
            Vendor v = manager.findVendor(p.getVendorId());
            rows.add(new String[]{
                    v == null ? "" : v.getName(),
                    p.getPermitType(),
                    p.getPermitNumber(),
                    p.getExpiryDate().toString(),
                    p.getDaysUntilExpiry() + "d",
                    p.getStatus()
            });
        }
        ConsoleUtils.table(
                new String[]{"Vendor", "Type", "Permit No.", "Expiry", "Days", "Status"},
                rows);
        maybeExport("expiring_permits",
                new String[]{"Vendor", "Type", "Permit No.", "Expiry", "Days", "Status"},
                rows);
    }

    private void occupancy() {
        int[] occ = manager.getOccupancySummary();
        double pct = occ[0] == 0 ? 0 : occ[1] * 100.0 / occ[0];
        ConsoleUtils.subheader("OCCUPANCY SUMMARY");
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"Total stalls", String.valueOf(occ[0])});
        rows.add(new String[]{"Occupied", String.valueOf(occ[1])});
        rows.add(new String[]{"Available", String.valueOf(occ[2])});
        rows.add(new String[]{"Occupancy %", String.format("%.1f", pct)});
        rows.add(new String[]{"Collected this month", ConsoleUtils.money(manager.getCollectedThisMonth())});
        ConsoleUtils.table(new String[]{"Metric", "Value"}, rows);
        maybeExport("occupancy_summary", new String[]{"Metric", "Value"}, rows);
    }

    private void collection() {
        List<Payment> payments = manager.getPaymentsThisMonth();
        ConsoleUtils.subheader("MONTHLY COLLECTION");
        List<String[]> rows = new ArrayList<>();
        for (Payment p : payments) {
            Vendor v = manager.findVendor(p.getVendorId());
            rows.add(new String[]{
                    p.getId(), v == null ? "" : v.getName(),
                    ConsoleUtils.money(p.getAmount()),
                    p.getPaymentDate().toString(),
                    p.getPeriodCovered()
            });
        }
        ConsoleUtils.table(
                new String[]{"Payment ID", "Vendor", "Amount", "Date", "Period"},
                rows);
        ConsoleUtils.info("Total: " + ConsoleUtils.money(manager.getCollectedThisMonth()));
        maybeExport("monthly_collection",
                new String[]{"Payment ID", "Vendor", "Amount", "Date", "Period"},
                rows);
    }

    private void maybeExport(String baseName, String[] headers, List<String[]> rows) {
        if (!ConsoleUtils.confirm("  Export this report to CSV?")) {
            ConsoleUtils.pause();
            return;
        }
        String path = ConsoleUtils.readLine("  File path [" + baseName + ".csv]: ").trim();
        if (path.isEmpty()) path = baseName + ".csv";
        List<String> lines = new ArrayList<>();
        lines.add(String.join(",", headers));
        for (String[] r : rows) lines.add(String.join(",", r));
        try {
            manager.exportReport(path, List.of(headers), rows);
            ConsoleUtils.ok("Exported to " + path);
        } catch (DataFileException e) {
            ConsoleUtils.error(e.getMessage());
        }
        ConsoleUtils.pause();
    }
}