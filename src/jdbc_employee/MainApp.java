package jdbc_employee;

import java.sql.Date;

public class MainApp {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        Employee emp = new Employee(
                "Pranav",
                "IT",
                75000,
                Date.valueOf("2024-06-01")
        );

        dao.insertEmp(emp);

        System.out.println("All Employees:");
        dao.getEmp().forEach(System.out::println);

        System.out.println("Max Salary: " + dao.getMaxSal());
        System.out.println("Average Salary: " + dao.getAvgSal());
    }
}
