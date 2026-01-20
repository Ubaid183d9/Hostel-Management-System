package hostel_management_system;

import java.sql.*;
import javax.swing.JOptionPane;

public class Room extends Allotees implements Rent {

    public int getR_Bill() { return R_Bill; }

    public boolean AddRoom(String alloteeName, String address, String contact) {
        String sql = "INSERT INTO Room_tbl(AlloteeName,Address,Contact) VALUES(?,?,?)";
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var ps = con.prepareStatement(sql)) {
            ps.setString(1, alloteeName);
            ps.setString(2, address);
            ps.setString(3, contact);
            int rows = ps.executeUpdate();
            ok = rows > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }

    public boolean UpdateRoom(String name, String address, String contact, int id) {
        String sql = "UPDATE Room_tbl SET AlloteeName=?,Address=?,Contact=? WHERE ID=?";
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, contact);
            ps.setInt(4, id);
            int rows = ps.executeUpdate();
            ok = rows > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }

    public boolean DeleteRoomDetails(int id) {
        String sql = "DELETE FROM Room_tbl WHERE ID=" + id;
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var st = con.createStatement()) {
            int rows = st.executeUpdate(sql);
            ok = rows > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }

    @Override
    public int GenerateBills(boolean mess) {
        return 0;
    }
}