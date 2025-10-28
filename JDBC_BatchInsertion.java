import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBC_BatchInsertion {
    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement pstmt = null;
        Scanner sc = new Scanner(System.in);

        try {
            // Step 1: Get connection
            con = DBConn.getConn();

            // Step 2: Prepare SQL statement with your actual column names
            String sql = "INSERT INTO emp (empid, empname, dept, salary) VALUES (?, ?, ?, ?)";
            pstmt = con.prepareStatement(sql);

            // Step 3: Disable auto-commit for batch
            con.setAutoCommit(false);

            // Step 4: Ask for number of employees
            System.out.print("Enter how many employees you want to insert: ");
            int n = sc.nextInt();

            // Step 5: Loop for each employee
            for (int i = 1; i <= n; i++) {
                System.out.println("\nEnter details for employee " + i + ":");

                System.out.print("Enter Employee ID: ");
                int empid = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.print("Enter Employee Name: ");
                String empname = sc.nextLine();

                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                System.out.print("Enter Salary: ");
                int salary = sc.nextInt();

                pstmt.setInt(1, empid);
                pstmt.setString(2, empname);
                pstmt.setString(3, dept);
                pstmt.setInt(4, salary);

                pstmt.addBatch();
            }

            // Step 6: Execute all batches
            int[] result = pstmt.executeBatch();

            // Step 7: Commit
            con.commit();
            System.out.println("\n✅ " + result.length + " records inserted successfully in batch.");

        } catch (Exception e) {
            e.printStackTrace();
            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("❌ Transaction rolled back due to an error.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
                sc.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}