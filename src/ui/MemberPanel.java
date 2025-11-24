package ui;

import model.Member;
import dao.MemberDAO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javax.swing.BoxLayout; // New import for the layout

public class MemberPanel extends JPanel {
    private static final Logger logger = LogManager.getLogger(MemberPanel.class);

    private JTextField nameField, phoneField, contributionField;
    private JButton addButton, updateButton, deleteButton;
    private JTable memberTable;
    private DefaultTableModel tableModel;
    private MemberDAO memberDAO;

    // --- NEW: Search fields and button ---
    private JTextField searchNameField;
    private JTextField searchContributionField;
    private JButton searchButton;

    public MemberPanel() {
        memberDAO = new MemberDAO();
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        // --- TOP PANEL: Initialize input fields and buttons ---
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(15, 15, 15, 15)
        ));

        // Input Fields and Buttons for Add/Update
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Inter", Font.BOLD, 13);
        
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(labelFont);
        inputPanel.add(nameLabel, gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        styleTextField(nameField);
        inputPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(labelFont);
        inputPanel.add(phoneLabel, gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        styleTextField(phoneField);
        inputPanel.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel contributionLabel = new JLabel("Monthly Contribution:");
        contributionLabel.setFont(labelFont);
        inputPanel.add(contributionLabel, gbc);
        gbc.gridx = 1;
        contributionField = new JTextField(20);
        styleTextField(contributionField);
        inputPanel.add(contributionField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        addButton = createStyledButton("➕ Add Member", new Color(46, 125, 50));
        updateButton = createStyledButton("✏️ Update Member", new Color(25, 118, 210));
        deleteButton = createStyledButton("🗑️ Delete Member", new Color(211, 47, 47));
        JButton clearButton = createStyledButton("🔄 Clear", new Color(108, 117, 125));
        
        updateButton.setEnabled(false);
        deleteButton.setEnabled(false);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        // --- Search panel setup ---
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        searchPanel.setBackground(new Color(245, 245, 245));
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel searchLabel = new JLabel("🔍 Search:");
        searchLabel.setFont(new Font("Inter", Font.BOLD, 13));
        searchPanel.add(searchLabel);
        
        searchNameField = new JTextField(15);
        styleTextField(searchNameField);
        searchContributionField = new JTextField(10);
        styleTextField(searchContributionField);
        searchButton = createStyledButton("Search", new Color(66, 66, 66));
        
        searchPanel.add(new JLabel("Name:"));
        searchPanel.add(searchNameField);
        searchPanel.add(new JLabel("Contribution:"));
        searchPanel.add(searchContributionField);
        searchPanel.add(searchButton);

        // Add both input and search panels to the top panel
        topPanel.add(inputPanel);
        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(buttonPanel);
        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(searchPanel);

        add(topPanel, BorderLayout.NORTH);

        // --- TABLE ---
        String[] cols = {"ID", "Name", "Phone", "Contribution"};
        tableModel = new DefaultTableModel(cols, 0);
        memberTable = new JTable(tableModel);
        styleTable(memberTable);

        JScrollPane scrollPane = new JScrollPane(memberTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        add(scrollPane, BorderLayout.CENTER);

        // --- ADD ACTION LISTENERS ---
        addButton.addActionListener(e -> addMember());
        updateButton.addActionListener(e -> updateMember());
        deleteButton.addActionListener(e -> deleteMember());
        clearButton.addActionListener(e -> {
            clearFields();
            memberTable.clearSelection();
        });
        
        // --- NEW: Add action listener for the search button ---
        searchButton.addActionListener(e -> searchMembers());

        memberTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = memberTable.getSelectedRow();
                if (selectedRow != -1) {
                    updateButton.setEnabled(true);
                    deleteButton.setEnabled(true);
                    populateFieldsFromTable();
                } else {
                    updateButton.setEnabled(false);
                    deleteButton.setEnabled(false);
                }
            }
        });

        // --- LOAD DATA ---
        loadMembers();
    }

    // --- NEW: searchMembers method ---
    private void searchMembers() {
        String name = searchNameField.getText();
        String contributionText = searchContributionField.getText();

        try {
            double contribution = contributionText.isEmpty() ? -1 : Double.parseDouble(contributionText);
            
            tableModel.setRowCount(0);
            List<Member> members = memberDAO.searchMembers(name, contribution);
            
            for (Member m : members) {
                tableModel.addRow(new Object[]{m.getId(), m.getName(), m.getContact(), m.getContribution()});
            }
            logger.info("Successfully searched members.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for contribution.");
            logger.error("Invalid contribution amount entered.", ex);
        } catch (SQLException ex) {
            logger.error("DB Error during member search.", ex);
            JOptionPane.showMessageDialog(this, "DB Error: Please check logs.");
        }
    }

    private void addMember() {
        try {
            Member member = new Member(
                    nameField.getText(),
                    phoneField.getText(),
                    Double.parseDouble(contributionField.getText())
            );
            memberDAO.addMember(member);
            JOptionPane.showMessageDialog(this, "✅ Member added!");
            clearFields();
            loadMembers();
        } catch (Exception ex) {
            logger.error("Failed to add member.", ex);
            JOptionPane.showMessageDialog(this, "Failed to add member. Please check the logs for details.");
        }
    }

    private void updateMember() {
        int row = memberTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member to update.");
            return;
        }
        try {
            int id = (int) tableModel.getValueAt(row, 0);
            Member member = new Member(
                    id,
                    nameField.getText(),
                    phoneField.getText(),
                    Double.parseDouble(contributionField.getText())
            );
            memberDAO.updateMember(member);
            JOptionPane.showMessageDialog(this, "✅ Member updated!");
            clearFields();
            loadMembers();
        } catch (Exception ex) {
            logger.error("Failed to update member.", ex);
            JOptionPane.showMessageDialog(this, "Failed to update member. Please check the logs for details.");
        }
    }

    private void deleteMember() {
        int row = memberTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member to delete.");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this member?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            memberDAO.deleteMember(id);
            JOptionPane.showMessageDialog(this, "🗑 Member deleted!");
            clearFields();
            loadMembers();
        } catch (Exception ex) {
            logger.error("Failed to delete member.", ex);
            JOptionPane.showMessageDialog(this, "Failed to delete member. Please check the logs for details.");
        }
    }

    private void loadMembers() {
        try {
            tableModel.setRowCount(0);
            List<Member> members = memberDAO.getAllMembers();
            for (Member m : members) {
                tableModel.addRow(new Object[]{m.getId(), m.getName(), m.getContact(), m.getContribution()});
            }
        } catch (SQLException ex) {
            logger.error("DB Error loading members.", ex);
            JOptionPane.showMessageDialog(this, "DB Error: Please check logs for connection details.");
        }
    }

    private void populateFieldsFromTable() {
        int row = memberTable.getSelectedRow();
        if (row != -1) {
            nameField.setText(tableModel.getValueAt(row, 1).toString());
            phoneField.setText(tableModel.getValueAt(row, 2).toString());
            contributionField.setText(tableModel.getValueAt(row, 3).toString());
        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        contributionField.setText("");
        memberTable.clearSelection();
        updateButton.setEnabled(false);
        deleteButton.setEnabled(false);
        nameField.requestFocus();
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
        
        // Add rounded corners effect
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