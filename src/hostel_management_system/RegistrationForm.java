package hostel_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class RegistrationForm extends JFrame {

    private final JTextField Txt_Name = new JTextField();
    private final JTextField Txt_Age = new JTextField();
    private final JTextField Txt_Gender = new JTextField();
    private final JTextField Txt_Contact = new JTextField();
    private final JTextField Txt_Email = new JTextField();
    private final JTextField Txt_Address = new JTextField();
    private final JPasswordField Txt_Password = new JPasswordField(); 
    
    private final ConnectionToDB db = new ConnectionToDB();

    public RegistrationForm() {
        setTitle("Student Registration – STAYO Hostel");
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

        JLabel title = new JLabel("STUDENT REGISTRATION", SwingConstants.CENTER);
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
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Full Name"), leftGbc);
        styleField(Txt_Name);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Name, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Age"), leftGbc);
        styleField(Txt_Age);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Age, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Gender (M/F/O)"), leftGbc);
        styleField(Txt_Gender);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Gender, leftGbc);
        
        leftGbc.gridy = row;
        leftColumn.add(createLabel("Contact Number"), leftGbc);
        styleField(Txt_Contact);
        leftGbc.gridy = row++;
        leftColumn.add(Txt_Contact, leftGbc);
        
        row = 0;
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Email Address"), rightGbc);
        styleField(Txt_Email);
        rightGbc.gridy = row++;
        rightColumn.add(Txt_Email, rightGbc);
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Address"), rightGbc);
        styleField(Txt_Address);
        rightGbc.gridy = row++;
        rightColumn.add(Txt_Address, rightGbc);
        
        rightGbc.gridy = row;
        rightColumn.add(createLabel("Password"), rightGbc);
        styleField(Txt_Password);
        rightGbc.gridy = row++;
        rightColumn.add(Txt_Password, rightGbc);
        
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
        
        JPanel btnPanel = new JPanel(new GridLayout(1, 3, 25, 0));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 150, 0, 150));
        
        JButton btnClear = new JButton("Clear Form");
        styleButton(btnClear, false);
        btnClear.addActionListener(e -> clearForm());
        btnPanel.add(btnClear);
        
        JButton btnRegister = new JButton("Register Now");
        styleButton(btnRegister, true);
        btnRegister.addActionListener(e -> register());
        btnPanel.add(btnRegister);
        
        JButton btnHome = new JButton("Back to Home");
        styleButton(btnHome, false);
        btnHome.addActionListener(e -> {
            new MainPage().setVisible(true);
            dispose();
        });
        btnPanel.add(btnHome);
        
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
        JLabel msg = new JLabel("© 2025 STAYO Hostel – Secure Registration Portal", SwingConstants.CENTER);
        msg.setForeground(Color.LIGHT_GRAY);
        footer.add(msg);
        overlay.add(footer, BorderLayout.SOUTH);

        makeUppercaseOnly(Txt_Name);
        makeUppercaseOnly(Txt_Gender);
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
        
        if (field instanceof JTextField jtf) {
            jtf.setCaretColor(Color.BLACK);
        } else if (field instanceof JPasswordField jpf) {
            jpf.setCaretColor(Color.BLACK);
            jpf.setEchoChar('•');
        }
        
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

    private void clearForm() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Clear all form fields?", 
            "Confirm Clear", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            Txt_Name.setText("");
            Txt_Age.setText("");
            Txt_Gender.setText("");
            Txt_Contact.setText("");
            Txt_Email.setText("");
            Txt_Address.setText("");
            Txt_Password.setText("");
            JOptionPane.showMessageDialog(this, "Form cleared successfully", 
                "Form Cleared", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void register() {
        String name = Txt_Name.getText().trim();
        String age = Txt_Age.getText().trim();
        String gender = Txt_Gender.getText().trim().toUpperCase();
        String contact = Txt_Contact.getText().trim();
        String email = Txt_Email.getText().trim();
        String address = Txt_Address.getText().trim();
        String pass = new String(Txt_Password.getPassword()).trim(); 

        if (name.isEmpty() || age.isEmpty() || gender.isEmpty() || contact.isEmpty() ||
            email.isEmpty() || address.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields", 
                "Incomplete Form", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int ageValue = Integer.parseInt(age);
            if (ageValue < 16 || ageValue > 40) {
                JOptionPane.showMessageDialog(this, "Age must be between 16 and 40 years", 
                    "Invalid Age", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid age (numbers only)", 
                "Invalid Age", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!gender.matches("^[MFO]$")) {
            JOptionPane.showMessageDialog(this, "Gender must be M (Male), F (Female), or O (Other)", 
                "Invalid Gender", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!contact.matches("\\d{10,11}")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid contact number (10-11 digits)", 
                "Invalid Contact", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address", 
                "Invalid Email", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (pass.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters long", 
                "Weak Password", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection con = db.EstablishConnection();
             PreparedStatement checkPs = con.prepareStatement(
                     "SELECT ID FROM StudentLogin WHERE Email = ?")) {
            
            checkPs.setString(1, email);
            ResultSet rs = checkPs.executeQuery();
            
            if (rs.next()) {
                JOptionPane.showMessageDialog(this, 
                    "Email already registered. Please use a different email or login.", 
                    "Duplicate Email", JOptionPane.WARNING_MESSAGE);
                rs.close();
                return;
            }
            rs.close();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error checking email: " + ex.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "Confirm registration for:\n\n" +
            "Name: " + name + "\n" +
            "Age: " + age + "\n" +
            "Gender: " + gender + "\n" +
            "Contact: " + contact + "\n" +
            "Email: " + email + "\n" +
            "Address: " + address, 
            "Confirm Registration", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try (Connection con = db.EstablishConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO StudentLogin(UserName, UserPass, Age, Gender, Contact, Email, Address) VALUES(?, ?, ?, ?, ?, ?, ?)")) {
            
            ps.setString(1, name);
            ps.setString(2, pass);
            ps.setString(3, age);
            ps.setString(4, gender);
            ps.setString(5, contact);
            ps.setString(6, email);
            ps.setString(7, address);
            
            int rows = ps.executeUpdate();
            
            if (rows > 0) {
                try (Statement stmt = con.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT IDENTITY")) {
                    
                    String studentID = "";
                    if (rs.next()) {
                        studentID = "S" + String.format("%04d", rs.getInt(1));
                    }
                    
                    JOptionPane.showMessageDialog(this, 
                        "Registration Successful!\n\n" +
                        "Welcome to STAYO Hostel, " + name + "!\n" +
                        "Your Student ID: " + studentID + "\n" +
                        "You can now login with your email and password.", 
                        "Registration Complete", JOptionPane.INFORMATION_MESSAGE);
                    
                    new MainPage().setVisible(true);
                    dispose();
                    
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, 
                        "Registration successful! You can now login.", 
                        "Registration Complete", JOptionPane.INFORMATION_MESSAGE);
                    new MainPage().setVisible(true);
                    dispose();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed. Please try again.", 
                    "Registration Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Database Error: " + ex.getMessage(), 
                "System Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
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
        EventQueue.invokeLater(RegistrationForm::new);
    }
}