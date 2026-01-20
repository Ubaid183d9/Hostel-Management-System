package hostel_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class Bills extends JFrame {

    public final JTextField Txt_ID   = new JTextField();
    public final JTextField Txt_Name = new JTextField();
    public final JTextField Txt_Bill = new JTextField();
    public final JTextField Txt_RoomNumbers = new JTextField();
    public final JTextField Txt_ExtraBeds   = new JTextField();
    public final JTextField Txt_Mess        = new JTextField();
    public final JTextField Txt_Duration    = new JTextField();

    private final JComboBox<String> cmbMethod = new JComboBox<>(
            new String[]{"CASH", "EASY PAISA", "JAZZ CASH", "CREDIT CARD", "BANK TRANSFER"});
    private final JTextArea txtBillDetails = new JTextArea();

    private final ConnectionToDB db = new ConnectionToDB();

    public Bills() {
        setTitle("Payment Portal – STAYO Hostel");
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
            new SignIn().setVisible(true);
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

        JLabel title = new JLabel("PAYMENT PORTAL", SwingConstants.CENTER);
        title.setForeground(new Color(255, 215, 0));
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.add(title, BorderLayout.CENTER);

        overlay.add(header, BorderLayout.NORTH);

        JPanel centreWrapper = new JPanel(new GridBagLayout());
        centreWrapper.setOpaque(false);
        overlay.add(centreWrapper, BorderLayout.CENTER);

        JPanel card = new GlassPanel();
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(15, 50, 15, 50));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        JLabel icon = createImageLabel("/Images/fees.png", 100, 100);
        icon.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        card.add(icon, gbc);
        
        JPanel leftColumn = new JPanel(new GridBagLayout());
        leftColumn.setOpaque(false);
        JPanel rightColumn = new JPanel(new GridBagLayout());
        rightColumn.setOpaque(false);
        
        GridBagConstraints leftGbc = new GridBagConstraints();
        leftGbc.insets = new Insets(5, 0, 5, 5);
        leftGbc.fill = GridBagConstraints.HORIZONTAL;
        leftGbc.weightx = 1.0;
        
        GridBagConstraints rightGbc = new GridBagConstraints();
        rightGbc.insets = new Insets(5, 5, 5, 0);
        rightGbc.fill = GridBagConstraints.HORIZONTAL;
        rightGbc.weightx = 1.0;
        
        int row = 0;
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Bill ID"), leftGbc);
        styleField(Txt_ID);
        Txt_ID.setEditable(false);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_ID, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Student Name"), leftGbc);
        styleField(Txt_Name);
        Txt_Name.setEditable(false);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Name, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Room Numbers"), leftGbc);
        styleField(Txt_RoomNumbers);
        Txt_RoomNumbers.setEditable(false);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_RoomNumbers, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Duration (Months)"), leftGbc);
        styleField(Txt_Duration);
        Txt_Duration.setEditable(false);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Duration, leftGbc);
        
        row = 0;
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Extra Beds"), rightGbc);
        styleField(Txt_ExtraBeds);
        Txt_ExtraBeds.setEditable(false);
        rightGbc.gridy = row++;
        rightColumn.add(Txt_ExtraBeds, rightGbc);
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Mess Service"), rightGbc);
        styleField(Txt_Mess);
        Txt_Mess.setEditable(false);
        rightGbc.gridy = row++;
        rightColumn.add(Txt_Mess, rightGbc);
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Total Amount"), rightGbc);
        Txt_Bill.setFont(new Font("Segoe UI", Font.BOLD, 15));
        styleField(Txt_Bill);
        Txt_Bill.setEditable(false);
        rightGbc.gridy = row++;
        rightColumn.add(Txt_Bill, rightGbc);
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Payment Method"), rightGbc);
        styleCombo(cmbMethod);
        rightGbc.gridy = row++;
        rightColumn.add(cmbMethod, rightGbc);
        
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0.5;
        gbc.fill = GridBagConstraints.BOTH;
        card.add(leftColumn, gbc);
        
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.5;
        card.add(rightColumn, gbc);
        
        JPanel btnPanel = new JPanel(new GridLayout(1, 1, 25, 0));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 150, 0, 150));
        
        JButton btnPay = new JButton("Pay Now");
        styleButton(btnPay, true);
        btnPay.addActionListener(e -> processPayment());
        btnPanel.add(btnPay);
        
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 0, 0);
        card.add(btnPanel, gbc);

        centreWrapper.add(card);

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        JLabel msg = new JLabel("© 2025 STAYO Hostel – Secure Payment Portal", SwingConstants.CENTER);
        msg.setForeground(Color.LIGHT_GRAY);
        footer.add(msg);
        overlay.add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel lb = new JLabel(text);
        lb.setForeground(new Color(220, 220, 220));
        lb.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lb.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 10));
        return lb;
    }

    private void styleField(JComponent field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setForeground(Color.BLACK);
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        if (field instanceof JTextField jtf)
            jtf.setCaretColor(Color.BLACK);
        field.setMinimumSize(new Dimension(250, 36));
        field.setMaximumSize(new Dimension(250, 36));
        field.setPreferredSize(new Dimension(250, 36));
    }

    private void styleCombo(JComboBox<?> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setForeground(Color.BLACK);
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 80), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                c.setForeground(isSelected ? Color.WHITE : Color.BLACK);
                c.setBackground(isSelected ? new Color(80, 140, 190, 200) : Color.WHITE);
                return c;
            }
        });
    }

    private void styleButton(JButton btn, boolean big) {
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", big ? Font.BOLD : Font.PLAIN, big ? 20 : 18)); 
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30)); 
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

    public void loadBookingDetails(String billID) {
        if (billID == null || billID.isEmpty()) {
            return;
        }
        
        Txt_ID.setText(billID);
        
        try (Connection con = db.EstablishConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT r.*, rt.TypeName, rt.Price FROM Room_tbl r " +
                     "LEFT JOIN RoomType_tbl rt ON r.RoomTypeID = rt.TypeID " +
                     "WHERE r.ID = ?")) {
            ps.setString(1, billID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Txt_Name.setText(rs.getString("AlloteeName"));
                Txt_RoomNumbers.setText(rs.getString("RoomNumber"));
                
                int durationMonths = 1;
                try {
                    durationMonths = rs.getInt("DurationMonths");
                    if (durationMonths < 1) durationMonths = 1;
                } catch (SQLException e) {
                    durationMonths = 1;
                }
                Txt_Duration.setText(durationMonths + " months");
                
                String roomType = rs.getString("TypeName");
                double roomPrice = rs.getDouble("Price");
                int roomCount = rs.getString("RoomNumber").split(",").length;
                int extraBeds = rs.getInt("ExtraBeds");
                Txt_ExtraBeds.setText(extraBeds + " beds (Rs." + (extraBeds * 1000) + ")");
                
                double monthlyAmount = 0;
                try {
                    monthlyAmount = rs.getDouble("MonthlyAmount");
                } catch (SQLException e) {
                    double roomTotal = roomPrice * roomCount;
                    double extraBedsTotal = extraBeds * 1000;
                    double totalAmount = rs.getDouble("TotalAmount");
                    monthlyAmount = totalAmount / durationMonths;
                }
                
                double messCharge = 0;
                try {
                    double totalAmount = rs.getDouble("TotalAmount");
                    double roomTotal = roomPrice * roomCount;
                    double extraBedsTotal = extraBeds * 1000;
                    messCharge = monthlyAmount - roomTotal - extraBedsTotal;
                } catch (Exception e) {
                    messCharge = 0;
                }
                
                Txt_Mess.setText(messCharge > 0 ? "Yes (Rs." + (int) messCharge + ")" : "No");
                Txt_Bill.setText("Rs." + (int) rs.getDouble("TotalAmount"));
                
                generateBillDetails(rs, roomType, roomPrice, roomCount, extraBeds, messCharge, 
                                  monthlyAmount, durationMonths, rs.getDouble("TotalAmount"));
            } else {
                JOptionPane.showMessageDialog(this, "No booking found with ID: " + billID, "Not Found", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading details: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generateBillDetails(ResultSet rs, String roomType, double roomPrice,
                                     int roomCount, int extraBeds, double messCharge,
                                     double monthlyAmount, int durationMonths, double totalAmount) throws SQLException {
        StringBuilder bill = new StringBuilder();
        bill.append("═══════════════════════════════════════════════════════════\n");
        bill.append("               STAYO HOSTEL - BILL RECEIPT               \n");
        bill.append("═══════════════════════════════════════════════════════════\n");
        bill.append(String.format(" Bill ID      : %s\n", rs.getInt("ID")));
        bill.append(String.format(" Student      : %s\n", rs.getString("AlloteeName")));
        bill.append(String.format(" Contact      : %s\n", rs.getString("Contact")));
        bill.append(String.format(" Date         : %s\n", rs.getDate("BookingDate")));
        bill.append(String.format(" Duration     : %d months\n", durationMonths));
        bill.append("───────────────────────────────────────────────────────────\n");
        bill.append("               B R E A K D O W N                         \n");
        bill.append("───────────────────────────────────────────────────────────\n");
        bill.append(String.format(" Room Type    : %s\n", roomType));
        bill.append(String.format(" Rooms        : %s (%d rooms)\n", rs.getString("RoomNumber"), roomCount));
        bill.append(String.format(" Room Price   : ₹%.0f × %d\n", roomPrice, roomCount));
        double roomTotal = roomPrice * roomCount;
        bill.append(String.format(" Room Total   : ₹%.0f\n", roomTotal));
        if (extraBeds > 0) {
            bill.append(String.format(" Extra Beds   : ₹1000 × %d\n", extraBeds));
            bill.append(String.format(" Beds Total   : ₹%d\n", extraBeds * 1000));
        }
        if (messCharge > 0) bill.append(String.format(" Mess Service : ₹%.0f\n", messCharge));
        bill.append("───────────────────────────────────────────────────────────\n");
        bill.append(String.format(" MONTHLY TOTAL: ₹%.0f\n", monthlyAmount));
        bill.append(String.format(" DURATION     : %d months\n", durationMonths));
        bill.append("───────────────────────────────────────────────────────────\n");
        bill.append(String.format(" GRAND TOTAL  : ₹%.0f\n", totalAmount));
        bill.append("═══════════════════════════════════════════════════════════\n");
        String status = rs.getString("PaymentStatus");
        bill.append(" Status: ").append("Paid".equalsIgnoreCase(status) ? "PAID ✓" : "PENDING").append("\n");
        bill.append("═══════════════════════════════════════════════════════════\n");
        txtBillDetails.setText(bill.toString());
    }

    private void processPayment() {
        String billID = Txt_ID.getText().trim();
        if (billID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No bill details available", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try (Connection con = db.EstablishConnection();
             PreparedStatement chk = con.prepareStatement(
                     "SELECT Status FROM Room_tbl WHERE ID=?")) {
            chk.setString(1, billID);
            ResultSet rs = chk.executeQuery();
            if (rs.next()) {
                String st = rs.getString("Status");
                if (!"Active".equals(st)) {
                    JOptionPane.showMessageDialog(this,
                            "This booking is no longer active. Payment disabled.");
                    return;
                }
            }
        } catch (Exception ex) {
        }
        
        String method = (String) cmbMethod.getSelectedItem();
        String amount = Txt_Bill.getText();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Confirm payment of " + amount + " via " + method + "?",
                "Confirm Payment", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = db.EstablishConnection();
                 PreparedStatement ps = con.prepareStatement(
                         "UPDATE Room_tbl SET PaymentStatus = 'Paid' WHERE ID = ?")) {
                ps.setString(1, billID);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    String transID = "STY" + (System.currentTimeMillis() % 1_000_000);
                    String receipt = "═══════════════════════════════════════\n" +
                            "        PAYMENT RECEIPT\n" +
                            "═══════════════════════════════════════\n" +
                            "Transaction ID: " + transID + "\n" +
                            "Bill ID: " + billID + "\n" +
                            "Student: " + Txt_Name.getText() + "\n" +
                            "Amount: " + amount + "\n" +
                            "Method: " + method + "\n" +
                            "Date: " + new java.util.Date() + "\n" +
                            "Status: COMPLETED ✓\n" +
                            "═══════════════════════════════════════\n";
                    JOptionPane.showMessageDialog(this, "✅ Payment Successful!\n\n" + receipt,
                            "Payment Complete", JOptionPane.INFORMATION_MESSAGE);
                    loadBookingDetails(billID);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Payment processing failed: " + ex.getMessage(),
                        "Payment Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private JLabel createImageLabel(String path, int width, int height) {
        try {
            ImageIcon originalIcon = new ImageIcon(getClass().getResource(path));
            Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new JLabel(new ImageIcon(scaledImage));
        } catch (Exception e) {
            JLabel placeholder = new JLabel("");
            placeholder.setForeground(new Color(255, 215, 0));
            placeholder.setFont(new Font("Segoe UI", Font.PLAIN, 24));
            placeholder.setHorizontalAlignment(SwingConstants.CENTER);
            placeholder.setPreferredSize(new Dimension(width, height));
            return placeholder;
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
        EventQueue.invokeLater(() -> {
            Bills bills = new Bills();
            bills.setVisible(true);
        });
    }
}