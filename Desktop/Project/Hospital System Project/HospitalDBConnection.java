import java.sql.*;

public class HospitalDBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospitaldb",
                "root",
                ""
            );

        } catch(Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}