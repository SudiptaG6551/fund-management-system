package ui;

import dao.ReportDAO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.Map.Entry; // New import

public class ReportPanel extends JPanel {
    private static final Logger logger = LogManager.getLogger(ReportPanel.class);

    private ReportDAO reportDAO;
    private JLabel totalContributionLabel;
    private JTextArea contributionDetailsArea;
    private JTextArea dailyCollectionArea; // New UI component

    public ReportPanel() {
        reportDAO = new ReportDAO();
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(new Color(250, 250, 250));

        // --- TOP PANEL ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        topPanel.setBackground(new Color(66, 66, 66));
        topPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(50, 50, 50), 1),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        totalContributionLabel = new JLabel("💰 Total Contributions: Fetching...");
        totalContributionLabel.setFont(new Font("Inter", Font.BOLD, 20));
        totalContributionLabel.setForeground(Color.WHITE);
        
        JButton refreshButton = createStyledButton("🔄 Refresh", new Color(76, 175, 80));
        refreshButton.addActionListener(e -> loadReports());
        
        topPanel.add(totalContributionLabel);
        topPanel.add(refreshButton);
        add(topPanel, BorderLayout.NORTH);

        // --- CENTER PANEL (Individual & Daily Details) ---
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setResizeWeight(0.5);
        splitPane.setDividerSize(8);
        splitPane.setBackground(new Color(250, 250, 250));

        // --- Individual Contribution Area ---
        contributionDetailsArea = new JTextArea();
        contributionDetailsArea.setEditable(false);
        contributionDetailsArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        contributionDetailsArea.setBackground(Color.WHITE);
        contributionDetailsArea.setForeground(new Color(33, 37, 41));
        contributionDetailsArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JScrollPane individualScrollPane = new JScrollPane(contributionDetailsArea);
        individualScrollPane.setBackground(Color.WHITE);
        individualScrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(52, 58, 64), 2),
            new EmptyBorder(0, 0, 0, 0)
        ));
        
        // Create header for individual contributions
        JPanel individualHeaderPanel = new JPanel(new BorderLayout());
        individualHeaderPanel.setBackground(new Color(52, 58, 64));
        individualHeaderPanel.setBorder(new EmptyBorder(10, 15, 10, 15));
        JLabel individualTitle = new JLabel("👥 Individual Member Contributions");
        individualTitle.setFont(new Font("Inter", Font.BOLD, 14));
        individualTitle.setForeground(Color.WHITE);
        individualHeaderPanel.add(individualTitle);
        
        JPanel individualPanel = new JPanel(new BorderLayout());
        individualPanel.add(individualHeaderPanel, BorderLayout.NORTH);
        individualPanel.add(individualScrollPane, BorderLayout.CENTER);
        
        // --- Daily Collection Area ---
        dailyCollectionArea = new JTextArea();
        dailyCollectionArea.setEditable(false);
        dailyCollectionArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        dailyCollectionArea.setBackground(Color.WHITE);
        dailyCollectionArea.setForeground(new Color(33, 37, 41));
        dailyCollectionArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JScrollPane dailyScrollPane = new JScrollPane(dailyCollectionArea);
        dailyScrollPane.setBackground(Color.WHITE);
        dailyScrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(52, 58, 64), 2),
            new EmptyBorder(0, 0, 0, 0)
        ));
        
        // Create header for daily collections
        JPanel dailyHeaderPanel = new JPanel(new BorderLayout());
        dailyHeaderPanel.setBackground(new Color(52, 58, 64));
        dailyHeaderPanel.setBorder(new EmptyBorder(10, 15, 10, 15));
        JLabel dailyTitle = new JLabel("📅 Daily Collections");
        dailyTitle.setFont(new Font("Inter", Font.BOLD, 14));
        dailyTitle.setForeground(Color.WHITE);
        dailyHeaderPanel.add(dailyTitle);
        
        JPanel dailyPanel = new JPanel(new BorderLayout());
        dailyPanel.add(dailyHeaderPanel, BorderLayout.NORTH);
        dailyPanel.add(dailyScrollPane, BorderLayout.CENTER);

        splitPane.setTopComponent(individualPanel);
        splitPane.setBottomComponent(dailyPanel);
        
        add(splitPane, BorderLayout.CENTER);

        // --- Load data on panel initialization ---
        loadReports();
    }

    private void loadReports() {
        try {
            // Update Total Contribution and Individual Member Report
            double total = reportDAO.getTotalContribution();
            totalContributionLabel.setText(String.format("💰 Total Contributions: ₹%.2f", total));
            logger.info("Successfully fetched total contributions.");

            Map<String, Double> memberContributions = reportDAO.getMemberContributions();
            StringBuilder sb = new StringBuilder();
            for (Entry<String, Double> entry : memberContributions.entrySet()) {
                sb.append(String.format("%s: ₹%.2f\n", entry.getKey(), entry.getValue()));
            }
            contributionDetailsArea.setText(sb.toString());
            logger.info("Successfully fetched detailed member contributions.");

            // Update Daily Collection Report
            Map<String, Double> dailyCollections = reportDAO.getDailyCollections();
            StringBuilder dailySb = new StringBuilder();
            for (Entry<String, Double> entry : dailyCollections.entrySet()) {
                dailySb.append(String.format("Date: %s, Amount: ₹%.2f\n", entry.getKey(), entry.getValue()));
            }
            dailyCollectionArea.setText(dailySb.toString());
            logger.info("Successfully fetched daily collections.");

        } catch (SQLException ex) {
            logger.error("DB Error loading reports.", ex);
            JOptionPane.showMessageDialog(this, "DB Error: Please check logs for connection details.");
            
            totalContributionLabel.setText("💰 Total Contributions: Error");
            contributionDetailsArea.setText("Error loading detailed reports.");
            dailyCollectionArea.setText("Error loading daily collections.");
        }
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Inter", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(140, 38));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(bgColor.darker(), 0),
            new EmptyBorder(8, 15, 8, 15)
        ));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
}