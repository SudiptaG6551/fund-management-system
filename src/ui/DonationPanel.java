package ui;

import dao.DonationDAO;
import dao.MemberDAO;
import model.Donation;
import model.Member;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javax.swing.BoxLayout;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionListener;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class DonationPanel extends JPanel {
    private static final Logger logger = LogManager.getLogger(DonationPanel.class);

    private JTextField memberIdField, amountField, dateField;
    private JButton addButton, updateButton, deleteButton;
    private JTable donationTable;
    private DefaultTableModel tableModel;
    private DonationDAO donationDAO;
    private MemberDAO memberDAO;

    public DonationPanel() {
        donationDAO = new DonationDAO();
        memberDAO = new MemberDAO();
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(new Color(248, 249, 250));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(248, 249, 250));

        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        Font labelFont = new Font("Inter", Font.BOLD, 13);
        
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel memberIdLabel = new JLabel("Member ID:");
        memberIdLabel.setFont(labelFont);
        inputPanel.add(memberIdLabel, gbc);
        gbc.gridx = 1;
        memberIdField = new JTextField(15);
        styleTextField(memberIdField);
        inputPanel.add(memberIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setFont(labelFont);
        inputPanel.add(amountLabel, gbc);
        gbc.gridx = 1;
        amountField = new JTextField(15);
        styleTextField(amountField);
        inputPanel.add(amountField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel dateLabel = new JLabel("Date (DD/MM/YYYY):");
        dateLabel.setFont(labelFont);
        inputPanel.add(dateLabel, gbc);
        gbc.gridx = 1;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        dateField = new JTextField(sdf.format(new Date()), 15);
        styleTextField(dateField);
        inputPanel.add(dateField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        addButton = createStyledButton("➕ Add Donation", new Color(46, 125, 50));
        updateButton = createStyledButton("✏️ Update", new Color(25, 118, 210));
        deleteButton = createStyledButton("🗑️ Delete", new Color(211, 47, 47));
        
        updateButton.setEnabled(false);
        deleteButton.setEnabled(false);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        mainPanel.add(inputPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createVerticalStrut(10));

        String[] columns = {"ID", "Member ID", "Amount", "Months Covered", "Date"};
        tableModel = new DefaultTableModel(columns, 0);
        donationTable = new JTable(tableModel);
        styleTable(donationTable);
        
        JScrollPane tableScrollPane = new JScrollPane(donationTable);
        tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        mainPanel.add(tableScrollPane);

        add(mainPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> addDonation());
        updateButton.addActionListener(e -> updateDonation());
        deleteButton.addActionListener(e -> deleteDonation());

        donationTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && donationTable.getSelectedRow() != -1) {
                updateButton.setEnabled(true);
                deleteButton.setEnabled(true);
                populateFieldsFromTable();
            } else {
                updateButton.setEnabled(false);
                deleteButton.setEnabled(false);
                clearFields();
            }
        });

        loadDonations();
    }

    private void addDonation() {
        try {
            int memberId = Integer.parseInt(memberIdField.getText());
            double amount = Double.parseDouble(amountField.getText());
            String date = dateField.getText();

            Member member = memberDAO.getMemberById(memberId);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member not found. Please enter a valid Member ID.");
                return;
            }
            double monthsCovered = amount / member.getContribution();

            Donation donation = new Donation(
                0,
                memberId,
                amount,
                monthsCovered,
                date
            );
            
            donationDAO.addDonation(donation);
            JOptionPane.showMessageDialog(this, "✅ Donation added successfully!");
            clearFields();
            loadDonations();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for Amount and Member ID.");
            logger.error("Invalid input for donation.", ex);
        } catch (Exception ex) {
            logger.error("Failed to add donation.", ex);
            JOptionPane.showMessageDialog(this, "Failed to add donation. Please check the logs for details.");
        }
    }

    private void updateDonation() {
        int row = donationTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a donation to update.");
            return;
        }
        try {
            int id = (int) tableModel.getValueAt(row, 0);
            int memberId = Integer.parseInt(memberIdField.getText());
            double amount = Double.parseDouble(amountField.getText());
            String date = dateField.getText();
            
            Member member = memberDAO.getMemberById(memberId);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member not found. Please enter a valid Member ID.");
                return;
            }
            double monthsCovered = amount / member.getContribution();

            Donation donation = new Donation(id, memberId, amount, monthsCovered, date);
            
            donationDAO.updateDonation(donation);
            JOptionPane.showMessageDialog(this, "✅ Donation updated!");
            clearFields();
            loadDonations();
        } catch (Exception ex) {
            logger.error("Failed to update donation.", ex);
            JOptionPane.showMessageDialog(this, "Failed to update donation. Please check the logs for details.");
        }
    }

    private void deleteDonation() {
        int row = donationTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a donation to delete.");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this donation?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            donationDAO.deleteDonation(id);
            JOptionPane.showMessageDialog(this, "🗑 Donation deleted!");
            clearFields();
            loadDonations();
        } catch (Exception ex) {
            logger.error("Failed to delete donation.", ex);
            JOptionPane.showMessageDialog(this, "Failed to delete donation. Please check the logs for details.");
        }
    }

    private void loadDonations() {
        try {
            tableModel.setRowCount(0);
            List<Donation> donations = donationDAO.getAllDonations();
            for (Donation d : donations) {
                tableModel.addRow(new Object[]{
                    d.getId(), d.getMemberId(), d.getAmount(), d.getMonthsCovered(), d.getDate()
                });
            }
        } catch (SQLException ex) {
            logger.error("DB Error loading donations.", ex);
            JOptionPane.showMessageDialog(this, "DB Error: Please check logs for details.");
        }
    }
    
    private void populateFieldsFromTable() {
        int row = donationTable.getSelectedRow();
        if (row != -1) {
            memberIdField.setText(tableModel.getValueAt(row, 1).toString());
            amountField.setText(tableModel.getValueAt(row, 2).toString());
            dateField.setText(tableModel.getValueAt(row, 4).toString());
        }
    }

    private void clearFields() {
        memberIdField.setText("");
        amountField.setText("");
        dateField.setText("");
        updateButton.setEnabled(false);
        deleteButton.setEnabled(false);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Inter", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(160, 38));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(bgColor.darker(), 0),
            new EmptyBorder(8, 15, 8, 15)
        ));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(bgColor.darker());
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Inter", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(206, 212, 218), 1),
            new EmptyBorder(8, 12, 8, 12)
        ));
        field.setBackground(Color.WHITE);
        field.setForeground(new Color(33, 37, 41));
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Inter", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.setShowGrid(true);
        table.setGridColor(new Color(233, 236, 239));
        table.setSelectionBackground(new Color(13, 110, 253));
        table.setSelectionForeground(Color.WHITE);
        table.setBackground(Color.WHITE);
        table.setForeground(new Color(33, 37, 41));
        table.setIntercellSpacing(new Dimension(1, 1));
        
        // Fix table header styling - ensure white text on dark background
        table.getTableHeader().setFont(new Font("Inter", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(52, 58, 64));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setOpaque(true);
        table.getTableHeader().setPreferredSize(new Dimension(0, 40));
        table.getTableHeader().setBorder(BorderFactory.createLineBorder(new Color(52, 58, 64)));
        
        // Force header renderer to use our colors
        table.getTableHeader().setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = new JLabel(value.toString());
                label.setFont(new Font("Inter", Font.BOLD, 13));
                label.setBackground(new Color(52, 58, 64));
                label.setForeground(Color.WHITE);
                label.setOpaque(true);
                label.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 2, 1, new Color(73, 80, 87)),
                    new EmptyBorder(8, 12, 8, 12)
                ));
                label.setHorizontalAlignment(JLabel.LEFT);
                return label;
            }
        });
    }
}