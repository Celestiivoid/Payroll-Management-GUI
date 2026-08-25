/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.payrollmanagement;

import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import java.util.ArrayList;

public class PayrollManagement {
    private JFrame frame;
    private JTextField idField;
    private JTextField nameField;
    private JTextField positionField;
    private JTextField salaryField;
    private JTextField hoursField;
    private JTextField otHoursField;
    private JTable payrollTable;
    private DefaultTableModel tableModel;
    private ArrayList<Employee> employee = new ArrayList<>();
    
    public PayrollManagement() {
        setupGUI();
    }
    public void setupGUI() {
        frame = new JFrame();
        
        frame.setTitle("Payroll Management System");
        frame.setSize(550,400);
        frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
        JPanel formPanel = new JPanel();
        JPanel mainPanel = new JPanel();
        JPanel buttonPanel = new JPanel();
        
        formPanel.setLayout(new GridLayout(6,2));
        mainPanel.setLayout(new GridLayout(3,1));
        buttonPanel.setLayout(new GridLayout(5,2));
        
        JLabel idLabel = new JLabel("Employee ID: ");
        idField = new JTextField();
        idField.setColumns(20);
        
        JLabel nameLabel = new JLabel("Employee name: ");
        nameField = new JTextField();
        nameField.setColumns(20);
        
        JLabel positionLabel = new JLabel("Position: ");
        positionField = new JTextField();
        positionField.setColumns(20);
        
        JLabel salaryLabel = new JLabel("Hourly rate: ");
        salaryField = new JTextField();
        salaryField.setColumns(20);
        
        JLabel hoursLabel = new JLabel("Hours worked: ");
        hoursField = new JTextField();
        hoursField.setColumns((20));
        
        JLabel overtimeLabel = new JLabel("Overtime hours: ");
        otHoursField = new JTextField();
        otHoursField.setColumns(20);
        
        JButton button1 = new JButton("Add Employee");
        button1.addActionListener(e -> addEmployee());
        
        JButton button2 = new JButton("Delete Employee");
        button2.addActionListener(e -> deleteEmployee());
        
        JButton button3 = new JButton("Update Employee");
        button3.addActionListener(e -> updateEmployee());
        
        JButton button4 = new JButton("Calculate Payroll");
        button4.addActionListener(e -> calculatePayroll());
        
        JButton button5 = new JButton("Clear");
        button5.addActionListener(e -> clearEmployee());
        
        String columns [] = {"ID","Name","Position","Basic Salary","Hours","Overtime","Net Salary"};
        tableModel = new DefaultTableModel(columns,0);
        payrollTable = new JTable(tableModel);
        
        JScrollPane scrollPane = new JScrollPane(payrollTable);
        
        formPanel.add(idLabel);
        formPanel.add(idField);
        
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        
        formPanel.add(positionLabel);
        formPanel.add(positionField);
        
        formPanel.add(salaryLabel);
        formPanel.add(salaryField);
        
        formPanel.add(hoursLabel);
        formPanel.add(hoursField);
        
        formPanel.add(overtimeLabel);
        formPanel.add(otHoursField);
        
        buttonPanel.add(button1);
        buttonPanel.add(button2);
        buttonPanel.add(button3);
        buttonPanel.add(button4);
        buttonPanel.add(button5);
        
        mainPanel.add(formPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(scrollPane);
        
        frame.add(mainPanel);
        frame.setVisible(true);
    }
    
    public void addEmployee() {
        String employeeID = idField.getText();
        String employeeName = nameField.getText();
        String position = positionField.getText();
        String basicSalary = salaryField.getText();
        String hoursWorked = hoursField.getText();
        String overtimeHours = otHoursField.getText();
        
        
        if(employeeID.isEmpty() ||
                employeeName.isEmpty() ||
                position.isEmpty() ||
                basicSalary.isEmpty() ||
                hoursWorked.isEmpty() ||
                overtimeHours.isEmpty()) {
            JOptionPane.showMessageDialog(frame,"All the fields are required to be filled out.");
            return;
        }
        try {
            int convertedID = Integer.parseInt(employeeID);
            double convertedSalary = Double.parseDouble(basicSalary);
            int convertedHours = Integer.parseInt(hoursWorked);
            int convertedOT = Integer.parseInt(overtimeHours);
            
            Employee newEmployee = new Employee(convertedID,
                    employeeName,
                    position,
                    convertedSalary,
                    convertedHours,
                    convertedOT);
            employee.add(newEmployee);
           
            tableModel.addRow(new Object[] {
                newEmployee.getEmployeeID(),
                newEmployee.getEmployeeName(),
                newEmployee.getPosition(),
                newEmployee.getBasicSalary(),
                newEmployee.getHoursWorked(),
                newEmployee.getOvertimeHours()
            });
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(frame,"Numbers only!");
            return;
        }
    }
    public void deleteEmployee() {
        int selectedRow = payrollTable.getSelectedRow();
        
        
        if(selectedRow == -1) {
            JOptionPane.showMessageDialog(frame,"Please select an employee to delete.");
            return;
        }
        
        employee.remove(selectedRow);
        tableModel.removeRow(selectedRow);
    }
    public void updateEmployee() {
        String employeeID = idField.getText();
        String employeeName = nameField.getText();
        String position = positionField.getText();
        String basicSalary = salaryField.getText();
        String hoursWorked = hoursField.getText();
        String otHours = otHoursField.getText();
        
        int selectedRow = payrollTable.getSelectedRow();
        
        if(selectedRow == -1) {
            JOptionPane.showMessageDialog(frame,"Please select an employee to update.");
            return;
        }
        
        if(employeeID.isEmpty() ||
                employeeName.isEmpty() ||
                position.isEmpty() ||
                basicSalary.isEmpty() ||
                hoursWorked.isEmpty() ||
                otHours.isEmpty()) {
            JOptionPane.showMessageDialog(frame,"All fields are required to be filled out.");
            return;
        }
        
        try {
            int convertedID = Integer.parseInt(employeeID);
            double convertedSalary = Double.parseDouble(basicSalary);
            int convertedHours = Integer.parseInt(hoursWorked);
            int convertedOT = Integer.parseInt(otHours);
            
            Employee updatedEmployee = new Employee(convertedID,
                    employeeName,
                    position,
                    convertedSalary,
                    convertedHours,
                    convertedOT);
            
            employee.set(selectedRow,updatedEmployee);
            
            tableModel.setValueAt(idField.getText(), selectedRow, 0);
            tableModel.setValueAt(nameField.getText(), selectedRow, 1);
            tableModel.setValueAt(positionField.getText(), selectedRow, 2);
            tableModel.setValueAt(salaryField.getText(), selectedRow, 3);
            tableModel.setValueAt(hoursField.getText(), selectedRow, 4);
            tableModel.setValueAt(otHoursField.getText(), selectedRow,5);
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(frame,"Numbers only.");
            return;
        }
        
    }
    public void calculatePayroll() {
        int selectedRow = payrollTable.getSelectedRow();
        
        if(selectedRow == -1) {
            JOptionPane.showMessageDialog(frame,"Please pick an employee to calculate.");
            return;
        }
        
        double netSalary = employee.get(selectedRow).calculateNetSalary();
        
        tableModel.setValueAt(netSalary,selectedRow,6);
    }
    public void clearEmployee() {
        idField.setText("");
        nameField.setText("");
        positionField.setText("");
        salaryField.setText("");
        hoursField.setText("");
        otHoursField.setText("");
    }
    public static void main(String[] args) {
        new PayrollManagement();
    }
}
