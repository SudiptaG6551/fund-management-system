package ui;

import dao.DonationDAO;
import dao.MemberDAO;
import model.Donation;
import model.Member;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class IndividualReportPanel extends JPanel {
    private static final Logger logger = LogManager.getLogger(IndividualReportPanel.class);

    private JTextField memberIdField;
    private JButton generateButton, clearButton;
    private JTextArea reportTextArea;
    private DonationDAO donationDAO;
    private MemberDAO memberDAO;
    private JLabel statusLabel;

    public IndividualReportPanel() {
        donationDAO = new DonationDAO();
        memberDAO = new MemberDAO();
        
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(new Color(248, 249, 250));

        // Top panel with input
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(new Color(52, 58, 64));
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(33, 37, 41), 2),
            new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel titleLabel = new JLabel("📊 Individual Member Donation Report");
        titleLabel.setFont(new Font("Inter", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        topPanel.add(titleLabel, BorderLayout.NORTH);

        // Input panel
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        inputPanel.setBackground(new Color(52, 58, 64));

        JLabel memberIdLabel = new JLabel("Enter Member ID:");
        memberIdLabel.setFont(new Font("Inter", Font.BOLD, 14));
        memberIdLabel.setForeground(Color.WHITE);
        inputPanel.add(memberIdLabel);

        memberIdField = new JTextField(15);
        styleTextField(memberIdField);
        inputPanel.add(memberIdField);

        generateButton = createStyledButton("📊 Generate Report", new Color(40, 167, 69));
        inputPanel.add(generateButton);

        clearButton = createStyledButton("🔄 Clear", new Color(108, 117, 125));
        inputPanel.add(clearButton);

        topPanel.add(inputPanel, BorderLayout.CENTER);

        // Status label
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Inter", Font.PLAIN, 13));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        topPanel.add(statusLabel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // Report display area
        JPanel reportPanel = new JPanel(new BorderLayout());
        reportPanel.setBackground(Color.WHITE);
        reportPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(206, 212, 218), 2),
            new EmptyBorder(20, 20, 20, 20)
        ));

        reportTextArea = new JTextArea(25, 80);
        reportTextArea.setEditable(false);
        reportTextArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        reportTextArea.setBackground(Color.WHITE);
        reportTextArea.setForeground(new Color(33, 37, 41));
        reportTextArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        reportTextArea.setLineWrap(false);
        reportTextArea.setText(getWelcomeMessage());

        JScrollPane scrollPane = new JScrollPane(reportTextArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(206, 212, 218), 1));
        scrollPane.setBackground(Color.WHITE);

        reportPanel.add(scrollPane, BorderLayout.CENTER);
        add(reportPanel, BorderLayout.CENTER);

        // Action listeners
        generateButton.addActionListener(e -> generateReport());
        clearButton.addActionListener(e -> clearReport());
        
        // Enter key support
        memberIdField.addActionListener(e -> generateReport());
    }

    private String getWelcomeMessage() {
        return "\n\n\n" +
               "    ╔════════════════════════════════════════════════════════════════════╗\n" +
               "    ║                                                                    ║\n" +
               "    ║          📊 INDIVIDUAL DONATION REPORT GENERATOR                   ║\n" +
               "    ║                                                                    ║\n" +
               "    ╚════════════════════════════════════════════════════════════════════╝\n\n\n" +
               "    Welcome to the Individual Donation Report Dashboard!\n\n" +
               "    This tool generates comprehensive donation reports for individual members.\n\n" +
               "    📋 Report Includes:\n" +
               "       • Member information (Name, Contact, Monthly Contribution)\n" +
               "       • Complete donation history with dates and amounts\n" +
               "       • Months covered calculation for each donation\n" +
               "       • Annual summary (Total Required, Paid, Due)\n" +
               "       • Payment progress percentage\n" +
               "       • Payment status indicator\n\n" +
               "    🎯 How to Use:\n" +
               "       1. Enter the Member ID in the field above\n" +
               "       2. Click 'Generate Report' or press Enter\n" +
               "       3. View the detailed report below\n\n" +
               "    💡 Tip: You can find Member IDs in the Members tab\n\n\n" +
               "    Ready to generate a report? Enter a Member ID above!\n";
    }

    private void generateReport() {
        String memberIdText = memberIdField.getText().trim();
        
        if (memberIdText.isEmpty()) {
            statusLabel.setText("⚠️ Please enter a Member ID");
            statusLabel.setForeground(new Color(255, 193, 7));
            return;
        }

        try {
            int memberId = Integer.parseInt(memberIdText);
            Member member = memberDAO.getMemberById(memberId);
            
            if (member == null) {
                statusLabel.setText("❌ Member not found with ID: " + memberId);
                statusLabel.setForeground(new Color(220, 53, 69));
                reportTextArea.setText("\n\n\n    ❌ ERROR: Member not found!\n\n" +
                    "    The Member ID '" + memberId + "' does not exist in the database.\n\n" +
                    "    Please check the Member ID and try again.\n" +
                    "    You can find valid Member IDs in the Members tab.");
                return;
            }

            List<Donation> history = donationDAO.getDonationsByMemberId(memberId);
            StringBuilder report = new StringBuilder();
            double totalPaid = 0;

            // Header
            report.append("\n");
            report.append("    ╔════════════════════════════════════════════════════════════════════╗\n");
            report.append("    ║              INDIVIDUAL DONATION REPORT                            ║\n");
            report.append("    ╚════════════════════════════════════════════════════════════════════╝\n\n");

            // Member Information
            report.append("    ┌─────────────────────────────────────────────────────────────────┐\n");
            report.append("    │  MEMBER INFORMATION                                             │\n");
            report.append("    └─────────────────────────────────────────────────────────────────┘\n\n");
            report.append(String.format("       👤 Member Name        : %s\n", member.getName()));
            report.append(String.format("       🆔 Member ID          : %d\n", member.getId()));
            report.append(String.format("       📞 Contact            : %s\n", member.getContact()));
            report.append(String.format("       💵 Monthly Required   : ₹%.2f\n", member.getContribution()));
            report.append("\n");

            // Donation History
            report.append("    ┌─────────────────────────────────────────────────────────────────┐\n");
            report.append("    │  DONATION HISTORY                                               │\n");
            report.append("    └─────────────────────────────────────────────────────────────────┘\n\n");

            if (history.isEmpty()) {
                report.append("       No donations recorded yet.\n\n");
            } else {
                report.append("       ┌──────────────┬─────────────────┬──────────────────────┐\n");
                report.append("       │     Date     │     Amount      │   Months Covered     │\n");
                report.append("       ├──────────────┼─────────────────┼──────────────────────┤\n");

                for (Donation d : history) {
                    totalPaid += d.getAmount();
                    report.append(String.format("       │  %-11s │  ₹%-13.2f │  %.2f months        │\n",
                        d.getDate(),
                        d.getAmount(),
                        d.getMonthsCovered()));
                }
                report.append("       └──────────────┴─────────────────┴──────────────────────┘\n\n");
            }

            // Annual Summary
            double yearlyRequired = 12 * member.getContribution();
            double totalDue = yearlyRequired - totalPaid;
            double percentagePaid = (totalPaid / yearlyRequired) * 100;

            report.append("    ┌─────────────────────────────────────────────────────────────────┐\n");
            report.append("    │  ANNUAL SUMMARY (12-Month Period)                              │\n");
            report.append("    └─────────────────────────────────────────────────────────────────┘\n\n");
            report.append(String.format("       Total Required        : ₹%.2f\n", yearlyRequired));
            report.append(String.format("       Total Paid            : ₹%.2f\n", totalPaid));
            report.append(String.format("       Balance Due           : ₹%.2f\n", totalDue));
            report.append(String.format("       Payment Progress      : %.1f%%\n\n", percentagePaid));

            // Status Indicator
            report.append("       Payment Status        : ");
            if (totalDue <= 0) {
                report.append("✅ FULLY PAID\n");
                statusLabel.setText("✅ Report Generated - Member is FULLY PAID");
                statusLabel.setForeground(new Color(40, 167, 69));
            } else if (percentagePaid >= 75) {
                report.append("🟢 GOOD STANDING\n");
                statusLabel.setText("✅ Report Generated - Member in GOOD STANDING");
                statusLabel.setForeground(new Color(40, 167, 69));
            } else if (percentagePaid >= 50) {
                report.append("🟡 PARTIAL PAYMENT\n");
                statusLabel.setText("⚠️ Report Generated - PARTIAL PAYMENT");
                statusLabel.setForeground(new Color(255, 193, 7));
            } else {
                report.append("🔴 PAYMENT REQUIRED\n");
                statusLabel.setText("⚠️ Report Generated - PAYMENT REQUIRED");
                statusLabel.setForeground(new Color(255, 193, 7));
            }

            report.append("\n");
            report.append("    ────────────────────────────────────────────────────────────────────\n");
            report.append("    Generated on: " + new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date()) + "\n");
            report.append("    ────────────────────────────────────────────────────────────────────\n");

            reportTextArea.setText(report.toString());
            reportTextArea.setCaretPosition(0);
            logger.info("Generated individual report for member ID: " + memberId);

        } catch (NumberFormatException ex) {
            statusLabel.setText("⚠️ Invalid Member ID format");
            statusLabel.setForeground(new Color(220, 53, 69));
            reportTextArea.setText("\n\n\n    ⚠️ ERROR: Invalid Member ID!\n\n" +
                "    Please enter a valid numeric Member ID.\n\n" +
                "    Example: 1, 2, 3, etc.");
            logger.error("Invalid member ID entered.", ex);
        } catch (SQLException ex) {
            statusLabel.setText("❌ Database error occurred");
            statusLabel.setForeground(new Color(220, 53, 69));
            reportTextArea.setText("\n\n\n    ❌ DATABASE ERROR!\n\n" +
                "    Could not retrieve data from the database.\n\n" +
                "    Please check the logs for more details.");
            logger.error("DB Error generating report.", ex);
        }
    }

    private void clearReport() {
        memberIdField.setText("");
        reportTextArea.setText(getWelcomeMessage());
        statusLabel.setText(" ");
        memberIdField.requestFocus();
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Inter", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(170, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(bgColor.darker(), 0),
            new EmptyBorder(10, 20, 10, 20)
        ));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(bgColor.brighter());
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Inter", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(206, 212, 218), 2),
            new EmptyBorder(10, 15, 10, 15)
        ));
        field.setBackground(Color.WHITE);
        field.setForeground(new Color(33, 37, 41));
    }
}
