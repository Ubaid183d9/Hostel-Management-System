package hostel_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ControlPanelAllotee extends JFrame {

    private final JTextField Txt_ID = new JTextField();
    private final JTextField Txt_Name = new JTextField();
    private final JTextField Txt_Address = new JTextField();
    private final JTextField Txt_Contact = new JTextField();
    private final JTextField Txt_Password = new JTextField();
    private final JTextArea Txt_Complain = new JTextArea();
    
    private final ConnectionToDB db = new ConnectionToDB();
    private String studentID; 
    
    public ControlPanelAllotee(String studentID) {
        this.studentID = studentID;
        initializeUI();
        loadStudentData();
    }
    
    public ControlPanelAllotee() {
        this(""); 
    }

    private void initializeUI() {
        setTitle("Student Dashboard – STAYO Hostel");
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

        JLabel title = new JLabel("STUDENT DASHBOARD", SwingConstants.CENTER);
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
        
        JLabel icon = createImageLabel("/Images/icon.jpg", 80, 80);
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
        
        JLabel profileTitle = new JLabel("PROFILE UPDATE");
        profileTitle.setForeground(new Color(220, 220, 220));
        profileTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        profileTitle.setHorizontalAlignment(SwingConstants.CENTER);
        leftGbc.gridy = row;
        leftGbc.gridwidth = 2;
        leftColumn.add(profileTitle, leftGbc);
        
        row++;
        
        leftGbc.gridy = row;
        leftGbc.gridwidth = 1;
        leftColumn.add(createLabel("Student ID"), leftGbc);
        styleField(Txt_ID);
        Txt_ID.setEditable(false); 
        leftGbc.gridy = row++;
        leftColumn.add(Txt_ID, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Full Name"), leftGbc);
        styleField(Txt_Name);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Name, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Address"), leftGbc);
        styleField(Txt_Address);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Address, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Contact"), leftGbc);
        styleField(Txt_Contact);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Contact, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Password"), leftGbc);
        styleField(Txt_Password);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Password, leftGbc);
        
        row = 0;
        
        JLabel complaintTitle = new JLabel("SUBMIT COMPLAINT");
        complaintTitle.setForeground(new Color(220, 220, 220));
        complaintTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        complaintTitle.setHorizontalAlignment(SwingConstants.CENTER);
        rightGbc.gridy = row;
        rightGbc.gridwidth = 2;
        rightColumn.add(complaintTitle, rightGbc);
        
        row++;
        
        rightGbc.gridy = row;
        rightGbc.gridwidth = 2;
        JLabel instruction = new JLabel("Describe your issue below. We'll address it promptly.");
        instruction.setForeground(new Color(200, 200, 200));
        instruction.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        instruction.setHorizontalAlignment(SwingConstants.CENTER);
        rightColumn.add(instruction, rightGbc);
        
        row++;
        
        Txt_Complain.setRows(8);
        Txt_Complain.setLineWrap(true);
        Txt_Complain.setWrapStyleWord(true);
        Txt_Complain.setForeground(Color.BLACK);
        Txt_Complain.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        Txt_Complain.setBackground(Color.WHITE);
        Txt_Complain.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JScrollPane scrollComplain = new JScrollPane(Txt_Complain);
        scrollComplain.setBorder(BorderFactory.createEmptyBorder());
        rightGbc.gridy = row;
        rightGbc.gridwidth = 2;
        rightGbc.weighty = 1.0;
        rightGbc.fill = GridBagConstraints.BOTH;
        rightColumn.add(scrollComplain, rightGbc);
        
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0.5;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        card.add(leftColumn, gbc);
        
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.5;
        card.add(rightColumn, gbc);
        
        JPanel btnPanel = new JPanel(new GridLayout(1, 3, 25, 0));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 150, 0, 150));
        
        JButton btnUpdate = new JButton("Update Profile");
        styleButton(btnUpdate, false);
        btnUpdate.addActionListener(e -> updateInfo());
        btnPanel.add(btnUpdate);
        
        JButton btnComplain = new JButton("Submit Complaint");
        styleButton(btnComplain, false);
        btnComplain.addActionListener(e -> submitComplain());
        btnPanel.add(btnComplain);
        
        JButton btnLogout = new JButton("Logout");
        styleButton(btnLogout, true);
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to logout?", 
                "Confirm Logout", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                new MainPage().setVisible(true);
                dispose();
            }
        });
        btnPanel.add(btnLogout);
        
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(20, 0, 0, 0);
        card.add(btnPanel, gbc);

        centreWrapper.add(card);

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        JLabel msg = new JLabel("© 2025 STAYO Hostel – Student Dashboard | Your comfort is our priority", SwingConstants.CENTER);
        msg.setForeground(Color.LIGHT_GRAY);
        footer.add(msg);
        overlay.add(footer, BorderLayout.SOUTH);

        makeUppercaseOnly(Txt_Name);
        makeUppercaseOnly(Txt_Address);
        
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

    private void loadStudentData() {
        if (studentID == null || studentID.isEmpty()) {
            String inputID = JOptionPane.showInputDialog(this, 
                "Please enter your Student ID:", 
                "Load Student Data", JOptionPane.QUESTION_MESSAGE);
            
            if (inputID == null || inputID.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Student ID is required to load your details.", 
                    "No ID Provided", JOptionPane.WARNING_MESSAGE);
                return;
            }
            studentID = inputID.trim();
        }

        try (Connection con = db.EstablishConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT ID, UserName, Address, Contact, UserPass FROM StudentLogin WHERE ID = ?")) {
            
            ps.setString(1, studentID);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                Txt_ID.setText(rs.getString("ID"));
                Txt_Name.setText(rs.getString("UserName"));
                Txt_Address.setText(rs.getString("Address"));
                Txt_Contact.setText(rs.getString("Contact"));
                Txt_Password.setText(rs.getString("UserPass"));
                
                if (!isVisible()) {
                    JOptionPane.showMessageDialog(this, 
                        "Student data loaded successfully!\nWelcome, " + rs.getString("UserName"), 
                        "Data Loaded", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No student found with ID: " + studentID, 
                    "Student Not Found", JOptionPane.WARNING_MESSAGE);
            }
            
            rs.close();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error loading student data: " + ex.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateInfo() {
        String id = Txt_ID.getText().trim();
        String name = Txt_Name.getText().trim();
        String addr = Txt_Address.getText().trim();
        String contact = Txt_Contact.getText().trim();
        String pass = Txt_Password.getText().trim();
        
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please ensure your student data is loaded first.", 
                "No Data Loaded", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (id.isEmpty() || name.isEmpty() || addr.isEmpty() || contact.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields to update your profile", 
                "Incomplete Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!contact.matches("\\d{10,11}")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid contact number (10-11 digits)", 
                "Invalid Contact", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "Confirm profile update for Student ID: " + id + "?", 
            "Confirm Update", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try (Connection con = db.EstablishConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE StudentLogin SET UserName=?, UserPass=?, Address=?, Contact=? WHERE ID=?")) {
            ps.setString(1, name);
            ps.setString(2, pass);
            ps.setString(3, addr);
            ps.setString(4, contact);
            ps.setString(5, id);
            int rows = ps.executeUpdate();
            
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, 
                    "Profile updated successfully!", 
                    "Update Successful", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No record found with ID: " + id, 
                    "Update Failed", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Database Error: " + ex.getMessage(), 
                "System Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void submitComplain() {
        String studentID = Txt_ID.getText().trim();
        if (studentID.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please ensure your student data is loaded first.", 
                "No Student Data", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String text = Txt_Complain.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please describe your complaint", 
                "Empty Complaint", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (text.length() < 10) {
            JOptionPane.showMessageDialog(this, "Please provide more details (minimum 10 characters)", 
                "Brief Complaint", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "Submit this complaint?\n\n" + text.substring(0, Math.min(100, text.length())) + "...", 
            "Confirm Submission", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try (Connection con = db.EstablishConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO Complain_tbl(StudentID, Complain, Status, ComplaintDate) VALUES(?, ?, 'Pending', ?)")) {
            ps.setString(1, studentID);
            ps.setString(2, text);
            ps.setDate(3, new Date(System.currentTimeMillis()));
            int rows = ps.executeUpdate();
            
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, 
                    "Complaint submitted successfully!\nComplaint ID: CMP" + System.currentTimeMillis() % 10000, 
                    "Submission Successful", JOptionPane.INFORMATION_MESSAGE);
                Txt_Complain.setText("");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Database Error: " + ex.getMessage(), 
                "Submission Failed", JOptionPane.ERROR_MESSAGE);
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
            new ControlPanelAllotee("").setVisible(true);
        });
    }
}