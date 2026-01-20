package hostel_management_system;

import java.sql.*;
import javax.swing.JOptionPane;

public class Registration {

    public boolean AddUser(String userName, String userPass, String age, String gender,
                           String contact, String email, String address) {
        String sql = "INSERT INTO StudentLogin(UserName,UserPass,Age,Gender,Contact,Email,Address) VALUES(?,?,?,?,?,?,?)";
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var ps = con.prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.setString(2, userPass);
            ps.setString(3, age);
            ps.setString(4, gender);
            ps.setString(5, contact);
            ps.setString(6, email);
            ps.setString(7, address);
            int rows = ps.executeUpdate();
            ok = rows > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }
}