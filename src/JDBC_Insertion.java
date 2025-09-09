import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;
public class JDBC_Insertion {
	public static void main(String[] args)throws Exception{
		Connection con=DBConn.getConn();
		Statement stmt=con.createStatement();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter empid:");
		int empid = sc.nextInt();
		
		System.out.println("Enter empname:");
		String empname = sc.next();
		
		System.out.println("Enter dept:");
		String dept = sc.next();
		
		System.out.println("Enter salary:");
		int salary = sc.nextInt();
		
		int i = stmt.executeUpdate("INSERT INTO emp(empid, empname, dept, salary)VALUES('" +empid+"','"+empname+"','"+dept+"',"+salary+")");
		
		if(i == 1)
			System.out.println("Record inserted successfully.");
		else
			System.out.println("Insertion failed.");
		
		stmt.close();
		con.close();
		sc.close();
		
	}

}
