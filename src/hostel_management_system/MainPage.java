package hostel_management_system;

import java.awt.image.BufferedImage;
import java.awt.AlphaComposite;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class MainPage extends JFrame {

    public MainPage() {
        setTitle("STAYO – Hostel Management");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setUndecorated(true);
        setShape(new RoundRectangle2D.Double(0, 0, 1200, 700, 20, 20));

        JPanel bg = new BackgroundPanel();
        bg.setLayout(null);
        setContentPane(bg);

        JPanel topBar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 255, 255, 30));
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                g2d.setColor(new Color(255, 255, 255, 80));
                g2d.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
            }
        };
        topBar.setBounds(0, 0, 1200, 80);
        topBar.setLayout(null);
        topBar.setOpaque(false);
        bg.add(topBar);

        JLabel logo = createImageLabel("/Images/LOGO.jpg", 60, 60);
        logo.setBounds(40, 10, 60, 60);
        topBar.add(logo);
       
        JLabel companyName = new JLabel("STAYO HOSTEL");
        companyName.setBounds(110, 15, 200, 30);
        companyName.setForeground(Color.WHITE);
        companyName.setFont(new Font("Segoe UI", Font.BOLD, 20));
        topBar.add(companyName);

        JLabel tagline = new JLabel("Premium Student Living");
        tagline.setBounds(110, 45, 200, 20);
        tagline.setForeground(new Color(200, 200, 200));
        tagline.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        topBar.add(tagline);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(800, 15, 350, 50);
        buttonPanel.setLayout(new GridLayout(1, 3, 15, 0));
        buttonPanel.setOpaque(false);
        topBar.add(buttonPanel);

        buttonPanel.add(createModernButton("LOGIN", null, e -> {
            new SignIn().setVisible(true);
            dispose();
        }));

        buttonPanel.add(createModernButton("BOOK", null, e -> {
            new Rooms().setVisible(true);
            dispose();
        }));

        buttonPanel.add(createModernButton("X", null, e -> {
            int result = JOptionPane.showConfirmDialog(null, 
                "Are you sure you want to exit?", "Confirm Exit", 
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (result == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }));

        JPanel contentPanel = new JPanel();
        contentPanel.setBounds(100, 120, 1000, 550);
        contentPanel.setLayout(new GridLayout(1, 2, 40, 0));
        contentPanel.setOpaque(false);
        bg.add(contentPanel);

        JPanel leftPanel = createGlassPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        contentPanel.add(leftPanel);

        JLabel welcomeTitle = new JLabel("WELCOME TO");
        welcomeTitle.setForeground(Color.WHITE);
        welcomeTitle.setFont(new Font("Segoe UI", Font.BOLD, 36));
        welcomeTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(Box.createVerticalStrut(40));
        leftPanel.add(welcomeTitle);

        JLabel stayoTitle = new JLabel("STAYO HOSTEL");
        stayoTitle.setForeground(new Color(255, 215, 0));
        stayoTitle.setFont(new Font("Segoe UI", Font.BOLD, 48));
        stayoTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(stayoTitle);

        JLabel bookToday = new JLabel("BOOK WITH US ... BOOK TODAY");
        bookToday.setForeground(new Color(200, 200, 255));
        bookToday.setFont(new Font("Segoe UI", Font.BOLD, 18));
        bookToday.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(bookToday);

        leftPanel.add(Box.createVerticalStrut(40));

        String[] features = {
            "Premium Accommodation",
            "Modern Study Areas", 
            "Quality Cafeteria",
            "24/7 Security",
            "Easy Transportation",
            "High-Speed WiFi"
        };

        for (String feature : features) {
            JLabel featureLabel = new JLabel(feature);
            featureLabel.setForeground(Color.WHITE);
            featureLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
            featureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            leftPanel.add(featureLabel);
            leftPanel.add(Box.createVerticalStrut(8));
        }

        JPanel rightPanel = createGlassPanel();
        rightPanel.setLayout(new BorderLayout(0, 20));
        contentPanel.add(rightPanel);

        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new BorderLayout(10, 10));
        messagePanel.setOpaque(false);
        rightPanel.add(messagePanel, BorderLayout.CENTER);

        JLabel messageTitle = new JLabel("MESSAGE FROM The Team", SwingConstants.CENTER);
        messageTitle.setForeground(new Color(255, 215, 0));
        messageTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        messagePanel.add(messageTitle, BorderLayout.NORTH);

        JTextArea message = new JTextArea();
        message.setText("At STAYO you don’t just get a room — you join a community designed for success.\n\n"
              + "Modern rooms, 24×7 study lounges, high-speed Wi-Fi and daily events make sure\n\n"
              + "academics, comfort and friendships thrive together.\n\n"
              + "Welcome home!");;
        message.setForeground(Color.WHITE);
        message.setFont(new Font("Segoe UI", Font.PLAIN, 19));
        message.setBackground(new Color(0, 0, 0, 0));
        message.setLineWrap(true);
        message.setWrapStyleWord(true);
        message.setEditable(false);
        message.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        messagePanel.add(new JScrollPane(message), BorderLayout.CENTER);
        JScrollPane msgScroll = new JScrollPane(message);
        msgScroll.setOpaque(false);          
        msgScroll.getViewport().setOpaque(false);   
        messagePanel.add(msgScroll, BorderLayout.CENTER);

        JLabel signature = new JLabel("- The Team   ", SwingConstants.RIGHT);
        signature.setForeground(new Color(200, 200, 200));
        signature.setFont(new Font("Segoe UI", Font.ITALIC, 20));
        messagePanel.add(signature, BorderLayout.SOUTH);

        JPanel contactPanel = new JPanel();
        contactPanel.setLayout(new GridLayout(2, 1, 10, 10));
        contactPanel.setOpaque(false);
        rightPanel.add(contactPanel, BorderLayout.SOUTH);

        JLabel address = new JLabel("Block-15, Gulshan-e-Johar, Main University Road, Karachi", SwingConstants.CENTER);
        address.setForeground(Color.WHITE);
        address.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel phone = new JLabel("Call us: (02) 194538448", SwingConstants.CENTER);
        phone.setForeground(Color.WHITE);
        phone.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        contactPanel.add(address);
        contactPanel.add(phone);

        JPanel footer = new JPanel();
        footer.setBounds(0, 730, 1200, 70);
        footer.setBackground(new Color(0, 0, 0, 180));
        footer.setLayout(new BorderLayout());
        bg.add(footer);

        JLabel copyright = new JLabel("Copyright © 2025 STAYO Hostel Inc. All rights reserved.", SwingConstants.CENTER);
        copyright.setForeground(Color.WHITE);
        copyright.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        footer.add(copyright, BorderLayout.CENTER);

        JLabel quote = new JLabel("\"Where Comfort Meets Excellence\"", SwingConstants.CENTER);
        quote.setForeground(new Color(200, 200, 200));
        quote.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        footer.add(quote, BorderLayout.SOUTH);
    }

    private JLabel createTransparentLogoLabel(String path, int width, int height) {
        try {
            ImageIcon originalIcon = new ImageIcon(getClass().getResource(path));
            Image image = originalIcon.getImage();
        
            BufferedImage transparentImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = transparentImage.createGraphics();
        
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        
            g2d.setComposite(AlphaComposite.Clear);
            g2d.fillRect(0, 0, width, height);
        
            g2d.setComposite(AlphaComposite.SrcOver);
            g2d.drawImage(image, 0, 0, width, height, null);
            g2d.dispose();
        
            return new JLabel(new ImageIcon(transparentImage));
        } catch (Exception e) {
            System.out.println(" Logo image not found: " + path);
            JLabel placeholder = new JLabel("LOGO");
            placeholder.setForeground(Color.WHITE);
            placeholder.setFont(new Font("Segoe UI", Font.BOLD, 16));
            placeholder.setHorizontalAlignment(SwingConstants.CENTER);
            return placeholder;
        }
    }

    private JLabel createImageLabel(String path, int width, int height) {
        try {
            ImageIcon originalIcon = new ImageIcon(getClass().getResource(path));
            Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new JLabel(new ImageIcon(scaledImage));
        } catch (Exception e) {
            System.out.println(" Image not found: " + path);
            JLabel placeholder = new JLabel("IMG");
            placeholder.setOpaque(true);
            placeholder.setBackground(Color.LIGHT_GRAY);
            placeholder.setForeground(Color.DARK_GRAY);
            placeholder.setHorizontalAlignment(SwingConstants.CENTER);
            placeholder.setPreferredSize(new Dimension(width, height));
            return placeholder;
        }
    }

    private JButton createModernButton(String text, String iconPath, ActionListener action) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2d.setColor(new Color(255, 255, 255, 60));
                } else if (getModel().isRollover()) {
                    g2d.setColor(new Color(255, 255, 255, 40));
                } else {
                    g2d.setColor(new Color(255, 255, 255, 20));
                }
                
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2d.setColor(new Color(255, 255, 255, 80));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
                
                super.paintComponent(g);
            }
        };

        if (iconPath != null) {
            try {
                ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
                Image scaledIcon = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
                button.setIcon(new ImageIcon(scaledIcon));
            } catch (Exception e) {
            }
        }

        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(action);
        
        return button;
    }

    private JPanel createGlassPanel() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(new Color(255, 255, 255, 30));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                g2d.setColor(new Color(255, 255, 255, 60));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);
            }
        };
    }

    private static class BackgroundPanel extends JPanel {
        private Image bg;
        
        public BackgroundPanel() {
            try {
                bg = new ImageIcon(getClass().getResource("/Images/background.jpg")).getImage();
            } catch (Exception e) {
                System.out.println(" Background image not found, using gradient fallback");
                bg = null;
            }
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            
            if (bg != null) {
                g2d.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            } else {
                GradientPaint gradient = new GradientPaint(0, 0, new Color(44, 62, 80), 
                                                          getWidth(), getHeight(), new Color(52, 73, 94));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
            
            g2d.setColor(new Color(0, 0, 0, 120));
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public static void main(String[] args) {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        java.awt.EventQueue.invokeLater(() -> {
            new MainPage().setVisible(true);
        });
    }
}