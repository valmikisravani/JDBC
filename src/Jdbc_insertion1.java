import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

class Employee {
    int id;
    String name;
    String dept;
    int salary;

    public Employee(int id, String name, String dept, int salary) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }
}

public class Jdbc_insertion1 {
    public static void main(String[] args) throws Exception {
        Connection con = DBConn.getConn();  
        String sql = "INSERT INTO emp (id, name, department, salary) VALUES (?, ?, ?, ?)";
        PreparedStatement pstmt = con.prepareStatement(sql);

        // Employee list
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(16, "q", "HR", 50000));
        employees.add(new Employee(17, "r", "IT", 60000));
        employees.add(new Employee(18, "s", "Finance", 70000));

        for (Employee emp : employees) {
            // Check if ID already exists
            PreparedStatement checkStmt = con.prepareStatement("SELECT COUNT(*) FROM emp WHERE id = ?");
            checkStmt.setInt(1, emp.id);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            int count = rs.getInt(1);
            rs.close();
            checkStmt.close();

            if (count == 0) { // Only add if not exists
                pstmt.setInt(1, emp.id);
                pstmt.setString(2, emp.name);
                pstmt.setString(3, emp.dept);
                pstmt.setInt(4, emp.salary);
                pstmt.addBatch();
            } else {
                System.out.println(" Employee " + emp.name + " already exists. Skipping insert.");
            }
        }

        // Execute batch
        int[] results = pstmt.executeBatch();
        for (int i = 0; i < results.length; i++) {
            if (results[i] >= 0)
                System.out.println(" Employee " + employees.get(i).name + " inserted successfully.");
        }

        pstmt.close();
        con.close();
    }
}
