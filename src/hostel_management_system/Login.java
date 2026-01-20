package hostel_management_system;

import java.sql.*;
import javax.swing.JOptionPane;

public class Login {

    public boolean AdminLogin(String userName, String userPass) {
        String sql = "SELECT * FROM login WHERE UserName=? AND UserPass=?";
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var ps = con.prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.setString(2, userPass);
            try (var rs = ps.executeQuery()) {
                ok = rs.next();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }

    public boolean StudentLogin(String userName, String userPass) {
        String sql = "SELECT * FROM StudentLogin WHERE UserName=? AND UserPass=?";
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var ps = con.prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.setString(2, userPass);
            try (var rs = ps.executeQuery()) {
                ok = rs.next();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }
}