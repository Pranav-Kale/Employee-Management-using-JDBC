package jdbc_employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public int insertEmp(Employee emp) {
        String sql = "INSERT INTO employees(name, dept, salary, joiningDt) VALUES (?, ?, ?, ?)";
        int result = 0;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, emp.getName());
            pst.setString(2, emp.getDept());
            pst.setDouble(3, emp.getSalary());
            pst.setDate(4, emp.getJoiningDt());

            result = pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    public int updateEmp(int id, double salary) {
        String sql = "UPDATE employees SET salary = ? WHERE id = ?";
        int result = 0;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setDouble(1, salary);
            pst.setInt(2, id);

            result = pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    public int deleteEmp(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";
        int result = 0;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            result = pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    public List<Employee> getEmp() {
        String sql = "SELECT * FROM employees";
        List<Employee> list = new ArrayList<>();

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getString("name"),
                        rs.getString("dept"),
                        rs.getDouble("salary"),
                        rs.getDate("joiningDt")
                );
                emp.setId(rs.getInt("id"));
                list.add(emp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Employee> getEmpByDept(String dept) {
        String sql = "SELECT * FROM employees WHERE dept = ?";
        List<Employee> list = new ArrayList<>();

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, dept);

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Employee emp = new Employee(
                            rs.getString("name"),
                            rs.getString("dept"),
                            rs.getDouble("salary"),
                            rs.getDate("joiningDt")
                    );
                    emp.setId(rs.getInt("id"));
                    list.add(emp);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public double getMaxSal() {
        String sql = "SELECT MAX(salary) FROM employees";
        double max = 0;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                max = rs.getDouble(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return max;
    }

    public double getAvgSal() {
        String sql = "SELECT AVG(salary) FROM employees";
        double avg = 0;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                avg = rs.getDouble(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return avg;
    }
}
