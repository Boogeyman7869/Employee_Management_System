package EmployeeManagement;

import java.util.*;

public class EmployeeManagementSystem {
    private List<Employee<String>> employees = new ArrayList<>();
    private Set<String> departments = new HashSet<>();
    private Queue<Employee<String>> promotionQueue = new LinkedList<>();
    private Map<String, List<Employee<String>>> deptEmployeeMap = new HashMap<>();
    private Scanner sc = new Scanner(System.in);
    
    public void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        
        Employee<String> emp = new Employee<>(id, name, dept, salary);
        employees.add(emp);
        departments.add(dept);
        deptEmployeeMap.computeIfAbsent(dept, K -> new ArrayList<>()).add(emp);
        
        System.out.println("Employee added successfully");
    }
        
 // Show all employees
    public void showEmployees() {
        if (employees.isEmpty()) {
            System.out.println("❌ No employees found!");
            return;
        }
        Utils.displayEmployees(employees);
    }
    
    public void showDepartments() {
        if (departments.isEmpty()) {
            System.out.println("❌ No departments found!");
            return;
        }
        Utils.printCollection(departments);
    }

    // Add employee to promotion queue
    public void addPromotionRequest() {
        System.out.print("Enter Employee ID for promotion request: ");
        int id = sc.nextInt();
        for (Employee<String> emp : employees) {
            if (emp.getId() == id) {
                promotionQueue.add(emp);
                System.out.println("✅ Employee added to promotion queue!");
                return;
            }
        }
        System.out.println("❌ Employee not found!");
    }

    // Process promotion queue
    public void processPromotionQueue() {
        if (promotionQueue.isEmpty()) {
            System.out.println("❌ No promotion requests!");
            return;
        }
        System.out.println("Processing Promotion Queue:");
        while (!promotionQueue.isEmpty()) {
            System.out.println("Promoted: " + promotionQueue.poll());
        }
    }

    // Show employees by department
    public void showEmployeesByDepartment() {
        if (deptEmployeeMap.isEmpty()) {
            System.out.println("❌ No department data available!");
            return;
        }
        for (String dept : deptEmployeeMap.keySet()) {
            System.out.println(dept + " -> " + deptEmployeeMap.get(dept));
        }
    }

    // Show total salary
    public void showTotalSalary() {
        List<Double> salaries = new ArrayList<>();
        for (Employee<String> emp : employees) {
            salaries.add(emp.getSalary());
        }
        double total = Utils.calculateTotalSalary(salaries);
        System.out.println("💰 Total Salaries = " + total);
    }
}
