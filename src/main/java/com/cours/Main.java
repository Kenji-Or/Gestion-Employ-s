package com.cours;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Exercice P2: Gestion des employés");
        Employee emp1 = new Employee("MA0001", "ALBERT", "NIELSON", "Directeur", 2000, 120000);
        Employee emp2 = new Employee("MA0002", "MALIK", "YOAN", "Chef de service", 2001, 55000);
        Employee emp3 = new Employee("MA0003", "VINCENT", "GOGH", "Informaticien", 2002, 40000);
        Employee emp4 = new Employee("MA0004", "YOURI", "DODO", "Chef de service", 2003, 45000);
        Employee emp5 = new Employee("MA0005", "NAEL", "MILES", "Informaticien", 2004, 45000);
        Employee emp6 = new Employee("MA0006", "BOLAN", "KIKI", "Comptable", 2005, 45000);
        Employee emp7 = new Employee("MA0007", "DOVER", "LOUIK", "Chef de service", 2006, 45000);
        Employee emp8 = new Employee("MA0008", "KLIENS", "LYBE", "Informaticien", 2007, 35000);
        Employee emp9 = new Employee("MA0009", "SIKA", "NIYLE", "Informaticien", 2008, 35000);
        Employee emp10 = new Employee("MA0010", "JEAN", "DE DIEU", "Manager", 2009, 60000);
        Employee emp11 = new Employee("MA0011", "DIANE", "SHUR", "CTO", 2010, 70000);

        ArrayList<Employee> employeeList = new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);
        employeeList.add(emp4);
        employeeList.add(emp5);
        employeeList.add(emp6);
        employeeList.add(emp7);
        employeeList.add(emp8);
        employeeList.add(emp9);
        employeeList.add(emp10);
        employeeList.add(emp11);

        for (Employee emp : employeeList) {
            System.out.println(emp.getInfo());
        }

        getEmployeeByEmployeeId("MA0007", employeeList);
        getEmployeeByEmployeeId("MAAGG7", employeeList);

        System.out.println("Employees hired in 2008:");
        getEmployeesByhireYear(2008, employeeList);

        System.out.println("Calculating total payroll:");
        calculateTotalPayroll(employeeList);

        System.out.println("Finding most senior employees:");
        getMostSeniorEmployees(employeeList);

        System.out.println("Finding minimum salary:");
        getMinSalaryEmployees(employeeList);

        System.out.println("Finding employees with minimum salary:");
        ArrayList<Employee> employeesMinSalary = getEmployeesMinSalary(employeeList);
        for (Employee emp : employeesMinSalary) {
            System.out.println(emp.getInfo());
        }

        System.out.println("Adding a bonus to employees with the lowest salary :");
        addBonusToEmployeesLowestSalary(employeesMinSalary);

        ArrayList<Employee> informaticiens = getEmployeesByPosition("Informaticien", employeeList);
        System.out.println("List of Informaticiens:");
        for (Employee emp : informaticiens) {
            System.out.println(emp.getInfo());
        }

        ArrayList<Employee> chefsDeService = getEmployeesByPosition("Chef de service", employeeList);
        System.out.println("Calculating total payroll for Chefs de service:");
        calculateTotalPayroll(chefsDeService);

        System.out.println("Number employees who are Chefs de service: " + chefsDeService.size());

        System.out.println("Find employees in the position of Chef de service : ");
        for (Employee emp : chefsDeService) {
            System.out.println(emp.getInfo());
        }

        System.out.println("Filtering employees by seniority and salary : ");
        filteredEmployeesBySeniorityAndSalary(2020, employeeList);

    }


    public static void getEmployeeByEmployeeId(String id, ArrayList<Employee> employeeList) {
        employeeList.stream()
                .filter(emp -> emp.getEmployeeId().equals(id))
                .findFirst()
                .ifPresentOrElse(
                        emp -> System.out.println("Employee found : " + emp.getInfo()),
                        () -> System.out.println("No employee found with the ID : " + id)
                );
    }

    public static void getEmployeesByhireYear(int year, ArrayList<Employee> employeeList) {
        employeeList.stream()
                .filter(emp -> emp.getHireYear() == year)
                .forEach(emp -> System.out.println("Employee found for hire year :" + year + " " + emp.getInfo()));
    }

    public static void calculateTotalPayroll(ArrayList<Employee> employeeList) {
        int totalPayroll = employeeList.stream()
                .mapToInt(Employee::getSalary)
                .sum();
        System.out.println("Total payroll amount: " + totalPayroll);
    }

    public static void getMostSeniorEmployees(ArrayList<Employee> employees) {
        int earliestYear = employees.stream()
                .mapToInt(Employee::getHireYear)
                .min()
                .orElse(Integer.MAX_VALUE);
        System.out.println("Most senior employees hired in " + earliestYear + ":");
        employees.stream()
                .filter(emp -> emp.getHireYear() == earliestYear)
                .forEach(emp -> System.out.println(emp.getInfo()));
    }

    public static void getMinSalaryEmployees(ArrayList<Employee> employees) {
        int minSalary = employees.stream()
                .mapToInt(Employee::getSalary)
                .min()
                .orElse(Integer.MAX_VALUE);
        System.out.println("The lowest salary in the company is : " + minSalary);
    }

    public static ArrayList<Employee> getEmployeesMinSalary(ArrayList<Employee> employees) {
        int minSalary = employees.stream()
                                 .mapToInt(Employee::getSalary)
                                 .min()
                                 .orElse(Integer.MAX_VALUE);
        ArrayList<Employee> minSalaryEmployees = new ArrayList<>();
        employees.stream()
                 .filter(emp -> emp.getSalary() == minSalary)
                 .forEach(minSalaryEmployees::add);
        return minSalaryEmployees;
    }

    public static void addBonusToEmployeesLowestSalary(ArrayList<Employee> employees) {
        for (Employee emp : employees) {
            int currentSalary = emp.getSalary();
            int newSalary = currentSalary + 550;
            emp.setSalary(newSalary);
            System.out.println("New salary for " + emp.getFirstName() + " " + emp.getLastName() + " is: " + newSalary);
        }
    }

    public static ArrayList<Employee> getEmployeesByPosition(String position, ArrayList<Employee> employeeList) {
        ArrayList<Employee> employeesByPosition = new ArrayList<>();
        employeeList.stream()
                .filter(emp -> emp.getPosition().equalsIgnoreCase(position))
                .forEach(employeesByPosition::add);
        return employeesByPosition;
    }

    public static void filteredEmployeesBySeniorityAndSalary(int year, ArrayList<Employee> employeeList) {
        employeeList.stream()
                .filter(emp -> emp.getHireYear() < year-5)
                .filter(employee -> employee.getSalary() >= 60000 && employee.getSalary() < 150000)
                .forEach(emp -> System.out.println("Employee hired before " + year + ": " + emp.getInfo()));

    }
}