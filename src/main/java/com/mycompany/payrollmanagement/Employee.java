/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payrollmanagement;

class Employee {
    private int employeeID;
    private String employeeName;
    private String position;
    private double basicSalary;
    private int hoursWorked;
    private int overtimeHours;
    
    Employee(int employeeID,
            String employeeName,
            String position,
            double basicSalary,
            int hoursWorked,
            int overtimeHours) {
        this.employeeID = employeeID;
        this.employeeName = employeeName;
        this.position = position;
        this.basicSalary = basicSalary;
        this.hoursWorked = hoursWorked;
        this.overtimeHours = overtimeHours;
    }
    
    double calculateBasicPay() {
        return basicSalary * hoursWorked;
    }
    double overtimePay() {
        return basicSalary * hoursWorked * 1.25;
    }
    
    double calculateNetSalary() {
        return calculateBasicPay() + overtimePay();
    }
    
    int getEmployeeID() {
        return employeeID;
    }
    String getEmployeeName() {
        return employeeName;
    }
    String getPosition() {
        return position;
    }
    double getBasicSalary() {
        return basicSalary;
    }
    int getHoursWorked() {
        return hoursWorked;
    }
    int getOvertimeHours() {
        return overtimeHours;
    }
}
