package hostel_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class Rooms extends JFrame {
    private JLabel lblImg, lblRoomTitle, lblRoomDesc, lblPrice, lblRoomCounter;
    private JButton btnBook, btnPrev, btnNext;
    
    private String[] roomImages = {"/Images/BedRoom1.jpg", "/Images/BedRoom2.jpg", 
                                   "/Images/BedRoom3.jpg", "/Images/BedRoom4.jpg"};
    private String[] roomTitles = {"STANDARD ROOM", "DELUXE ROOM", "PREMIUM ROOM", "EXECUTIVE ROOM"};
    private String[] roomDescriptions = {
        "A budget-friendly room with all essential comforts for smart savers",
        "A cozy, upgraded space offering extra comfort without breaking the bank",
        "A premium room with spacious living and enhanced modern amenities",
        "A luxury-style room designed for maximum comfort, privacy, and top-tier facilities"
    };
    private String[] roomPrices = {"Rs.6,000/month", "Rs.8,500/month", "Rs.12,000/month", "Rs.15,000/month"};
    
    private int currentRoomIndex = 0;

    public Rooms() {
        setTitle("Room Gallery – STAYO Hostel");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setShape(new RoundRectangle2D.Double(0, 0, 1200, 700, 20, 20));
        setResizable(false);

        JLayeredPane layered = new JLayeredPane();
        layered.setLayout(new BorderLayout());
        setContentPane(layered);

        JPanel bg = new BackgroundPanel();
        bg.setLayout(new BorderLayout());
        layered.add(bg, BorderLayout.CENTER);

        JPanel overlay = new JPanel(new BorderLayout());
        overlay.setOpaque(false);
        bg.add(overlay, BorderLayout.CENTER);

        JPanel header = new GradientPanel();
        header.setPreferredSize(new Dimension(0, 60));
        header.setLayout(new BorderLayout());

        JButton btnBack = new JButton("← Back");
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBack.setContentAreaFilled(false);
        btnBack.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnBack.setFocusPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(e -> {
            new MainPage().setVisible(true);
            dispose();
        });
        
        btnBack.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btnBack.setForeground(new Color(200, 200, 255));
            }
            public void mouseExited(MouseEvent e) {
                btnBack.setForeground(Color.WHITE);
            }
        });
        
        header.add(btnBack, BorderLayout.WEST);

        JLabel title = new JLabel("ROOM GALLERY", SwingConstants.CENTER);
        title.setForeground(new Color(255, 215, 0));
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.add(title, BorderLayout.CENTER);

        overlay.add(header, BorderLayout.NORTH);

        JPanel centreWrapper = new JPanel(new GridBagLayout());
        centreWrapper.setOpaque(false);
        overlay.add(centreWrapper, BorderLayout.CENTER);

        JPanel card = new GlassPanel();
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        JPanel leftColumn = new JPanel(new GridBagLayout());
        leftColumn.setOpaque(false);
        JPanel rightColumn = new JPanel(new GridBagLayout());
        rightColumn.setOpaque(false);
        
        GridBagConstraints leftGbc = new GridBagConstraints();
        leftGbc.insets = new Insets(5, 0, 5, 5);
        leftGbc.fill = GridBagConstraints.BOTH;
        leftGbc.weightx = 0.6;
        leftGbc.weighty = 1.0;
        
        GridBagConstraints rightGbc = new GridBagConstraints();
        rightGbc.insets = new Insets(5, 5, 5, 0);
        rightGbc.fill = GridBagConstraints.BOTH;
        rightGbc.weightx = 0.4;
        rightGbc.weighty = 1.0;
        
        lblImg = new JLabel();
        lblImg.setHorizontalAlignment(SwingConstants.CENTER);
        lblImg.setVerticalAlignment(SwingConstants.CENTER);
        lblImg.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 80), 2));
        leftGbc.gridx = 0;
        leftGbc.gridy = 0;
        leftGbc.gridwidth = 1;
        leftGbc.gridheight = 1;
        leftColumn.add(lblImg, leftGbc);
        
        // Room Title
        lblRoomTitle = new JLabel("", SwingConstants.CENTER);
        lblRoomTitle.setForeground(new Color(255, 215, 0));
        lblRoomTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        rightGbc.gridx = 0;
        rightGbc.gridy = 0;
        rightGbc.weighty = 0.1;
        rightColumn.add(lblRoomTitle, rightGbc);
        
        lblRoomDesc = new JLabel("", SwingConstants.CENTER);
        lblRoomDesc.setForeground(new Color(220, 220, 220));
        lblRoomDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblRoomDesc.setVerticalAlignment(SwingConstants.TOP);
        rightGbc.gridy = 1;
        rightGbc.weighty = 0.4;
        rightColumn.add(lblRoomDesc, rightGbc);
        
        JPanel featuresPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        featuresPanel.setOpaque(false);
        featuresPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        String[] features = {"Free WiFi", "24/7 Security", "Laundry Service", "Study Area"};
        for (String feature : features) {
            JLabel featureLabel = new JLabel(feature);
            featureLabel.setForeground(new Color(200, 200, 200));
            featureLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            featuresPanel.add(featureLabel);
        }
        
        rightGbc.gridy = 2;
        rightGbc.weighty = 0.3;
        rightColumn.add(featuresPanel, rightGbc);
        
        lblPrice = new JLabel("", SwingConstants.CENTER);
        lblPrice.setForeground(new Color(100, 255, 100));
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblPrice.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 255, 100), 2, true),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        rightGbc.gridy = 3;
        rightGbc.weighty = 0.2;
        rightColumn.add(lblPrice, rightGbc);
        
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        card.add(leftColumn, gbc);
        
        gbc.gridx = 1;
        card.add(rightColumn, gbc);
        
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        navPanel.setOpaque(false);
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        btnPrev = new JButton("← Previous");
        styleButton(btnPrev, false);
        btnPrev.addActionListener(e -> showPreviousRoom());
        navPanel.add(btnPrev);
        
        lblRoomCounter = new JLabel("1 / 4", SwingConstants.CENTER);
        lblRoomCounter.setForeground(Color.WHITE);
        lblRoomCounter.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblRoomCounter.setPreferredSize(new Dimension(100, 40));
        navPanel.add(lblRoomCounter);
        
        btnNext = new JButton("Next →");
        styleButton(btnNext, false);
        btnNext.addActionListener(e -> showNextRoom());
        navPanel.add(btnNext);
        
        btnBook = new JButton("Book This Room");
        styleButton(btnBook, true);
        btnBook.addActionListener(e -> {
            new Booking().setVisible(true);
            dispose();
        });
        navPanel.add(btnBook);
        
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(20, 0, 0, 0);
        card.add(navPanel, gbc);

        centreWrapper.add(card);

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        JLabel msg = new JLabel("© 2025 STAYO Hostel – Premium Student Accommodation", SwingConstants.CENTER);
        msg.setForeground(Color.LIGHT_GRAY);
        footer.add(msg);
        overlay.add(footer, BorderLayout.SOUTH);

        loadRoom(currentRoomIndex);
        setVisible(true);
    }

    private void styleButton(JButton btn, boolean big) {
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", big ? Font.BOLD : Font.PLAIN, big ? 18 : 16)); 
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(BorderFactory.createEmptyBorder(big ? 12 : 8, big ? 30 : 20, big ? 12 : 8, big ? 30 : 20)); 
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                btn.setForeground(new Color(200, 230, 255));
            }
            @Override public void mouseExited(MouseEvent e) {
                btn.setForeground(Color.WHITE);
            }
        });
    }

    private void loadRoom(int index) {
        try {
            ImageIcon originalIcon = new ImageIcon(getClass().getResource(roomImages[index]));
            Image scaledImage = originalIcon.getImage().getScaledInstance(500, 350, Image.SCALE_SMOOTH);
            lblImg.setIcon(new ImageIcon(scaledImage));
            
            lblRoomTitle.setText(roomTitles[index]);
            lblRoomDesc.setText("<html><div style='text-align:center; width:300px'>" + 
                              roomDescriptions[index] + "</div></html>");
            lblPrice.setText(roomPrices[index]);
            
            lblRoomCounter.setText((index + 1) + " / " + roomImages.length);
            
            btnPrev.setEnabled(index > 0);
            btnNext.setEnabled(index < roomImages.length - 1);
            
            btnPrev.setForeground(index > 0 ? Color.WHITE : new Color(150, 150, 150));
            btnNext.setForeground(index < roomImages.length - 1 ? Color.WHITE : new Color(150, 150, 150));
            
        } catch (Exception e) {
            lblImg.setIcon(null);
            lblImg.setText("<html><center>Room Image<br>Not Available</center></html>");
            lblImg.setForeground(Color.WHITE);
            lblImg.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            
            lblRoomTitle.setText(roomTitles[index]);
            lblRoomDesc.setText("<html><div style='text-align:center; width:300px'>" + 
                              roomDescriptions[index] + "</div></html>");
            lblPrice.setText(roomPrices[index]);
            
            lblRoomCounter.setText((index + 1) + " / " + roomImages.length);
        }
    }

    private void showNextRoom() {
        if (currentRoomIndex < roomImages.length - 1) {
            currentRoomIndex++;
            loadRoom(currentRoomIndex);
        }
    }

    private void showPreviousRoom() {
        if (currentRoomIndex > 0) {
            currentRoomIndex--;
            loadRoom(currentRoomIndex);
        }
    }

    private static class BackgroundPanel extends JPanel {
        BackgroundPanel() { setOpaque(true); }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(
                    0, 0,    new Color(44, 62, 80),
                    getWidth(), getHeight(), new Color(52, 73, 94));
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    private static class GradientPanel extends JPanel {
        GradientPanel() { setOpaque(false); }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setPaint(new GradientPaint(0, 0, new Color(0, 0, 0, 80),
                    0, getHeight(), new Color(0, 0, 0, 20)));
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    private static class GlassPanel extends JPanel {
        GlassPanel() { setOpaque(false); }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(255, 255, 255, 30));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(Rooms::new);
    }
}