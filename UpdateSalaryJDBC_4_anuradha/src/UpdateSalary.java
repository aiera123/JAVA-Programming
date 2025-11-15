import java.sql.*;

public class UpdateSalary {
    public static void main(String[] args) {
        Connection con = null;
        Statement stmt = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", "root", ""
            );

            stmt = con.createStatement();
            String sql = "UPDATE student SET Salary = Salary + (Salary * 0.15) WHERE Salary < 20000";

            int rows = stmt.executeUpdate(sql);
            System.out.println(rows + " record(s) updated successfully.");
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            System.out.println("Updated Table:");
            System.out.println("---------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("Id") + "\t" +
                                   rs.getString("Name") + "\t" +
                                   rs.getDouble("Salary") + "\t" +
                                   rs.getString("Gender"));
            }
            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

