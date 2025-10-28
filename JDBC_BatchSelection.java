import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JDBC_BatchSelection {
    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            // Step 1: Get database connection
            con = DBConn.getConn();

            // Step 2: Write your SQL SELECT query
            String sql = "SELECT empid, empname, dept, salary FROM emp";
            pstmt = con.prepareStatement(sql);

            // Step 3: Execute query
            rs = pstmt.executeQuery();

            // Step 4: Display data
            System.out.println("-------------------------------------------------");
            System.out.printf("%-10s %-20s %-15s %-10s%n", "EmpID", "EmpName", "Department", "Salary");
            System.out.println("-------------------------------------------------");

            while (rs.next()) {
                int empid = rs.getInt("empid");
                String empname = rs.getString("empname");
                String dept = rs.getString("dept");
                int salary = rs.getInt("salary");

                System.out.printf("%-10d %-20s %-15s %-10d%n", empid, empname, dept, salary);
            }

            System.out.println("-------------------------------------------------");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Step 5: Close resources
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
