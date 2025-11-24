# 💼 Club Fund Management System

A modern, feature-rich desktop application for managing club memberships, donations, and financial reports built with Java Swing.

## ✨ Features

### 👥 Member Management
- Add, update, and delete club members
- Track member contact information
- Set monthly contribution amounts
- Advanced search functionality by name and contribution amount
- Real-time data validation

### 💰 Donation Management
- Record donations with automatic month calculation
- Update and delete donation records
- Date-based tracking (DD/MM/YYYY format)
- Individual member donation reports with detailed analytics
- Visual status indicators (✅ Fully Paid, 🟢 Good Standing, 🟡 Partial Payment, 🔴 Payment Required)

### 📊 Financial Reports
- Total contributions overview
- Individual member contribution breakdown
- Daily collection reports
- Real-time data refresh
- Professional formatted reports

## 🎨 Modern UI Features

- **Clean, Modern Design**: Professional color scheme with Bootstrap-inspired colors
- **Inter Font Family**: Modern, readable typography throughout
- **JetBrains Mono**: Monospace font for reports and data display
- **Responsive Tables**: Enhanced table styling with proper spacing and colors
- **Hover Effects**: Interactive buttons with smooth color transitions
- **Emoji Icons**: Visual indicators for better UX (👥, 💰, 📊, ✅, 🔴, etc.)
- **Improved Readability**: Well-formatted donation reports with box drawing characters
- **Anti-aliasing**: Smooth text rendering for better visual quality

## 🛠️ Technology Stack

- **Java Swing**: Desktop GUI framework
- **MySQL**: Database management
- **JDBC**: Database connectivity
- **Log4j 2.25.1**: Logging framework
- **MySQL Connector/J 9.4.0**: MySQL driver

## 📁 Project Structure

```
club-fund-management/
├── src/
│   ├── dao/              # Data Access Objects
│   │   ├── DonationDAO.java
│   │   ├── MemberDAO.java
│   │   └── ReportDAO.java
│   ├── model/            # Data Models
│   │   ├── Donation.java
│   │   └── Member.java
│   ├── ui/               # User Interface
│   │   ├── ClubFundApp.java
│   │   ├── DonationPanel.java
│   │   ├── MemberPanel.java
│   │   └── ReportPanel.java
│   ├── util/             # Utilities
│   │   └── DatabaseConnection.java
│   ├── config.properties # Database configuration
│   └── log4j2.xml       # Logging configuration
├── lib/                  # External libraries
├── out/                  # Compiled classes
└── start.bat            # Build and run script

```

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- MySQL Server
- Windows OS (for start.bat script)

### Database Setup

1. Create a MySQL database named `club_fund_db`
2. Update `src/config.properties` with your database credentials:
   ```properties
   db.url=jdbc:mysql://localhost:3306/club_fund_db
   db.user=your_username
   db.password=your_password
   ```

### Running the Application

Simply double-click `start.bat` or run it from command line:

```cmd
start.bat
```

The script will:
1. Clean previous builds
2. Compile all Java source files
3. Copy configuration files
4. Launch the application

## 📊 Individual Donation Report Format

The enhanced donation report includes:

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
```

## 🎯 Key Improvements

### UI/UX Enhancements
- Increased window size to 1200x750 for better visibility
- Modern color palette with professional grays and accent colors
- Enhanced button styling with hover effects and proper padding
- Improved table headers with better contrast
- Better text field styling with proper borders and padding
- Larger, more readable fonts throughout

### Donation Report Improvements
- Professional box-drawing characters for structure
- Clear section headers with emoji indicators
- Tabular format for donation history
- Comprehensive annual summary with percentage tracking
- Visual status indicators based on payment progress
- Timestamp for report generation
- Auto-scroll to top for better readability

### Code Quality
- Consistent styling methods across all panels
- Proper color scheme constants
- Enhanced error messages with emoji indicators
- Better separation of concerns
- Improved code readability

## 📝 License

This project is for educational and club management purposes.

## 🤝 Contributing

Feel free to fork this project and submit pull requests for any improvements.

## 📧 Support

For issues or questions, please check the application logs in `app.log`.
