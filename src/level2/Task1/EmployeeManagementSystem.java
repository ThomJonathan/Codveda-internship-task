package level2.Task1;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeManagementSystem {
    // In-memory collection to store Employee records
    private final List<Employee> listOfEmployees = new ArrayList<>();

    // Scanner for user input
    private final Scanner userInput = new Scanner(System.in);

    public void menu(){
        System.out.println("\n Welcome to the Employee Management System");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employee");
        System.out.println("3. Exit");
        int option;
        while(true){
            System.out.println("Please select an operation:");
            try {
                option = userInput.nextInt();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 5:");
                userInput.next();
            }
        }
        switch (option){
            case 1:
                System.out.println("You selected Add Employee.");
                addEmployee();
                break;
            case 2:
                System.out.println("You selected View Employee.");
                viewEmployee();
                break;
            case 3:
                System.out.println("Exiting the Employee Management System. Goodbye!");
                break;
            default:
                System.out.println("Invalid option. Please try again.");
                menu();
                break;
        }
    }

    //CRUD operations for Employee using in-memory collections
    
    // Create - Add Employee
    public void addEmployee(){
        System.out.println("Enter the employee details to add.");
        
        System.out.println("\n Enter Employee ID:");
        int employeeId = userInput.nextInt();
        
        System.out.println("\n Enter Employee Name:");
        String employeeName = userInput.next();
        
        System.out.println("\n Enter Employee's Position:");
        String employeePosition = userInput.next();
        
        System.out.println("\n Enter Employee Address:");
        String employeeAddress = userInput.next();
        
        //check the entered details to be valid
        Employee employee = new Employee(employeeId, employeeName, employeePosition, employeeAddress);

        listOfEmployees.add(employee);
        System.out.println("Employee added successfully!" + employee);

        System.out.println("\nDo you want to add another employee? \n 1. Yes \n 2. No");
        int choice;

        // Input validation loop for choice
        while (true) {
            try {
                choice = userInput.nextInt();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid choice. Enter 1 for Yes or 2 for No:");
                userInput.next();
            }
        }

        if (choice == 1) {
            addEmployee();
        } else {
            System.out.println("Main menu loading...");
            menu();
        }
    }

    // Read - View Employee
    public void viewEmployee(){
        if(listOfEmployees.isEmpty()){
            System.out.println("No employees found.");
            menu();
        } else {
            System.out.println("\n Employee List:");
            for(Employee e : listOfEmployees){
                System.out.println(e);
            }
        }
        System.out.println("\nSelect an option below: \n 1. Edit Employee details \n 2. Delete Employee details \n 3. Main Menu");
        int choice;

        // Input validation loop for choice
        while (true) {
            try {
                choice = userInput.nextInt();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid choice. Enter 1 for Yes or 2 for No:");
                userInput.next();
            }
        }

        if (choice == 1) {
            editEmployee();
        } else if (choice == 2) {
            deleteEmployee();
        } else {
            System.out.println("Main menu loading...");
            menu();
        }
    }

    // Update - Edit Employee
    public void editEmployee(){
        System.out.println("Select the employee to update by ID:");
        int employeeId = userInput.nextInt();
        Employee employee = findEmployeeById(employeeId);
        if(employee == null){
            System.out.println("Employee not found.");
        }else{
            System.out.println("Current Employee Details: " + employee);
            System.out.println("Edit \n 1. Name \n 2. Position \n 3. Address \n 4. Update all");
            int editOption = userInput.nextInt();
            switch (editOption){
                case 1:
                    System.out.println("Enter new name:");
                    String newName = userInput.next();
                    employee.setName(newName);
                    break;
                case 2:
                    System.out.println("Enter new position:");
                    String newPosition = userInput.next();
                    employee.setPosition(newPosition);
                    break;
                case 3:
                    System.out.println("Enter new address:");
                    String newAddress = userInput.next();
                    employee.setAddress(newAddress);
                    break;
                case 4:
                    System.out.println("Updating all details:");
                    System.out.println("Enter new name:");
                    newName = userInput.next();
                    System.out.println("Enter new position:");
                    newPosition = userInput.next();
                    System.out.println("Enter new address:");
                    newAddress = userInput.next();
                    employee.setName(newName);
                    employee.setPosition(newPosition);
                    employee.setAddress(newAddress);
                default:
                    System.out.println("Invalid option.");
                    return;
            }
            System.out.println("Employee: " + employee + " updated successfully!");
            viewEmployee();
        }
    }

    // Delete - Delete Employee
    public void deleteEmployee(){
        System.out.println("Select the employee to delete by ID:");
        int employeeId = userInput.nextInt();
        Employee employee = findEmployeeById(employeeId);
        if(employee == null){
            System.out.println("Employee not found.");
        }else{
            listOfEmployees.remove(employee);
            System.out.println("Employee :" + employee + " deleted successfully!");
        }
        viewEmployee();
    }

    // Helper method to find Employee by ID
    public Employee findEmployeeById(int id) {
        for (Employee e : listOfEmployees) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public static void main(String[] args) {
        EmployeeManagementSystem ems = new EmployeeManagementSystem();
        ems.menu();
    }
}
