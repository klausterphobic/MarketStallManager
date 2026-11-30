package console;

import model.Permit;
import model.User;
import model.Vendor;
import service.MarketManager;
import service.OverdueRecord;

import java.util.ArrayList;
import java.util.List;

public class MainMenu {
    private final MarketManager manager;
    private final User user;

    public MainMenu(MarketManager manager, User user) {
        this.manager = manager;
        this.user = user;
    }

    public void run() {
        while (true) {
            ConsoleUtils.header("MAIN MENU");
            System.out.println("  Signed in: " + user.getFullName() + " (" + user.getRole() + ")");
            System.out.println();
            System.out.println("  [1] Dashboard");
            System.out.println("  [2] Vendors");
            System.out.println("  [3] Stalls");
            System.out.println("  [4] Payments");
            System.out.println("  [5] Permits");
            System.out.println("  [6] Reports");
            if (user.canDelete()) {
                System.out.println("  [7] Manage Users");
            }
            System.out.println("  [0] Logout");
            System.out.println();
            int max = user.canDelete() ? 7 : 6;
            int choice = ConsoleUtils.readInt("  Choose: ", 0, max);
            switch (choice) {
                case 0 -> { return; }
                case 1 -> dashboard();
                case 2 -> new VendorMenu(manager, user).run();
                case 3 -> new StallMenu(manager, user).run();
                case 4 -> new PaymentMenu(manager, user).run();
                case 5 -> new PermitMenu(manager, user).run();
                case 6 -> new ReportMenu(manager).run();
                case 7 -> { if (user.canDelete()) new UserMenu(manager, user).run(); }
            }
        }
    }

    private void dashboard() {
        ConsoleUtils.header("DASHBOARD");

        int[] occ = manager.getOccupancySummary();
        double pct = occ[0] == 0 ? 0 : occ[1] * 100.0 / occ[0];
        System.out.printf("  Stalls       : %d total | %d occupied | %d available | %.0f%% occupancy%n",
                occ[0], occ[1], occ[2], pct);
        System.out.printf("  Vendors      : %d registered%n", manager.getVendors().size());
        System.out.printf("  Collected    : %s this month%n", ConsoleUtils.money(manager.getCollectedThisMonth()));
        System.out.printf("  Overdue      : %d vendor(s)%n", manager.getOverdueRecords().size());
        System.out.printf("  Permits due  : %d within 30 days or expired%n",
                manager.getPermitsNeedingRenewal(30).size());

        // ---- Overdue table
        List<OverdueRecord> overdue = manager.getOverdueRecords();
        ConsoleUtils.subheader("OVERDUE VENDORS");
        List<String[]> rows = new ArrayList<>();
        for (OverdueRecord r : overdue) {
            rows.add(new String[]{
                    r.getVendor().getName(),
                    r.getStall().getId(),
                    ConsoleUtils.money(r.getAmount()),
                    r.getDaysOverdue() + "d"
            });
        }
        ConsoleUtils.table(new String[]{"Vendor", "Stall", "Amount", "Days"}, rows);

        // ---- Permits table
        List<Permit> permits = manager.getPermitsNeedingRenewal(30);
        ConsoleUtils.subheader("PERMITS NEEDING RENEWAL");
        List<String[]> prs = new ArrayList<>();
        for (Permit p : permits) {
            Vendor v = manager.findVendor(p.getVendorId());
            prs.add(new String[]{
                    v == null ? "Unknown" : v.getName(),
                    p.getPermitType(),
                    p.getPermitNumber(),
                    p.getExpiryDate().toString(),
                    p.getStatus()
            });
        }
        ConsoleUtils.table(new String[]{"Vendor", "Type", "Permit No.", "Expiry", "Status"}, prs);

        ConsoleUtils.pause();
    }
}