import java.sql.*;
import java.util.Scanner;

public class StudentRecord {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";  // Change 'testdb' to your DB name
        String user = "root";  // Change if your MySQL username is different
        String password = "";  // Add your MySQL password if any

        Scanner sc = new Scanner(System.in);

        try {
            // 1. Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 3. Create table if not exists
            String createTable = "CREATE TABLE IF NOT EXISTS student ("
                    + "Id INT PRIMARY KEY, "
                    + "Name VARCHAR(50), "
                    + "Gender VARCHAR(10), "
                    + "Address VARCHAR(100))";
            Statement st = con.createStatement();
            st.executeUpdate(createTable);

            // 4. Prepare SQL statement for insertion
            String insertQuery = "INSERT INTO student (Id, Name, Gender, Address) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);

            System.out.println("Enter details of 5 students:");

            // 5. Insert 5 records
            for (int i = 1; i <= 5; i++) {
                System.out.println("\n--- Student " + i + " ---");
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Gender: ");
                String gender = sc.nextLine();

                System.out.print("Address: ");
                String address = sc.nextLine();

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, gender);
                ps.setString(4, address);

                ps.executeUpdate();
            }

            // 6. Display records in ascending order of Name
            System.out.println("\n--- Student Records (Sorted by Name) ---");
            String selectQuery = "SELECT * FROM student ORDER BY Name ASC";
            ResultSet rs = st.executeQuery(selectQuery);

            System.out.printf("%-5s %-15s %-10s %-15s%n", "ID", "Name", "Gender", "Address");
            System.out.println("------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-15s %-10s %-15s%n",
                        rs.getInt("Id"),
                        rs.getString("Name"),
                        rs.getString("Gender"),
                        rs.getString("Address"));
            }

            // 7. Close connections
            rs.close();
            ps.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
