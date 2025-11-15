import java.sql.*;

public class InsertStudent {
    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement pstmt = null;
        Statement stmt = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb", "root", "");
            stmt = con.createStatement();
            String createTable = "CREATE TABLE IF NOT EXISTS tblStudent ("
                               + "id INT AUTO_INCREMENT PRIMARY KEY, "
                               + "name VARCHAR(50), "
                               + "email VARCHAR(50))";
            stmt.executeUpdate(createTable);
            System.out.println("Table 'tblStudent' created successfully (if not existed).");
            String insertQuery = "INSERT INTO tblStudent(name, email) VALUES (?, ?)";
            pstmt = con.prepareStatement(insertQuery);
            pstmt.setString(1, "Anuradha Dulal");
            pstmt.setString(2, "anuradha@gmail.com");

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " record(s) inserted successfully.");

            ResultSet rs = stmt.executeQuery("SELECT * FROM tblStudent");
            System.out.println("\nCurrent Records in tblStudent:");
            System.out.println("--------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" +
                                   rs.getString("name") + "\t" +
                                   rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
