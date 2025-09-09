import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBC_deletion {
    public static void main(String[] args) {
        try {
            Connection con = DBConn.getConn();
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter empid to delete: ");
            int empid = sc.nextInt();

            String sql = "DELETE FROM emp1 WHERE id = ?";
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, empid);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Record deleted successfully.");
            } else {
                System.out.println("⚠️ Employee ID not found.");
            }

            pstmt.close();
            con.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
