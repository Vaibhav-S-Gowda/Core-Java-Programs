import java.sql.*;

public class Demo {
    static void main() throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/College", "postgres", "vaibhavhinduja");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM studentdb");
        while (rs.next()) {
            String result = rs.getString(1);
            System.out.println(result);
        }

        rs.close();
        stmt.close();
        conn.close();
    }
}
