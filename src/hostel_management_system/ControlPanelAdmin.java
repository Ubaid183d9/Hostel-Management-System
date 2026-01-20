package hostel_management_system;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ControlPanelAdmin extends JFrame {
    public JTable AlloteesTable;
    private JButton btnLoad, btnLogout, btnRefresh, btnDelete, btnEdit, btnCancel;
    private ConnectionToDB db = new ConnectionToDB();
    private JTextField Txt_Search = new JTextField();
    private JComboBox<String> cmbFilter = new JComboBox<>(new String[]{"All", "Pending", "Paid"});

    public ControlPanelAdmin() {
        setTitle("Admin Control Panel");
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

        JLabel title = new JLabel("ADMIN CONTROL PANEL", SwingConstants.CENTER);
        title.setForeground(new Color(255, 215, 0));
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.add(title, BorderLayout.CENTER);

        overlay.add(header, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        overlay.add(contentPanel, BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel lblSearch = new JLabel("Search:");
        lblSearch.setForeground(new Color(220, 220, 220));
        lblSearch.setFont(new Font("Segoe UI", Font.BOLD, 14));
        topPanel.add(lblSearch);

        Txt_Search.setPreferredSize(new Dimension(200, 35));
        Txt_Search.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        Txt_Search.setForeground(Color.BLACK);
        Txt_Search.setBackground(Color.WHITE);
        Txt_Search.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        Txt_Search.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filterTable();
            }
        });
        topPanel.add(Txt_Search);

        JLabel lblFilter = new JLabel("Filter by Status:");
        lblFilter.setForeground(new Color(220, 220, 220));
        lblFilter.setFont(new Font("Segoe UI", Font.BOLD, 14));
        topPanel.add(lblFilter);

        cmbFilter.setPreferredSize(new Dimension(150, 35));
        cmbFilter.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cmbFilter.setForeground(Color.BLACK);
        cmbFilter.setBackground(Color.WHITE);
        cmbFilter.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        cmbFilter.addActionListener(e -> filterTable());
        topPanel.add(cmbFilter);

        contentPanel.add(topPanel, BorderLayout.NORTH);

        JPanel tablePanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(new Color(255, 255, 255, 60));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
            }
        };
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        tablePanel.setOpaque(false);

        AlloteesTable = createStyledTable();
        JScrollPane scrollPane = new JScrollPane(AlloteesTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        contentPanel.add(tablePanel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        btnLoad = createActionButton("Load Data");
        btnLoad.addActionListener(e -> loadData());
        btnPanel.add(btnLoad);

        btnRefresh = createActionButton("Refresh");
        btnRefresh.addActionListener(e -> loadData());
        btnPanel.add(btnRefresh);

        btnEdit = createActionButton("Edit");
        btnEdit.addActionListener(e -> editSelected());
        btnPanel.add(btnEdit);

        btnDelete = createActionButton("Delete");
        btnDelete.addActionListener(e -> deleteSelected());
        btnPanel.add(btnDelete);

        btnCancel = createActionButton("Cancel Booking");
        btnCancel.addActionListener(e -> cancelSelectedBooking());
        btnPanel.add(btnCancel);

        btnLogout = createActionButton("Logout");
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

        contentPanel.add(btnPanel, BorderLayout.SOUTH);

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        JLabel msg = new JLabel(" © 2025 STAYO Hostel – Admin Dashboard  ", SwingConstants.CENTER);
        msg.setForeground(Color.LIGHT_GRAY);
        footer.add(msg);
        overlay.add(footer, BorderLayout.SOUTH);

        loadData();
        setVisible(true);
    }

    private JButton createActionButton(String text) {
        JButton btn = new JButton(text);
        btn.setForeground(Color.WHITE); 
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30)); 
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setForeground(new Color(200, 200, 200));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setForeground(Color.WHITE);
            }
        });

        return btn;
    }

    private JTable createStyledTable() {
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Student Name", "Address", "Contact", "Room Number", 
                        "Room Type", "Total Amount", "Payment Status", "Booking Date"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                switch (columnIndex) {
                    case 0: return Integer.class; 
                    case 6: return String.class;  
                    default: return String.class; 
                }
            }
        };

        JTable table = new JTable(model);
        
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                c.setForeground(Color.BLACK);
                
                if (isSelected) {
                    c.setBackground(new Color(173, 216, 230)); 
                } else {
                    if (row % 2 == 0) {
                        c.setBackground(new Color(240, 248, 255)); 
                    } else {
                        c.setBackground(new Color(230, 240, 255)); 
                    }
                }
                
                if (column == 0 || column == 7) { 
                    setHorizontalAlignment(SwingConstants.CENTER);
                } else if (column == 6) { 
                    setHorizontalAlignment(SwingConstants.RIGHT);
                } else {
                    setHorizontalAlignment(SwingConstants.LEFT);
                }
                
                setFont(new Font("Segoe UI", Font.PLAIN, 12));
                
                return c;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(80, 140, 190)); 
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setBorder(BorderFactory.createLineBorder(new Color(60, 100, 150)));
        table.getTableHeader().setReorderingAllowed(false);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(173, 216, 230)); 
        table.setSelectionForeground(Color.BLACK);
        table.setFillsViewportHeight(true);

        return table;
    }

    private void loadData() {
        try (Connection con = db.EstablishConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT r.ID, r.AlloteeName, r.Address, r.Contact, r.RoomNumber, " +
                     "rt.TypeName as RoomType, r.TotalAmount, r.PaymentStatus, r.BookingDate " +
                     "FROM Room_tbl r " +
                     "LEFT JOIN RoomType_tbl rt ON r.RoomTypeID = rt.TypeID " +
                     "ORDER BY r.ID DESC")) {
            
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) AlloteesTable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("ID"),
                    rs.getString("AlloteeName"),
                    rs.getString("Address"),
                    rs.getString("Contact"),
                    rs.getString("RoomNumber"),
                    rs.getString("RoomType"),
                    "Rs." + rs.getDouble("TotalAmount"),
                    rs.getString("PaymentStatus"),
                    rs.getDate("BookingDate")
                });
            }

            rs.close();
            
            updateFooterCount(model.getRowCount());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Load Error: " + ex.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateFooterCount(int count) {
        JPanel footer = (JPanel) ((JPanel) getContentPane().getComponent(0))
                .getComponent(0);
        JLabel msg = (JLabel) ((JPanel) footer.getComponent(0)).getComponent(0);
        msg.setText("Admin Control Panel | Total Records: " + count);
    }

    private void filterTable() {
        String searchText = Txt_Search.getText().toLowerCase();
        String filterStatus = (String) cmbFilter.getSelectedItem();
        
        DefaultTableModel model = (DefaultTableModel) AlloteesTable.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        AlloteesTable.setRowSorter(sorter);
        
        RowFilter<DefaultTableModel, Object> rf = new RowFilter<DefaultTableModel, Object>() {
            @Override
            public boolean include(Entry<? extends DefaultTableModel, ? extends Object> entry) {
                if (!searchText.isEmpty()) {
                    boolean matches = false;
                    for (int i = 1; i <= 4; i++) { 
                        Object value = entry.getValue(i);
                        if (value != null && value.toString().toLowerCase().contains(searchText)) {
                            matches = true;
                            break;
                        }
                    }
                    if (!matches) return false;
                }
                
                if (!filterStatus.equals("All")) {
                    Object status = entry.getValue(7); 
                    return status != null && status.toString().equalsIgnoreCase(filterStatus);
                }
                
                return true;
            }
        };
        
        sorter.setRowFilter(rf);
    }

    private void editSelected() {
        int selectedRow = AlloteesTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a record to edit", 
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int modelRow = AlloteesTable.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) AlloteesTable.getModel();
        
        int id = (int) model.getValueAt(modelRow, 0);
        String currentName = (String) model.getValueAt(modelRow, 1);
        
        String newName = JOptionPane.showInputDialog(this, "Edit Name for ID " + id + ":", currentName);
        if (newName != null && !newName.trim().isEmpty()) {
            try (Connection con = db.EstablishConnection();
                 PreparedStatement ps = con.prepareStatement(
                     "UPDATE Room_tbl SET AlloteeName = ? WHERE ID = ?")) {
                
                ps.setString(1, newName.trim());
                ps.setInt(2, id);
                int rows = ps.executeUpdate();
                
                if (rows > 0) {
                    model.setValueAt(newName.trim(), modelRow, 1);
                    JOptionPane.showMessageDialog(this, "Record updated successfully!", 
                        "Update Successful", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Update Error: " + ex.getMessage(), 
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteSelected() {
        int selectedRow = AlloteesTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a record to delete", 
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int modelRow = AlloteesTable.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) AlloteesTable.getModel();
        
        int id = (int) model.getValueAt(modelRow, 0);
        String name = (String) model.getValueAt(modelRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete record?\nID: " + id + "\nName: " + name, 
            "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = db.EstablishConnection();
                 PreparedStatement ps = con.prepareStatement("DELETE FROM Room_tbl WHERE ID = ?")) {
                
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                
                if (rows > 0) {
                    model.removeRow(modelRow);
                    filterTable();
                    updateFooterCount(model.getRowCount());
                    
                    JOptionPane.showMessageDialog(this, "Record deleted successfully!", 
                        "Delete Successful", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Delete Error: " + ex.getMessage(), 
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cancelSelectedBooking() {
        int viewRow = AlloteesTable.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a booking first");
            return;
        }
        int modelRow = AlloteesTable.convertRowIndexToModel(viewRow);
        int bookingID = (int) AlloteesTable.getModel().getValueAt(modelRow, 0);
        String name = (String) AlloteesTable.getModel().getValueAt(modelRow, 1);

        int yes = JOptionPane.showConfirmDialog(this,
                "Cancel booking ID " + bookingID + " for " + name + "?",
                "Confirm Cancel", JOptionPane.YES_NO_OPTION);
        if (yes != JOptionPane.YES_OPTION) return;

        try (Connection con = db.EstablishConnection()) {
            PreparedStatement ps1 = con.prepareStatement(
                    "UPDATE Room_tbl SET Status='Cancelled', LeaveDate=NOW() WHERE ID=?");
            ps1.setInt(1, bookingID);
            ps1.executeUpdate();
            ps1.close();

            PreparedStatement ps2 = con.prepareStatement(
                    "SELECT RoomTypeID, LEN(RoomNumber) - LEN(REPLACE(RoomNumber, ',', '')) + 1 AS RoomCnt " +
                    "FROM Room_tbl WHERE ID=?");
            ps2.setInt(1, bookingID);
            ResultSet rs = ps2.executeQuery();
            if (rs.next()) {
                int typeID = rs.getInt("RoomTypeID");
                int rooms = rs.getInt("RoomCnt");
                PreparedStatement ps3 = con.prepareStatement(
                        "UPDATE RoomType_tbl SET AvailableRooms = AvailableRooms + ? WHERE TypeID = ?");
                ps3.setInt(1, rooms);
                ps3.setInt(2, typeID);
                ps3.executeUpdate();
                ps3.close();
            }
            rs.close();
            ps2.close();

            JOptionPane.showMessageDialog(this, "Booking cancelled and rooms released");
            loadData(); 
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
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

    public static void main(String[] args) {
        EventQueue.invokeLater(ControlPanelAdmin::new);
    }
}