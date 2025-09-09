import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;
public class JDBC_update {
	public static void main(String[] args)throws Exception{
		Connection con = DBConn.getConn();
		Statement stmt = con.createStatement();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter empid to update:");
		String empid = sc.nextLine();
		
		System.out.println("Enter new salary:");
		double newSalary = sc.nextDouble();
		
		int rowsAffected = stmt.executeUpdate("UPDATE emp SET salary =" + newSalary + " WHERE empid = '" + empid + "'");
		
		if(rowsAffected > 0)
			System.out.println("Record updated successfully.");
		else
			System.out.println("Employee ID not found.Update failed.");
		
		stmt.close();
		con.close();
		sc.close();
	}

}
