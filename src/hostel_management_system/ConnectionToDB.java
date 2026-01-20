package hostel_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class ConnectionToDB {
    
    public Connection EstablishConnection() {
        Connection con = null;
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            
            String dbPath = "D:/HostelManagementSystem/database/DATABASE1.accdb";
            String url    = "jdbc:ucanaccess://" + dbPath;
            
            System.out.println("Connecting to: " + url);
            
            con = DriverManager.getConnection(url);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage(),
                                          "Connection Failed", JOptionPane.ERROR_MESSAGE);
        }
        return con;
    }
}