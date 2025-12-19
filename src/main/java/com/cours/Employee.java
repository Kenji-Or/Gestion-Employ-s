package com.cours;

public class Employee {
    private String employeeId;
    private String firstName;
    private String lastName;
    private String position;
    private int hireYear;
    private int salary;

    public Employee(String employeeId, String firstName, String lastName, String position, int hireYear, int salary) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.hireYear = hireYear;
        this.salary = salary;
    }

    public String getEmployeeId() {
        return employeeId;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getPosition() {
        return position;
    }
    public int getHireYear() {
        return hireYear;
    }
    public int getSalary() {
        return salary;
    }

    public String getInfo() {
        return "Employee ID: " + employeeId + ", First Name: " + firstName + ", Last Name: " + lastName +
               ", Position: " + position + ", Hire Year: " + hireYear +
               ", Salary: " + salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
