package SQLite;
import java.sql.*;

public class SqliteExample01 {

    public static void main(String[] args) {
        String url = "jdbc:sqlite:students.db";
        try {
            Connection con = DriverManager.getConnection(url);
            if (con != null) {
                System.out.println("Connection to SQLite established.");
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                System.out.println(id + " " + name);
            }
            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}