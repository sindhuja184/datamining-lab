import java.sql.*;

public class Prob18 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/test";
        String user = "root";
        String pass = "Sindhu";
        try (Connection con = DriverManager.getConnection(url, user, pass);
             Statement st = con.createStatement()) {

            // Create table if not exists
            st.executeUpdate("CREATE TABLE IF NOT EXISTS employee (" +
                    "empid INT PRIMARY KEY, name VARCHAR(50), salary DOUBLE, dob DATE)");

            // Add 'age' column safely
            try {
                st.executeUpdate("ALTER TABLE employee ADD COLUMN age INT");
            } catch (SQLException e) {
                System.out.println("Column 'age' already exists.");
            }

            // Insert sample data
            st.executeUpdate("INSERT INTO employee VALUES (1,'Ravi',50000,'2000-02-10',24)");
            st.executeUpdate("INSERT INTO employee VALUES (2,'Sita',60000,'1999-08-15',25)");

            // Display records
            ResultSet rs = st.executeQuery("SELECT * FROM employee");
            System.out.println("EmpID | Name | Salary | DOB | Age");
            while (rs.next()) {
                System.out.println(rs.getInt("empid") + " | " +
                        rs.getString("name") + " | " +
                        rs.getDouble("salary") + " | " +
                        rs.getDate("dob") + " | " +
                        rs.getInt("age"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
