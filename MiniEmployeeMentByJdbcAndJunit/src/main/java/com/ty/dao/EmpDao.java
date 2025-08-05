package com.ty.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.ty.entity.Employee;

public class EmpDao {

    public boolean addEmployee(Employee e) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO emp VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, e.getEmpno());
            stmt.setString(2, e.getEname());
            stmt.setString(3, e.getJob());
            stmt.setInt(4, e.getMgr());
            stmt.setDate(5, e.getHiredate());
            stmt.setDouble(6, e.getSal());
            stmt.setDouble(7, e.getComm());
            stmt.setInt(8, e.getDeptno());
            return stmt.executeUpdate() > 0;
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        return false;
    }

    public boolean updateEmployee( String ename, int empno) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE emp SET ENAME=? WHERE EMPNO=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, ename);
            stmt.setInt(2, empno);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteEmployee(int empno) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM emp WHERE EMPNO=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, empno);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<String> fetchEmployees() {
        List<String> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM emp";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                String emp = rs.getInt("EMPNO") + " - " +
                             rs.getString("ENAME") + " - " +
                             rs.getString("JOB") + " - " +
                             rs.getInt("MGR") + " - " +
                             rs.getDate("HIREDATE") + " - " +
                             rs.getDouble("SAL") + " - " +
                             rs.getDouble("COMM") + " - " +
                             rs.getInt("DEPTNO");
                list.add(emp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
