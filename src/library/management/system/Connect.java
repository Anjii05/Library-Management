
//package library.management.system;
//import java.sql.DriverManager;
//import java.sql.Connection;
//import java.sql.SQLException;
//import java.util.logging.Level;
//import java.util.logging.Logger;
//public class Connect {
//   public static Connection  Connection() throws SQLException, ClassNotFoundException{
//       Connection con=null;
//       try {
//           Class.forName("com.mysql.cj.jdbc.Driver");
//           con=DriverManager.getConnection("jdbc:mysql://localhost:3307/library","root","Anjali123");
//       } catch (SQLException ex) {
//           Logger.getLogger(Connect.class.getName()).log(Level.SEVERE, null, ex);
//       }
//       return con;
//   }
//}

package library.management.system;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Connect {
    public static Connection Connection() {
    Connection con = null;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "Anjali123");
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(Connect.class.getName()).log(Level.SEVERE, "Driver not found", ex);
    } catch (SQLException ex) {
        Logger.getLogger(Connect.class.getName()).log(Level.SEVERE, "Connection failed", ex);
    }
    return con;
}
}
