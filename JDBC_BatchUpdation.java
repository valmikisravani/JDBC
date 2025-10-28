import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBC_BatchUpdation {
    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement pstmt = null;
        Scanner sc = new Scanner(System.in);

        try {
            // Step 1: Get database connection
            con = DBConn.getConn();

            // Step 2: Prepare SQL UPDATE statement
            String sql = "UPDATE emp SET dept = ?, salary = ? WHERE empid = ?";
            pstmt = con.prepareStatement(sql);

            // Step 3: Disable auto-commit for batch
            con.setAutoCommit(false);

            // Step 4: Ask how many records to update
            System.out.print("Enter how many employees you want to update: ");
            int n = sc.nextInt();

            // Step 5: Loop through each update
            for (int i = 1; i <= n; i++) {
                System.out.println("\nEnter details for employee " + i + ":");

                System.out.print("Enter Employee ID: ");
                int empid = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.print("Enter new Department: ");
                String dept = sc.nextLine();

                System.out.print("Enter new Salary: ");
                int salary = sc.nextInt();

                pstmt.setString(1, dept);
                pstmt.setInt(2, salary);
                pstmt.setInt(3, empid);

                pstmt.addBatch();
            }

            // Step 6: Execute all updates in batch
            int[] result = pstmt.executeBatch();

            // Step 7: Commit the transaction
            con.commit();
            System.out.println("\n✅ " + result.length + " record(s) updated successfully in batch.");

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
            // Step 8: Close all resources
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
