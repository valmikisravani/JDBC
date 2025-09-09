import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC_selection {
 public static void main(String args[]) throws Exception {
  // Get Connection from DBConn class\
  Connection con = DBConn.getConn();
  Statement stmt = con.createStatement();
  
  // Execute SELECT query
  ResultSet rs = stmt.executeQuery("SELECT * FROM emp");
  
  //Display column headers
  System.out.println("ID\tName\t\tDepartment\tSalary");
  System.out.println("-------------------------------------------");
  
  //Loop through the ResultSet and print each record
  while (rs.next()) {
   int id = rs.getInt("empid");
   String name = rs.getString("empname");
   String dept = rs.getString("dept");
   int salary = rs.getInt("salary");
   
   System.out.println(id + "\t" + name + "\t\t" + dept + "\t\t" + salary);
  }
  
  // Close resources
  rs.close();
  stmt.close();
  con.close();
 }
}