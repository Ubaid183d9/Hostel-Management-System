package hostel_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AlloteeLogin extends JFrame {

    private final JTextField txtUser = new JTextField();
    private final JPasswordField txtPass = new JPasswordField();
    private final ConnectionToDB db = new ConnectionToDB();

    public AlloteeLogin() {
        setTitle("Student Login – STAYO Hostel");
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
        header.setPreferredSize(new Dimension(0, 80));
        header.setLayout(new BorderLayout());

        JButton btnBack = new JButton("←  Back");
        styleButton(btnBack, false);
        btnBack.addActionListener(e -> {
            new SignIn().setVisible(true);
            dispose();
        });
        header.add(btnBack, BorderLayout.WEST);

        JLabel title = new JLabel("STUDENT LOGIN", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.add(title, BorderLayout.CENTER);

        overlay.add(header, BorderLayout.NORTH);

        JPanel centreWrapper = new JPanel(new GridBagLayout());
        centreWrapper.setOpaque(false);
        overlay.add(centreWrapper, BorderLayout.CENTER);

        JPanel card = new GlassPanel();
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(60, 120, 60, 120));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel icon = createImageLabel("/Images/icon.jpg", 100, 100);
        icon.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(icon, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        card.add(createLabel("Username"), gbc);

        styleField(txtUser);
        gbc.gridy = 2;
        card.add(txtUser, gbc);

        gbc.gridy = 3;
        card.add(createLabel("Password"), gbc);

        styleField(txtPass);
        gbc.gridy = 4;
        card.add(txtPass, gbc);

        JButton btnLogin = new JButton("LOGIN");
        styleButton(btnLogin, true);
        btnLogin.addActionListener(e -> login());
        gbc.gridy = 5;
        gbc.insets = new Insets(25, 0, 0, 0);
        card.add(btnLogin, gbc);

        centreWrapper.add(card);

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        JLabel msg = new JLabel("© 2025 STAYO Hostel – Student Portal");
        msg.setForeground(Color.LIGHT_GRAY);
        footer.add(msg);
        overlay.add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel lb = new JLabel(text);
        lb.setForeground(new Color(220, 220, 220));
        lb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return lb;
    }

    private void styleField(JComponent field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        field.setForeground(Color.BLACK);
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        if (field instanceof JTextField jtf)
            jtf.setCaretColor(Color.BLACK);
        field.setPreferredSize(new Dimension(380, 48));
    }

    private void styleButton(JButton btn, boolean big) {
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", big ? Font.BOLD : Font.PLAIN, big ? 18 : 15));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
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

    private void login() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPass.getPassword()).trim();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both fields",
                    "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection con = db.EstablishConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM StudentLogin WHERE UserName=? AND UserPass=?")) {

            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String studentID = rs.getString("ID");
                JOptionPane.showMessageDialog(this, "Welcome, " + user + "!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                new ControlPanelAllotee(studentID).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect credentials",
                        "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage(),
                    "System Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    private JLabel createImageLabel(String path, int width, int height) {
        try {
            ImageIcon originalIcon = new ImageIcon(getClass().getResource(path));
            Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new JLabel(new ImageIcon(scaledImage));
        } catch (Exception e) {
            System.out.println("Image not found: " + path);
            JLabel placeholder = new JLabel("👤");
            placeholder.setForeground(Color.WHITE);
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
        EventQueue.invokeLater(AlloteeLogin::new);
    }
}