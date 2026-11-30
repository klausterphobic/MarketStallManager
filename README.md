# Local Public Market Stall Management System

A Java-based console desktop application designed to centralize and automate vendor registration, stall assignment, rental payment tracking, permit renewal monitoring, and financial reporting for municipal public market offices.

---

## 1. Project Title
**Local Public Market Stall Management System: A Java-Based Application for Vendor, Stall, and Permit Administration**

## 2. Project Description
The **Local Public Market Stall Management System** replaces manual paper logbooks and fragmented spreadsheets with a structured, offline-capable Object-Oriented Java application. Built with a clean layered architecture (`model`, `exception`, `data`, `service`, `console`), the system enforces role-based access control (Admin vs. Staff), prevents duplicate stall assignments, computes polymorphic rental rates by stall category, generates printable payment receipts saved directly to disk, flags expiring or expired sanitary and business permits, and exports reports to CSV format.

## 3. Problem Being Addressed
Small and mid-sized municipal public markets commonly rely on handwritten logbooks kept by a single market officer, causing recurring operational issues:
* **Lost and Duplicated Records:** Physical logbooks and paper receipts are vulnerable to misplacement, damage, and manual transcription errors.
* **Double-Booking of Stalls:** Without centralized occupancy validation, two vendors can accidentally be assigned to the same physical stall.
* **Missed Permit Renewals:** Sanitary and business permits expire silently without automated reminders, exposing vendors to inspection penalties or temporary closure.
* **Error-Prone Overdue Rent Calculations:** Computing unpaid daily or monthly rental periods manually across different stall categories is slow and prone to miscalculation.
* **Time-Consuming Treasury Reporting:** Compiling overdue lists and monthly collection summaries for the municipal treasurer requires hours of manual tallying.

## 4. Project Objectives
### General Objective
To develop a functional, offline-first Java console application that automates vendor, stall, rental payment, and permit administration for a local public market office using core Object-Oriented Programming (OOP) principles.

### Specific Objectives
1. Maintain a validated **Vendor Registry** enforcing 11-digit Philippine mobile contact numbers (`09XXXXXXXXX`), business types, and registration dates.
2. Manage a **Stall Directory** categorized into Dry Goods, Wet, and Food stalls with Daily or Monthly billing cycles and automatic double-booking prevention.
3. Process **Rental Payments** that automatically update each vendor's `paidUntil` coverage date and generate formatted `.txt` receipts under `receipts/`.
4. Automatically detect **Overdue Vendors** and compute total unpaid balances based on elapsed billing periods and polymorphic stall rates.
5. Track **Sanitary and Business Permits** and classify each as `VALID`, `EXPIRING` (within 30 days), or `EXPIRED`.
6. Provide a live **Market Dashboard** summarizing stall occupancy, monthly collections, overdue accounts, and urgent permit renewals.
7. Export operational and financial **Reports** (Overdue Vendors, Expiring Permits, Occupancy Summary, Monthly Collection) to `.csv` files.
8. Enforce **Role-Based Access Control** (`ADMIN` and `STAFF`) with SHA-256 password hashing and automatic CSV persistence under `data/`.

## 5. Target Users
| User Role | Responsibilities & System Access |
| :--- | :--- |
| **Market Administrator (`ADMIN`)** | Full administrative access: manage staff/admin accounts, create/edit/delete stalls and rental rates, register/delete vendors, assign/release stalls, record/delete payments, manage permits, and export reports. |
| **Market Staff (`STAFF`)** | Daily counter operations: register and update vendors, assign and release available stalls, record rental payments, issue/view receipts, add/renew permits, and view dashboards/reports. Restricted from deleting records, modifying stall rates, or managing user accounts. |

## 6. Main Features
* **Role-Based Authentication & SHA-256 Security:** Separate Admin and Staff login flows with 3-attempt lockout protection and SHA-256 hashed credentials.
* **Interactive Market Dashboard:** At-a-glance metrics for total/occupied/available stalls, occupancy percentage, monthly revenue collected, overdue vendor table, and permits due within 30 days.
* **Vendor & Stall Management with Double-Booking Protection:** Complete CRUD operations with strict validation blocking already-occupied stalls or vendors who already hold an active stall.
* **Automated Billing, Overdue Computation & Receipt Generation:** Dynamic overdue balance computation (daily or monthly periods) and instant `.txt` receipt generation saved to `receipts/receipt_<ID>_<DATE>.txt`.
* **Permit Compliance & Status Filtering:** Automatic classification of Sanitary and Business permits (`VALID`, `EXPIRING`, `EXPIRED`) with one-key status filtering.
* **One-Click CSV Reporting & Offline Persistence:** Automatic loading and saving across five normalized CSV files (`users.csv`, `vendors.csv`, `stalls.csv`, `payments.csv`, `permits.csv`) plus custom CSV report exports.

## 7. Technologies Used
* **Language:** Java (JDK 17+ / Java SE)
* **Architecture:** Layered OOP Architecture (`model`, `exception`, `data`, `service`, `console`)
* **Storage:** Local File I/O (`java.nio.file`) with CSV persistence and `.txt` receipt generation
* **Security:** `java.security.MessageDigest` (SHA-256 password hashing)
* **Date & Time API:** `java.time.LocalDate`, `java.time.YearMonth`, `java.time.temporal.ChronoUnit`
* **Version Control:** Git & GitHub

## 8. Team Members and Roles
*College of Informatics and Computing Sciences — Batangas State University (Alangilan Campus)*

| Role | Team Member | Primary Responsibilities |
| :--- | :--- | :--- |
| **Project Leader** | **Dan Marco Bernal** | Project coordination, milestone tracking, repository structure setup, integration review, and final testing oversight. |
| **Lead Programmer** | **John Romel Abuedo** | Core OOP domain modeling, service engine (`MarketManager`), CSV persistence (`FileHandler`), exception handling, and console UI implementation. |
| **System / Design Lead** | **John Emmanuel Balbalosa** | System architecture, UML Class Diagram design, entity-relationship mapping, business rule specification, and workflow design. |
| **Documentation Lead** | **Jullianne Faith Rosas** | `README.md` authoring, test case documentation, weekly check-in logs, user manual instructions, and console screenshot capture. |

## 9. OOP Concepts Demonstrated
| OOP Principle | Implementation in the System |
| :--- | :--- |
| **Abstraction** | `User`, `Stall`, and `Permit` are declared `abstract` with abstract contracts (`getRole()`, `canDelete()`, `computeRent()`, `getStallType()`, `getPermitType()`). The `Storable` interface abstracts CSV serialization (`toCsv()`, `getId()`) across all persistent entities. |
| **Encapsulation** | All model fields are `private` with controlled getters and validated setters (e.g., `Vendor.setContact()` enforces `^09\d{9}$`, `Stall.setRate()` rejects negative rates, `Stall.setBillingType()` restricts values to `DAILY` or `MONTHLY`). |
| **Inheritance** | `Admin` and `Staff` extend `User`; `DryGoodsStall`, `WetStall`, and `FoodStall` extend `Stall`; `SanitaryPermit` and `BusinessPermit` extend `Permit`, inheriting common attributes and CSV helpers while specializing behavior. |
| **Polymorphism** | `computeRent()` dynamically applies category multipliers (`DryGoodsStall` = `1.0x`, `WetStall` = `1.10x`, `FoodStall` = `1.20x`) without `if/else` type checks in `MarketManager`. Similarly, `user.canDelete()` polymorphically governs menu visibility and permission checks across `Admin` and `Staff`. |
| **Exception Handling** | Four custom checked exceptions (`InvalidLoginException`, `StallOccupiedException`, `InvalidInputException`, `DataFileException`) separate business-rule violations and file I/O errors from console presentation, preventing crashes on invalid input. |

## 10. Instructions for Running the Program
### Prerequisites
* Java Development Kit (**JDK 17** or higher) installed and added to your system `PATH`.

### Compile and Run via Terminal / Command Prompt
1. Clone or download this repository and open a terminal inside the project root directory:
   ```bash
   cd Local-Public-Market-Stall-Management-System
   ```
2. Compile all Java source files into the `bin/` directory:
   ```bash
   javac -d bin src/model/*.java src/exception/*.java src/data/*.java src/service/*.java src/console/*.java
   ```
3. Run the console application:
   ```bash
   java -cp bin console.ConsoleMain
   ```
4. **Default Seed Accounts** (automatically generated in `data/users.csv` on first launch):
   * **Administrator:** Username `admin` | Password `admin123`
   * **Staff:** Username `staff` | Password `staff123`

## 11. Sample Screenshots
> *Note: Place captured terminal screenshots inside the `screenshots/` folder and update the filenames below if needed.*

* `screenshots/01_login_screen.png` — Role selection (`Admin` / `Staff`) and credential authentication prompt.
* `screenshots/02_dashboard.png` — Live occupancy statistics, monthly collection summary, overdue vendor list, and renewal alerts.
* `screenshots/03_stall_management.png` — Polymorphic stall directory showing base rates vs. computed rents and vendor assignments.
* `screenshots/04_payment_receipt.png` — Recording a rental payment and generating an official `.txt` receipt.
* `screenshots/05_permit_tracking.png` — Permit registry displaying `VALID`, `EXPIRING`, and `EXPIRED` status badges.

## 12. Known Limitations
1. **Local CSV Storage Only:** Uses flat CSV files (`data/*.csv`) rather than a relational DBMS (MySQL/SQLite); designed for single-user offline desktop operation without concurrent multi-terminal locking.
2. **Plaintext Console Password Entry:** Standard `java.util.Scanner` does not mask typed characters in standard IDE consoles.
3. **Hardcoded Business Constants:** Stall category surcharges (`10%` Wet, `20%` Food) and the `30-day` expiring permit window are defined as constants rather than an external settings file.
4. **No Automated SMS/Email Notifications:** Permit expiration alerts are displayed inside the dashboard and reports rather than dispatched via SMS or email gateways.
5. **Manual Backup:** Data backups require copying the `data/` and `receipts/` folders manually.

## 13. Future Improvements
* Migrate persistence from CSV files to an embedded SQLite or MySQL database with transaction support.
* Add configurable surcharge rates and renewal threshold settings via an Admin Settings menu.
* Implement masked password input using `System.console().readPassword()` when executed in native OS terminals.
* Add automated daily backup archiving and full audit trail logging for edit/delete actions.

## 14. Project Contributors
* **Dan Marco Bernal** — Project Leader
* **John Romel Abuedo** — Lead Programmer
* **John Emmanuel Balbalosa** — System / Design Lead
* **Jullianne Faith Rosas** — Documentation Lead
