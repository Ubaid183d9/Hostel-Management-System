package hostel_management_system;

public class Hostel implements Rent {

    public boolean AddComplain(String complain) {
        String sql = "INSERT INTO Complain_tbl(Complain) VALUES('" + complain + "')";
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var st = con.createStatement()) {
            int rows = st.executeUpdate(sql);
            ok = rows > 0;
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }

    public boolean DeleteComplain(int id) {
        String sql = "DELETE FROM Complain_tbl WHERE ID=" + id;
        boolean ok = false;
        try (var con = new ConnectionToDB().EstablishConnection();
             var st = con.createStatement()) {
            int rows = st.executeUpdate(sql);
            ok = rows > 0;
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return ok;
    }

    @Override
    public int GenerateBills(boolean mess) {
        return new Room().getR_Bill() + (mess ? new Mess().getM_Bill() : 0);
    }
}