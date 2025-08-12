package HMS;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Conn {
    Connection ct;
    Statement s;
    Conn() {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            ct = DriverManager.getConnection("jdbc:mysql:///HMS", "root", "vishu123");
            s = ct.createStatement();
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}
