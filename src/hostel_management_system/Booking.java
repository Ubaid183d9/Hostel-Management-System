package hostel_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;
import java.util.Random;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class Booking extends JFrame {

    private final JTextField Txt_Name = new JTextField();
    private final JTextField Txt_Address = new JTextField();
    private final JTextField Txt_Contact = new JTextField();
    private final JTextField Txt_RoomCount = new JTextField();
    private final JTextField Txt_Months = new JTextField();
    private final JTextField Txt_Total = new JTextField();
    
    private final JComboBox<String> cmbRoomType = new JComboBox<>(
            new String[]{"Standard (Rs.6000)", "Deluxe (Rs.8500)", "Premium (Rs.12000)", "Executive (Rs.15000)"});
    private final JComboBox<String> cmbExtraBeds = new JComboBox<>(
            new String[]{"0 beds (+Rs.0)", "1 bed (+Rs.1000)", "2 beds (+Rs.2000)", "3 beds (+Rs.3000)", 
                        "4 beds (+Rs.4000)", "5 beds (+Rs.5000)"});
    private final JComboBox<String> cmbMess = new JComboBox<>(
            new String[]{"No Mess Service", "Include Mess (+Rs.2000)"});
    
    private final ConnectionToDB db = new ConnectionToDB();

    public Booking() {
        setTitle("Room Booking – STAYO Hostel");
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
            new Rooms().setVisible(true);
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

        JLabel title = new JLabel("ROOM BOOKING PORTAL", SwingConstants.CENTER);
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
        
        JLabel icon = createImageLabel("/Images/booking.jpg", 100, 100);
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
        leftColumn.add(createLabel("Student Name"), leftGbc);
        styleField(Txt_Name);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Name, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Address"), leftGbc);
        styleField(Txt_Address);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Address, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Room Type"), leftGbc);
        styleCombo(cmbRoomType);
        cmbRoomType.addActionListener(e -> calculateTotal());
        leftGbc.gridy = row++;
        leftColumn.add(cmbRoomType, leftGbc);
        
        row = 0;
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Contact Number"), rightGbc);
        styleField(Txt_Contact);
        rightGbc.gridy = row++;
        rightColumn.add(Txt_Contact, rightGbc);
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Number of Rooms"), rightGbc);
        styleField(Txt_RoomCount);
        Txt_RoomCount.setText("1");
        Txt_RoomCount.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                calculateTotal();
            }
        });
        rightGbc.gridy = row++;
        rightColumn.add(Txt_RoomCount, rightGbc);
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Duration (Months)"), rightGbc);
        styleField(Txt_Months);
        Txt_Months.setText("1");
        Txt_Months.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                calculateTotal();
            }
        });
        rightGbc.gridy = row++;
        rightColumn.add(Txt_Months, rightGbc);
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Extra Beds"), rightGbc);
        styleCombo(cmbExtraBeds);
        cmbExtraBeds.addActionListener(e -> calculateTotal());
        rightGbc.gridy = row++;
        rightColumn.add(cmbExtraBeds, rightGbc);
        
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
        
        JPanel bottomRow = new JPanel(new GridBagLayout());
        bottomRow.setOpaque(false);
        GridBagConstraints brGbc = new GridBagConstraints();
        brGbc.insets = new Insets(15, 10, 5, 10);
        brGbc.fill = GridBagConstraints.HORIZONTAL;
        brGbc.weightx = 1.0;
        
        brGbc.gridx = 0;
        brGbc.gridy = 0;
        brGbc.gridwidth = 1;
        bottomRow.add(createLabel("Mess Service"), brGbc);
        
        brGbc.gridx = 0;
        brGbc.gridy = 1;
        styleCombo(cmbMess);
        cmbMess.addActionListener(e -> calculateTotal());
        bottomRow.add(cmbMess, brGbc);
        
        brGbc.gridx = 1;
        brGbc.gridy = 0;
        brGbc.insets = new Insets(15, 50, 5, 10);
        bottomRow.add(createLabel("Total Amount"), brGbc);
        
        brGbc.gridx = 1;
        brGbc.gridy = 1;
        Txt_Total.setFont(new Font("Segoe UI", Font.BOLD, 18));
        Txt_Total.setForeground(new Color(0, 150, 0));
        Txt_Total.setEditable(false);
        styleField(Txt_Total);
        Txt_Total.setText("Rs.0");
        bottomRow.add(Txt_Total, brGbc);
        
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(20, 0, 20, 0);
        card.add(bottomRow, gbc);
        
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 25, 0));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 150, 0, 150));
        
        JButton btnReset = new JButton("Reset Form");
        styleButton(btnReset, false);
        btnReset.addActionListener(e -> resetForm());
        btnPanel.add(btnReset);
        
        JButton btnBook = new JButton("Book Now");
        styleButton(btnBook, true);
        btnBook.addActionListener(e -> bookRoom());
        btnPanel.add(btnBook);
        
        gbc.gridy = 3;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 0, 0);
        card.add(btnPanel, gbc);

        centreWrapper.add(card);

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        JLabel msg = new JLabel("© 2025 STAYO Hostel – Secure Booking Portal", SwingConstants.CENTER);
        msg.setForeground(Color.LIGHT_GRAY);
        footer.add(msg);
        overlay.add(footer, BorderLayout.SOUTH);

        makeUppercaseOnly(Txt_Name);
        makeUppercaseOnly(Txt_Address);
        
        calculateTotal();
        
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

    private void makeUppercaseOnly(JTextField field) {
        field.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (Character.isLetter(c)) {
                    e.setKeyChar(Character.toUpperCase(c));
                }
            }
        });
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

    private void calculateTotal() {
        try {
            String selected = (String) cmbRoomType.getSelectedItem();
            int roomPrice = 0;
            
            if (selected != null) {
                String priceStr = selected.substring(selected.indexOf("Rs.") + 3);
                priceStr = priceStr.replace(")", "").trim();
                
                try {
                    priceStr = priceStr.replace(",", "");
                    roomPrice = Integer.parseInt(priceStr);
                } catch (NumberFormatException e) {
                    if (selected.contains("Standard")) roomPrice = 6000;
                    else if (selected.contains("Deluxe")) roomPrice = 8500;
                    else if (selected.contains("Premium")) roomPrice = 12000;
                    else if (selected.contains("Executive")) roomPrice = 15000;
                    else roomPrice = 6000; 
                }
            }
            
            int roomCount = 1;
            try {
                roomCount = Integer.parseInt(Txt_RoomCount.getText().trim());
                if (roomCount < 1) roomCount = 1;
                if (roomCount > 10) roomCount = 10;
            } catch (Exception e) {
                roomCount = 1;
            }
            
            int months = 1;
            try {
                months = Integer.parseInt(Txt_Months.getText().trim());
                if (months < 1) months = 1;
                if (months > 24) months = 24;
            } catch (Exception e) {
                months = 1;
            }
            
            int extraBeds = 0;
            String bedSelection = (String) cmbExtraBeds.getSelectedItem();
            if (bedSelection != null && bedSelection.contains("bed")) {
                try {
                    extraBeds = Integer.parseInt(bedSelection.substring(0, 1).trim());
                } catch (Exception e) {
                    extraBeds = 0;
                }
            }
            
            int messCharge = 0;
            String messSelection = (String) cmbMess.getSelectedItem();
            if (messSelection != null && messSelection.contains("Include")) {
                messCharge = 2000;
            }
            
            int roomMonthly = roomPrice * roomCount;
            int extraBedsMonthly = extraBeds * 1000;
            int messMonthly = messCharge;
            int monthlyTotal = roomMonthly + extraBedsMonthly + messMonthly;
            
            int total = monthlyTotal * months;
            
            Txt_Total.setText("Rs." + total);
            Txt_Total.setForeground(new Color(0, 150, 0));
            
        } catch (Exception ex) {
            Txt_Total.setText("Rs.0");
        }
    }

    private void resetForm() {
        Txt_Name.setText("");
        Txt_Address.setText("");
        Txt_Contact.setText("");
        Txt_RoomCount.setText("1");
        Txt_Months.setText("1");
        cmbRoomType.setSelectedIndex(0);
        cmbExtraBeds.setSelectedIndex(0);
        cmbMess.setSelectedIndex(0);
        Txt_Total.setText("Rs.0");
        Txt_Name.requestFocus();
    }

    private void bookRoom() {
        String name = Txt_Name.getText().trim();
        String addr = Txt_Address.getText().trim();
        String contact = Txt_Contact.getText().trim();
        String roomCountStr = Txt_RoomCount.getText().trim();
        String monthsStr = Txt_Months.getText().trim();
        
        if (name.isEmpty() || addr.isEmpty() || contact.isEmpty() || roomCountStr.isEmpty() || monthsStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields",
                "Incomplete Form", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!contact.matches("\\d{10,11}")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid 10-11 digit contact number",
                "Invalid Contact", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int roomCount;
        try {
            roomCount = Integer.parseInt(roomCountStr);
            if (roomCount < 1 || roomCount > 10) {
                JOptionPane.showMessageDialog(this, "Number of rooms must be between 1 and 10",
                    "Invalid Room Count", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for rooms",
                "Invalid Room Count", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int months;
        try {
            months = Integer.parseInt(monthsStr);
            if (months < 1 || months > 24) {
                JOptionPane.showMessageDialog(this, "Duration must be between 1 and 24 months",
                    "Invalid Duration", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for months",
                "Invalid Duration", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String selected = (String) cmbRoomType.getSelectedItem();
        int roomPrice = 0;
        String roomType = "";
        
        if (selected != null) {
            if (selected.contains("Standard")) {
                roomPrice = 6000;
                roomType = "Standard";
            } else if (selected.contains("Deluxe")) {
                roomPrice = 8500;
                roomType = "Deluxe";
            } else if (selected.contains("Premium")) {
                roomPrice = 12000;
                roomType = "Premium";
            } else if (selected.contains("Executive")) {
                roomPrice = 15000;
                roomType = "Executive";
            }
        }
        
        int extraBeds = 0;
        String bedSelection = (String) cmbExtraBeds.getSelectedItem();
        if (bedSelection != null && bedSelection.contains("bed")) {
            try {
                extraBeds = Integer.parseInt(bedSelection.substring(0, 1).trim());
            } catch (Exception e) {
                extraBeds = 0;
            }
        }
        
        int messCharge = 0;
        String messSelection = (String) cmbMess.getSelectedItem();
        if (messSelection != null && messSelection.contains("Include")) {
            messCharge = 2000;
        }
        
        int roomMonthly = roomPrice * roomCount;
        int extraBedsMonthly = extraBeds * 1000;
        int messMonthly = messCharge;
        int monthlyTotal = roomMonthly + extraBedsMonthly + messMonthly;
        int total = monthlyTotal * months;
        
        Random rand = new Random();
        StringBuilder roomNumbers = new StringBuilder();
        String roomPrefix = "";
        
        switch (roomType) {
            case "Standard": roomPrefix = "S"; break;
            case "Deluxe": roomPrefix = "D"; break;
            case "Premium": roomPrefix = "P"; break;
            case "Executive": roomPrefix = "E"; break;
        }
        
        for (int i = 0; i < roomCount; i++) {
            int roomNum = 100 + rand.nextInt(10) + 1; 
            roomNumbers.append(roomPrefix).append(roomNum);
            if (i < roomCount - 1) roomNumbers.append(", ");
        }
        
        String confirmMsg = String.format(
            "Confirm Booking for: %s\n\n" +
            "Room Type: %s\n" +
            "Number of Rooms: %d\n" +
            "Duration: %d months\n" +
            "Assigned Rooms: %s\n" +
            "Extra Beds: %d\n" +
            "Mess Service: %s\n\n" +
            "MONTHLY CHARGES:\n" +
            "  Room: Rs.%d × %d = Rs.%d\n" +
            "  Extra Beds: Rs.1000 × %d = Rs.%d\n" +
            "  Mess: Rs.%d\n" +
            "  ───────────────────────────\n" +
            "  Monthly Total: Rs.%d\n\n" +
            "TOTAL FOR %d MONTHS:\n" +
            "  Rs.%d × %d = Rs.%d\n" +
            "─────────────────────────────\n" +
            "GRAND TOTAL: Rs.%d",
            name, roomType, roomCount, months, roomNumbers.toString(), extraBeds,
            messCharge > 0 ? "Yes" : "No",
            roomPrice, roomCount, roomMonthly, extraBeds, extraBedsMonthly,
            messCharge, monthlyTotal, months, monthlyTotal, months, total, total
        );
        
        int confirm = JOptionPane.showConfirmDialog(this, confirmMsg,
            "Confirm Booking", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        
        Connection con = null;
        try {
            con = db.EstablishConnection();
            
            int roomTypeID = 0;
            PreparedStatement ps = con.prepareStatement(
                "SELECT TypeID FROM RoomType_tbl WHERE TypeName = ?");
            ps.setString(1, roomType);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                roomTypeID = rs.getInt("TypeID");
            }
            rs.close();
            ps.close();
            
            ps = con.prepareStatement(
                "SELECT COUNT(*) as available FROM Rooms_tbl WHERE TypeID = ? AND Status = 'Available'");
            ps.setInt(1, roomTypeID);
            rs = ps.executeQuery();
            int availableRooms = 0;
            if (rs.next()) {
                availableRooms = rs.getInt("available");
            }
            rs.close();
            ps.close();
            
            if (availableRooms < roomCount) {
                JOptionPane.showMessageDialog(this,
                    "Sorry! Only " + availableRooms + " rooms available for " + roomType + "\n" +
                    "Please reduce the number of rooms or choose different type.",
                    "Not Enough Rooms", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String sql = "INSERT INTO Room_tbl(AlloteeName, Address, Contact, RoomTypeID, RoomPrice, " +
                        "RoomNumber, ExtraBeds, TotalAmount, MonthlyAmount, DurationMonths, BookingDate, " +
                        "PaymentStatus, Status) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
            ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            
            ps.setString(1, name);
            ps.setString(2, addr);
            ps.setString(3, contact);
            ps.setInt(4, roomTypeID);
            ps.setDouble(5, roomPrice);
            ps.setString(6, roomNumbers.toString());
            ps.setInt(7, extraBeds);
            ps.setDouble(8, total);  
            ps.setDouble(9, monthlyTotal);  
            ps.setInt(10, months);  
            ps.setDate(11, new Date(System.currentTimeMillis()));
            ps.setString(12, "Pending");
            ps.setString(13, "Active");  
            
            ps.executeUpdate();
            rs = ps.getGeneratedKeys();
            int bookingID = rs.next() ? rs.getInt(1) : 0;
            rs.close();
            ps.close();
            
            ps = con.prepareStatement(
                "UPDATE RoomType_tbl SET AvailableRooms = AvailableRooms - ? WHERE TypeID = ?");
            ps.setInt(1, roomCount);
            ps.setInt(2, roomTypeID);
            ps.executeUpdate();
            ps.close();
            
            Bills b = new Bills();
            b.loadBookingDetails(String.valueOf(bookingID)); 
            b.setVisible(true);
            
            JOptionPane.showMessageDialog(this,
                "✅ Booking Successful!\n" +
                "Booking ID: " + bookingID + "\n" +
                "Rooms: " + roomNumbers.toString() + "\n" +
                "Duration: " + months + " months\n" +
                "Monthly Charges: Rs." + monthlyTotal + "\n" +
                "Total Amount: Rs." + total + "\n" +
                "Proceed to payment.",
                "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
            
            dispose();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Booking failed: " + ex.getMessage(),
                "Booking Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException e) {}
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
        EventQueue.invokeLater(Booking::new);
    }
}