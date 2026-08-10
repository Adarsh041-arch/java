package linkedlist;

import java.util.Scanner;

/* ==========================
   Employee Master List
   (Singly Linked List)
   ========================== */
class EmployeeNode {
    int empId;
    String name;
    String department;
    double salary;
    EmployeeNode next;

    EmployeeNode(int empId, String name, String department, double salary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.next = null;
    }
}

class EmployeeList {
    EmployeeNode head;

    void addEmployee(int id, String name, String dept, double salary) {
        EmployeeNode newNode = new EmployeeNode(id, name, dept, salary);

        if (head == null) {
            head = newNode;
        } else {
            EmployeeNode temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }

        System.out.println("Employee Added Successfully.");
    }

    void displayEmployees() {
        if (head == null) {
            System.out.println("No Employees Found.");
            return;
        }

        EmployeeNode temp = head;

        while (temp != null) {
            System.out.println("----------------------");
            System.out.println("ID: " + temp.empId);
            System.out.println("Name: " + temp.name);
            System.out.println("Department: " + temp.department);
            System.out.println("Salary: " + temp.salary);
            temp = temp.next;
        }
    }

    void searchEmployee(int id) {
        EmployeeNode temp = head;

        while (temp != null) {
            if (temp.empId == id) {
                System.out.println("Employee Found");
                System.out.println("Name: " + temp.name);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Employee Not Found.");
    }

    void deleteEmployee(int id) {
        if (head == null) {
            System.out.println("List Empty.");
            return;
        }

        if (head.empId == id) {
            head = head.next;
            System.out.println("Employee Deleted.");
            return;
        }

        EmployeeNode temp = head;
        EmployeeNode prev = null;

        while (temp != null && temp.empId != id) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Employee Not Found.");
            return;
        }

        prev.next = temp.next;
        System.out.println("Employee Deleted.");
    }
}

/* ==========================
   Activity History
   (Doubly Linked List)
   ========================== */
class ActivityNode {
    String activity;
    ActivityNode prev;
    ActivityNode next;

    ActivityNode(String activity) {
        this.activity = activity;
    }
}

class ActivityHistory {
    ActivityNode head;

    void addActivity(String activity) {
        ActivityNode newNode = new ActivityNode(activity);

        if (head == null) {
            head = newNode;
            return;
        }

        ActivityNode temp = head;

        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;
        newNode.prev = temp;

        System.out.println("Activity Added.");
    }

    void displayHistory() {
        if (head == null) {
            System.out.println("No Activity Found.");
            return;
        }

        System.out.println("Activity History:");

        ActivityNode temp = head;

        while (temp != null) {
            System.out.println(temp.activity);
            temp = temp.next;
        }
    }
}

/* ==========================
   Shift Rotation
   (Circular Linked List)
   ========================== */
class ShiftNode {
    String employeeName;
    ShiftNode next;

    ShiftNode(String employeeName) {
        this.employeeName = employeeName;
    }
}

class ShiftRotation {
    ShiftNode head;

    void addEmployee(String name) {
        ShiftNode newNode = new ShiftNode(name);

        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            ShiftNode temp = head;

            while (temp.next != head)
                temp = temp.next;

            temp.next = newNode;
            newNode.next = head;
        }

        System.out.println("Employee Added To Rotation.");
    }

    void displayRotation() {
        if (head == null) {
            System.out.println("No Employees In Rotation.");
            return;
        }

        ShiftNode temp = head;

        System.out.println("Shift Rotation:");

        do {
            System.out.print(temp.employeeName + " -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("(Back To Start)");
    }
}

public class EmployeeShiftManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeList employeeList = new EmployeeList();
        ActivityHistory history = new ActivityHistory();
        ShiftRotation rotation = new ShiftRotation();

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Add Activity");
            System.out.println("6. Display Activity History");
            System.out.println("7. Add Employee To Shift Rotation");
            System.out.println("8. Display Shift Rotation");
            System.out.println("9. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    employeeList.addEmployee(id, name, dept, salary);
                    break;

                case 2:
                    employeeList.displayEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID To Search: ");
                    id = sc.nextInt();
                    employeeList.searchEmployee(id);
                    break;

                case 4:
                    System.out.print("Enter Employee ID To Delete: ");
                    id = sc.nextInt();
                    employeeList.deleteEmployee(id);
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Enter Activity (Login/Update/Apply Leave): ");
                    String activity = sc.nextLine();
                    history.addActivity(activity);
                    break;

                case 6:
                    history.displayHistory();
                    break;

                case 7:
                    sc.nextLine();
                    System.out.print("Enter Employee Name: ");
                    String empName = sc.nextLine();
                    rotation.addEmployee(empName);
                    break;

                case 8:
                    rotation.displayRotation();
                    break;

                case 9:
                    System.out.println("Program Ended.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 9);

        sc.close();
    }
    
}
