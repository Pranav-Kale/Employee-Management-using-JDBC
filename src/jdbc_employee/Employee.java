package jdbc_employee;

import java.sql.Date;

public class Employee {

    private int id;
    private String name;
    private String dept;
    private double salary;
    private Date joiningDt;

    public Employee(String name, String dept, double salary, Date joiningDt) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.joiningDt = joiningDt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public String getDept() { return dept; }
    public double getSalary() { return salary; }
    public Date getJoiningDt() { return joiningDt; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + dept + " | " + salary + " | " + joiningDt;
    }
}
