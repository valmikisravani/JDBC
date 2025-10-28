import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBC_BatchDeletion {
    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement pstmt = null;
        Scanner sc = new Scanner(System.in);

        try {
            // Step 1: Get database connection
            con = DBConn.getConn();

            // Step 2: Prepare SQL DELETE query
            String sql = "DELETE FROM emp WHERE empid = ?";
            pstmt = con.prepareStatement(sql);

            // Step 3: Disable auto-commit for batch
            con.setAutoCommit(false);

            // Step 4: Ask user how many records to delete
            System.out.print("Enter how many employees you want to delete: ");
            int n = sc.nextInt();

            // Step 5: Add deletions to batch
            for (int i = 1; i <= n; i++) {
                System.out.print("Enter Employee ID to delete (" + i + "): ");
                int empid = sc.nextInt();

                pstmt.setInt(1, empid);
                pstmt.addBatch();
            }

            // Step 6: Execute batch
            int[] result = pstmt.executeBatch();

            // Step 7: Commit the transaction
            con.commit();
            System.out.println("\n✅ " + result.length + " record(s) deleted successfully in batch.");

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
