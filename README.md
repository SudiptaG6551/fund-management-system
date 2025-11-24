💼 Club Fund Management System
A desktop application for managing club memberships, donations, and financial tracking built with Java Swing and MySQL.
✨ Features
👥 Member Management

Add, edit, and remove club members
Store member contact details and monthly contribution amounts
Search members by name or contribution amount
Input validation to prevent incorrect data entry

💰 Donation Tracking

Record member donations with date and amount
Automatic calculation of months covered based on contribution
Edit or delete donation records
View individual member donation history
Payment status indicators (✅ Fully Paid, 🟢 Good Standing, 🟡 Partial Payment, 🔴 Payment Required)

📊 Reports & Analytics

View total club contributions
Individual member contribution breakdown
Daily collection summaries
Detailed member donation reports with payment progress
Real-time data updates

🎨 UI Design

Clean interface with modern color scheme
Inter font for main text, JetBrains Mono for reports
Responsive tables with hover effects
Visual feedback on buttons and interactive elements
Emoji icons for better user experience
Well-formatted reports with box-drawing characters

🛠️ Tech Stack

Java Swing - GUI framework
MySQL - Database
JDBC - Database connectivity
Log4j 2.25.1 - Application logging
MySQL Connector/J 9.4.0 - MySQL driver

📁 Project Structure
club-fund-management/
├── src/
│   ├── dao/              # Database operations
│   │   ├── DonationDAO.java
│   │   ├── MemberDAO.java
│   │   └── ReportDAO.java
│   ├── model/            # Data classes
│   │   ├── Donation.java
│   │   └── Member.java
│   ├── ui/               # UI components
│   │   ├── ClubFundApp.java
│   │   ├── DonationPanel.java
│   │   ├── MemberPanel.java
│   │   ├── ReportPanel.java
│   │   └── IndividualReportPanel.java
│   ├── util/             # Helper classes
│   │   └── DatabaseConnection.java
│   ├── config.properties.example
│   └── log4j2.xml
├── lib/                  # JAR files
├── out/                  # Compiled classes
└── start.bat            # Batch script to run
🚀 Setup Instructions
What You Need

Java JDK 8 or higher
MySQL Server
Windows (for the batch script)

Database Configuration

Create a database named club_fund_db in MySQL
Execute this SQL to create tables:

sql   CREATE TABLE members (
       id INT AUTO_INCREMENT PRIMARY KEY,
       name VARCHAR(100) NOT NULL,
       contact VARCHAR(20),
       contribution DOUBLE NOT NULL
   );

   CREATE TABLE donations (
       id INT AUTO_INCREMENT PRIMARY KEY,
       member_id INT NOT NULL,
       amount DOUBLE NOT NULL,
       months_covered DOUBLE,
       date VARCHAR(20),
       FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
   );

Copy config.properties.example to config.properties
Update your database credentials:

properties   db.url=jdbc:mysql://localhost:3306/club_fund_db
   db.user=root
   db.password=your_password
Running the App
Double-click start.bat or run from terminal:
cmdstart.bat
```

The script handles compilation and execution automatically.

## 📊 Donation Report Example
```
╔════════════════════════════════════════════════════════════╗
║           INDIVIDUAL DONATION REPORT                       ║
╚════════════════════════════════════════════════════════════╝

👤 Member Name       : John Doe
📞 Contact           : 1234567890
💵 Monthly Required  : ₹500.00
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

📋 DONATION HISTORY
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Date            Amount          Months Covered
───────────────────────────────────────────────────────────
01/01/2024      ₹1500.00        3.00 months
15/04/2024      ₹3000.00        6.00 months

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 ANNUAL SUMMARY (12-Month Period)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

   Total Required    : ₹6000.00
   Total Paid        : ₹4500.00
   Balance Due       : ₹1500.00
   Payment Progress  : 75.0%

   Status: 🟢 GOOD STANDING

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Generated on: 25/11/2025 14:30
🎯 Technical Highlights
Architecture

DAO Pattern: Separates database logic from UI code
MVC Structure: Models hold data, DAOs handle persistence, UI manages presentation
Connection Pooling: Efficient database connection management
Error Handling: Try-catch blocks with proper logging

UI Implementation

Custom styling methods for consistent look
Event-driven programming with ActionListeners
JTable with custom renderers for data display
Modal dialogs for user input
Real-time data refresh after operations

Features Worth Noting

Automatic month calculation based on contribution amount
Cascade delete on foreign key relationships
Date formatting and validation (DD/MM/YYYY)
Payment status algorithm with threshold-based categorization
Professional report generation with Unicode box characters

🐛 Troubleshooting
Database Connection Failed

Check if MySQL service is running
Verify credentials in config.properties
Ensure database club_fund_db exists

ClassNotFoundException

Ensure all JAR files are in the lib/ folder
Check if MySQL Connector is properly added

Compilation Errors

Verify JDK is properly installed
Check if JAVA_HOME is set correctly

📝 Future Enhancements

Export reports to PDF/Excel
Backup and restore functionality
Email notifications for pending payments
Multi-year data analysis
Dashboard with charts and graphs

📧 Contact
Check app.log for detailed error messages and application logs.
