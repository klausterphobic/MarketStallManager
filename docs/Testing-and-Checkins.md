# Testing Documentation & Weekly Check-In Log
**Prepared by:** Jullianne Faith Rosas (Documentation Lead) & Dan Marco Bernal (Project Leader)

---

## 1. Functional Test Cases

| Test ID | Module | Test Scenario | Input / Action | Expected Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-01** | Authentication | Valid Admin Login | Role: `ADMIN`, User: `admin`, Pass: `admin123` | Grants full access including `[7] Manage Users` and delete actions. | Passed |
| **TC-02** | Authentication | Valid Staff Login | Role: `STAFF`, User: `staff`, Pass: `staff123` | Grants counter access; hides `[7] Manage Users` and blocks delete/rate edits. | Passed |
| **TC-03** | Authentication | Invalid Credentials | Wrong password entered 3 times | Throws `InvalidLoginException`, shows remaining attempts, returns to role menu. | Passed |
| **TC-04** | Vendors | Contact Validation | Contact: `12345` (not `09XXXXXXXXX`) | Rejects input via `InvalidInputException` with clear format message. | Passed |
| **TC-05** | Stalls | Double-Booking Prevention | Assign vendor to an already `OCCUPIED` stall | Throws `StallOccupiedException`; stall assignment remains unchanged. | Passed |
| **TC-06** | Stalls | Polymorphic Rent Computation | Create `DRY` (1500), `WET` (1800), `FOOD` (300) | Computes PHP 1,500.00, PHP 1,980.00, and PHP 360.00 respectively. | Passed |
| **TC-07** | Payments | Record Payment & Receipt | Record PHP 1,500.00 for `V1` until `2026-12-30` | Updates `V1` `paidUntil`, appends to `payments.csv`, saves `.txt` receipt. | Passed |
| **TC-08** | Permits | Expiry Classification | Issue dates with expiry `-20d`, `+10d`, `+200d` | Classifies as `EXPIRED`, `EXPIRING`, and `VALID` accurately. | Passed |
| **TC-09** | Reports | CSV Export | Export Overdue Vendors report | Creates valid `.csv` file with headers and formatted rows. | Passed |

---

## 2. Project Check-In Summary
1. **What has been completed?**
   * Full OOP class hierarchy (`User`, `Stall`, `Permit`, `Vendor`, `Payment`, `Storable`), CSV persistence (`FileHandler`), business service (`MarketManager`), and interactive console menus (`ConsoleMain` through `ReportMenu`).
2. **What is currently being developed?**
   * Final GitHub repository structuring, UML documentation, test verification, and presentation deck preparation.
3. **What problems or difficulties were encountered?**
   * Ensuring `Vendor.paidUntil` stays synchronized when payments are loaded from CSV or deleted by an Admin—resolved via `MarketManager.recalculatePaidUntil()`.
   * Preventing CSV corruption when users enter commas in text fields—resolved via `MarketManager.clean()`.
4. **What changes were made to the project?**
   * Added automatic seed data generation in `FileHandler.ensureFiles()` so evaluators can test overdue vendors, expiring permits, and occupancy metrics immediately on first launch.
5. **What will be completed before the next check-in?**
   * Final class presentation (10-minute walkthrough + 5-minute Q&A) and repository submission.
