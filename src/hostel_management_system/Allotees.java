package hostel_management_system;

import java.sql.*;
import javax.swing.JOptionPane;

public class Allotees {

    public boolean UpdateUser(String uName, String uPass, String contact, String address, int id) {
        String sql = "UPDATE StudentLogin SET UserName=?, UserPass=?, Contact=?, Address=? WHERE ID=?";
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var ps = con.prepareStatement(sql)) {
            ps.setString(1, uName);
            ps.setString(2, uPass);
            ps.setString(3, contact);
            ps.setString(4, address);
            ps.setInt(5, id);
            int rows = ps.executeUpdate();
            ok = rows > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }
}