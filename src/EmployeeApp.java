import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    String Department;
    double Salary;

    Employee(int id, String name, String Department, double Salary) {
        this.id = id;
        this.name = name;
        this.Department = Department;
        this.Salary = Salary;
    }

    void display() {
        System.out.println("-------------------------------------------------------------------------------");
        System.out.println("Employee ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Department : " + Department);
        System.out.println("Salary : " + Salary);
    }
}
public class EmployeeApp {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n1. Add Employees");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employees");
            System.out.println("4. Update Employees");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.println("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployees();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    searchEmployees();
                    break;

                case 4:
                    updateEmployees();
                    break;

                case 5:
                    deleteEmployees();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    static void addEmployees() {
        System.out.println("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter Department: ");
        String Department = sc.nextLine();

        System.out.println("Enter Salary: ");
        double Salary = sc.nextDouble();

        employees.add(new Employee(id, name, Department, Salary));
        System.out.println("Employee Added Successfully!");
    }
     static void viewEmployees(){
         if (employees.isEmpty()){
            System.out.println("No Employees Found!");
            return;
        }
         for (Employee emp : employees) {
             emp.display();
         }
    }
    static void searchEmployees() {
            System.out.println("Enter Employee Id: ");
            int id = sc.nextInt();

            for (Employee emp : employees) {
                if (emp.id == id){
                    emp.display();
                    return;
                }
            }
        System.out.println("Employees Not Found!");
        }

    static void updateEmployees(){
        System.out.println("Enter Employee ID: ");
        int id = sc.nextInt();

        for (Employee emp : employees) {
            if (emp.id == id) {
                sc.nextLine();
                System.out.println("Enter new Name: ");
                emp.name = sc.nextLine();
                System.out.println("Enter new Department: ");
                emp.Department = sc.nextLine();
                System.out.println("Enter new Salary: ");
                emp.Salary = sc.nextDouble();
                System.out.println("Employee Updated Successfully!");
                return;
            }
        }
        System.out.println("Employee Not Found!");
    }
    static void deleteEmployees(){
        System.out.println("Enter Employee ID: ");
        int id = sc.nextInt();
        for (Employee emp : employees) {
            if (emp.id == id) {
                employees.remove(emp);
                System.out.println("Employee Deleted Successfully!");
                return;
            }
        }
        System.out.println("Employee Not Found!");
    }
}
