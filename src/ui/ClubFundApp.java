package ui;
import javax.swing.*;
import java.awt.*;

public class ClubFundApp extends JFrame {

    public ClubFundApp() {
        setTitle("💼 Club Fund Management System");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set modern look and feel with enhanced UI
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Modern UI customizations
            UIManager.put("Button.arc", 10);
            UIManager.put("Component.arc", 8);
            UIManager.put("TextComponent.arc", 8);
            UIManager.put("ScrollBar.width", 12);
            UIManager.put("TabbedPane.tabHeight", 40);
            UIManager.put("TabbedPane.contentBorderInsets", new Insets(12, 12, 12, 12));
            UIManager.put("TabbedPane.tabInsets", new Insets(10, 20, 10, 20));
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Set app icon color scheme
        getContentPane().setBackground(new Color(245, 247, 250));
        
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Inter", Font.BOLD, 14));
        tabbedPane.setBackground(new Color(245, 247, 250));
        tabbedPane.setForeground(new Color(33, 37, 41));

        // Create and add the panels to the tabbed pane
        tabbedPane.addTab("👥 Members", createTabIcon("👥"), new MemberPanel());
        tabbedPane.addTab("💰 Donations", createTabIcon("💰"), new DonationPanel());
        tabbedPane.addTab("📊 Reports", createTabIcon("📊"), new ReportPanel());
        tabbedPane.addTab("📋 Individual Report", createTabIcon("📋"), new IndividualReportPanel());

        add(tabbedPane);
        setVisible(true);
    }
    
    private Icon createTabIcon(String emoji) {
        return new Icon() {
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
                g2.drawString(emoji, x, y + 15);
            }
            public int getIconWidth() { return 24; }
            public int getIconHeight() { return 24; }
        };
    }

    public static void main(String[] args) {
        // Enable anti-aliasing for text
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        
        SwingUtilities.invokeLater(ClubFundApp::new);
    }
}