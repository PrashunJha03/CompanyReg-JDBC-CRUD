package com.company;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.company.Employee;
import com.company.DBConnection;

public class EmployeeDAO {

    // INSERT operation

    public boolean insertEmployee(Employee e) {

        boolean status = false;

        String sql = "INSERT INTO employee(name,gender,dept,email) "
                   + "VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getGender());
            ps.setString(3, e.getDept());
            ps.setString(4, e.getEmail());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                status = true;

            }

        } catch (Exception e1) {

            e1.printStackTrace();

        }

        return status;
    }


    // SELECT operation

    public List<Employee> getAllEmployee() {

        List<Employee> employees = new ArrayList<Employee>();

        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

            	Employee e = new Employee(
            		rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getString("dept"),
                    rs.getString("email")
                );

                employees.add(e);
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return employees;
    }
    
  
    
    // UPDATE operation

    public boolean updateEmployee(Employee e) {

        boolean status = false;

        String sql = "UPDATE employee SET name=?, gender=?, dept=?, email=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getGender());
            ps.setString(3, e.getDept());
            ps.setString(4, e.getEmail());
            ps.setInt(5, e.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return status;
    }
    
    
 // DELETE operation

    public boolean deleteEmployee(int id) {

        boolean status = false;

        String sql = "DELETE FROM employee WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
 // SELECT employee by ID

    public Employee getEmployeeById(int id) {

        Employee e = null;

        String sql = "SELECT * FROM employee WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                e = new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getString("dept"),
                    rs.getString("email")
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return e;
    }

}
