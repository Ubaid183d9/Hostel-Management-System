package hostel_management_system;

import javax.swing.JOptionPane;
import java.sql.*;

public class Complain {

    public boolean AddComplain(String complain) {
        String sql = "INSERT INTO Complain_tbl(Complain) VALUES(?)";
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var ps = con.prepareStatement(sql)) {
            ps.setString(1, complain);
            int rows = ps.executeUpdate();
            ok = rows > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }

    public boolean DeleteComplain(int id) {
        String sql = "DELETE FROM Complain_tbl WHERE ID=?";
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            ok = rows > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }
}