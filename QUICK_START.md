# 🚀 Quick Start Guide

## Running the Application

### Option 1: Using the Batch Script (Recommended)
Simply double-click `start.bat` in the project root directory.

The script will automatically:
1. ✅ Clean previous builds
2. ✅ Compile all Java files
3. ✅ Copy configuration files
4. ✅ Launch the application

### Option 2: Manual Compilation

```cmd
# Clean and create output directory
rmdir /s /q out
mkdir out

# Copy configuration files
copy src\config.properties out\
copy src\log4j2.xml out\

# Compile
set CLASSPATH=lib\*
javac -cp %CLASSPATH% -d out src\dao\*.java src\model\*.java src\util\*.java src\ui\*.java

# Run
java -cp "out;lib\*" ui.ClubFundApp
```

## First Time Setup

### 1. Database Configuration

Create the MySQL database and tables:

```sql
CREATE DATABASE club_fund_db;
USE club_fund_db;

CREATE TABLE members (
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
```

### 2. Update Configuration

Edit `src/config.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/club_fund_db
db.user=your_mysql_username
db.password=your_mysql_password
```

### 3. Run the Application

Execute `start.bat` and you're ready to go!

## Using the Application

### 👥 Member Management Tab

**Adding a Member:**
1. Enter member name
2. Enter phone number
3. Enter monthly contribution amount
4. Click "➕ Add Member"

**Updating a Member:**
1. Click on a member row in the table
2. Modify the fields
3. Click "✏️ Update Member"

**Deleting a Member:**
1. Click on a member row in the table
2. Click "🗑️ Delete Member"
3. Confirm deletion

**Searching Members:**
1. Enter name or contribution amount in search fields
2. Click "Search"
3. Leave fields empty and search to show all members

### 💰 Donations Tab

**Recording a Donation:**
1. Enter member ID (from Members tab)
2. Enter donation amount
3. Enter or modify date (DD/MM/YYYY)
4. Click "➕ Add Donation"
   - Months covered will be calculated automatically

**Viewing Individual Report:**
1. Enter member ID in the report section
2. Click "📊 Show Report"
3. View detailed donation history and payment status

**Understanding Status Indicators:**
- ✅ **FULLY PAID**: Member has paid 100% or more
- 🟢 **GOOD STANDING**: Member has paid 75% or more
- 🟡 **PARTIAL PAYMENT**: Member has paid 50-75%
- 🔴 **PAYMENT REQUIRED**: Member has paid less than 50%

### 📊 Reports Tab

**Viewing Reports:**
- Total contributions are displayed at the top
- Individual member contributions shown in the upper panel
- Daily collections shown in the lower panel

**Refreshing Data:**
- Click "🔄 Refresh" to update all reports

## Tips & Tricks

### Keyboard Navigation
- Use **Tab** to move between fields
- Use **Enter** to submit forms (when focused on a button)
- Use **Arrow keys** to navigate table rows

### Date Format
Always use **DD/MM/YYYY** format for dates:
- ✅ Correct: 25/11/2025
- ❌ Wrong: 11/25/2025
- ❌ Wrong: 2025-11-25

### Member ID Reference
- Keep the Members tab open in another window to reference member IDs
- Or note down member IDs before switching to Donations tab

### Best Practices

1. **Regular Backups**: Export your MySQL database regularly
2. **Data Validation**: Always verify member IDs before adding donations
3. **Report Generation**: Generate individual reports monthly for tracking
4. **Search Function**: Use search to quickly find members by name
5. **Log Monitoring**: Check `app.log` if you encounter any issues

## Troubleshooting

### Application Won't Start
- ✅ Check if Java is installed: `java -version`
- ✅ Verify MySQL is running
- ✅ Check database credentials in `config.properties`
- ✅ Review `app.log` for error messages

### Database Connection Failed
- ✅ Ensure MySQL server is running
- ✅ Verify database name exists
- ✅ Check username and password
- ✅ Confirm MySQL is listening on port 3306

### Compilation Errors
- ✅ Ensure all `.jar` files are in the `lib` folder
- ✅ Check Java version (JDK 8 or higher required)
- ✅ Verify all source files are present in `src` folder

### UI Issues
- ✅ If fonts look different, Inter/JetBrains Mono may not be installed
- ✅ Application will fall back to system fonts automatically
- ✅ For best experience, install Inter and JetBrains Mono fonts

### Data Not Showing
- ✅ Click refresh buttons to reload data
- ✅ Check database connection
- ✅ Verify tables have data
- ✅ Review logs for SQL errors

## Keyboard Shortcuts (Future Feature)

Currently, the application uses standard Swing keyboard navigation. Custom shortcuts are planned for version 2.1.

## Performance Tips

- **Large Datasets**: The application handles thousands of records efficiently
- **Search**: Use search function instead of scrolling through large tables
- **Reports**: Generate reports during off-peak hours for large datasets
- **Database**: Ensure MySQL is properly indexed for better performance

## Getting Help

1. **Check Logs**: Review `app.log` for detailed error messages
2. **Documentation**: Read README.md for comprehensive information
3. **UI Guide**: See UI_IMPROVEMENTS.md for design details
4. **Changelog**: Check CHANGELOG.md for version history

## Sample Data

For testing, you can add sample members:

```
Name: John Doe, Phone: 9876543210, Contribution: 500
Name: Jane Smith, Phone: 9876543211, Contribution: 750
Name: Bob Johnson, Phone: 9876543212, Contribution: 1000
```

Then add sample donations:
```
Member ID: 1, Amount: 1500, Date: 01/01/2025
Member ID: 2, Amount: 2250, Date: 15/01/2025
Member ID: 3, Amount: 3000, Date: 01/02/2025
```

## Next Steps

After getting familiar with the basics:
1. Explore the search functionality
2. Generate individual donation reports
3. Review financial reports regularly
4. Set up regular database backups
5. Customize the application for your club's needs

---

**Enjoy using the Club Fund Management System! 💼**

*For detailed information, see README.md*
