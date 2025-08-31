package EmployeeManagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeManagementSystem system = new EmployeeManagementSystem();
        system.showEmployees();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Show All Employees");
            System.out.println("3. Show Departments");
            System.out.println("4. Add Promotion Request");
            System.out.println("5. Process Promotion Queue");
            System.out.println("6. Show Employees by Department");
            System.out.println("7. Show Total Salary");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> system.addEmployee();
                case 2 -> system.showEmployees();
                case 3 -> system.showDepartments();
                case 4 -> system.addPromotionRequest();
                case 5 -> system.processPromotionQueue();
                case 6 -> system.showEmployeesByDepartment();
                case 7 -> system.showTotalSalary();
                case 0 -> {
                    System.out.println("👋 Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}

