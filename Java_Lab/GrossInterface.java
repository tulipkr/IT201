interface Gross{
    void calculate_gross_salary();
}

class Employee{
    int empId;
    String name;

    void getEmployeeDetails(int id, String nm) {
        empId = id;
        name = nm;
    }

    void displayEmployeeDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + name);
    }
}

class Salary extends Employee implements Gross{
    double basic, hra, da, gross;

    void getSalaryDetails(double b) {
        basic = b;
    }

    public void calculate_gross_salary() {
        hra = 0.20 * basic;  
        da = 0.10 * basic;  
        gross = basic + hra + da;
    }

    void displaySalaryDetails() {
        System.out.println("Basic Salary: " + basic);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Gross Salary: " + gross);
    }
}

public class GrossInterface {
    public static void main(String[] args) {

        Salary s = new Salary();

        // Employee details
        s.getEmployeeDetails(101, "Tulip");

        // Salary details
        s.getSalaryDetails(50000);

        // Calculate gross salary
        s.calculate_gross_salary();

        // Display all details
        s.displayEmployeeDetails();
        s.displaySalaryDetails();
    }
}
