import java.util.*;

interface SalaryCalculator {
    double calculateSalary();
}

abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}

class Address {
    private String street, city, state, zip;

    public Address(String street, String city, String state, String zip) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }

    @Override
    public String toString() {
        return street + ", " + city + ", " + state + " " + zip;
    }
}

class Employee extends Person implements SalaryCalculator {
    private String employeeId;
    private double basicSalary;
    private double allowance;
    private Address address;

    public Employee(String name, int age, String employeeId, double basicSalary, double allowance, Address address) {
        super(name, age);
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
        this.allowance = allowance;
        this.address = address;
    }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public double getBasicSalary() { return basicSalary; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }

    public double getAllowance() { return allowance; }
    public void setAllowance(double allowance) { this.allowance = allowance; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public double calculateSalary() {
        return basicSalary + allowance;
    }

    @Override
    public String toString() {
        return String.format(
            "-------------------------------------------\n" +
            "Employee ID     : %s\n" +
            "Name            : %s\n" +
            "Age             : %d\n" +
            "Address         : %s\n" +
            "Basic Salary    : %.2f\n" +
            "Allowance       : %.2f\n" +
            "Total Salary    : %.2f\n",
            employeeId, getName(), getAge(), address.toString(), basicSalary, allowance, calculateSalary()
        );
    }
}

class EmployeeDatabase {
    private final List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public List<Employee> getAllEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public Employee findById(String id) {
        for (Employee e : employees) {
            if (e.getEmployeeId().equals(id))
                return e;
        }
        return null;
    }
}

class EmployeeSystemUI {
    private final Scanner scanner;
    private final EmployeeDatabase db;

    public EmployeeSystemUI(EmployeeDatabase db) {
        this.scanner = new Scanner(System.in);
        this.db = db;
    }

    public void start() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addEmployeeProcess();
                    break;
                case "2":
                    listAllEmployees();
                    break;
                case "3":
                    searchEmployee();
                    break;
                case "0":
                    exit();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("==== Employee Payroll System ====");
        System.out.println("1. Register new employee");
        System.out.println("2. View all employees");
        System.out.println("3. Search employee by ID");
        System.out.println("0. Exit");
        System.out.print("Select option: ");
    }

    private void addEmployeeProcess() {
        try {
            System.out.println("\n--- Register New Employee ---");
            System.out.print("Name: ");
            String name = scanner.nextLine();

            int age = readInt("Age: ");

            System.out.print("Employee ID: ");
            String id = scanner.nextLine();

            double salary = readDouble("Basic Salary: ");
            double allowance = readDouble("Allowance: ");

            System.out.print("Street: ");
            String street = scanner.nextLine();
            System.out.print("City: ");
            String city = scanner.nextLine();
            System.out.print("State: ");
            String state = scanner.nextLine();
            System.out.print("Zip: ");
            String zip = scanner.nextLine();

            Address address = new Address(street, city, state, zip);
            Employee e = new Employee(name, age, id, salary, allowance, address);
            db.addEmployee(e);
            System.out.println("Employee registered successfully.\n");
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage() + "\n");
        }
    }

    private void listAllEmployees() {
        System.out.println("\n--- Employee List ---");
        List<Employee> all = db.getAllEmployees();
        if (all.isEmpty()) {
            System.out.println("No employees registered.");
        } else {
            for (Employee e : all) {
                System.out.println(e);
            }
        }
        System.out.println();
    }

    private void searchEmployee() {
        System.out.print("Enter Employee ID: ");
        String id = scanner.nextLine();
        Employee e = db.findById(id);
        if (e != null) {
            System.out.println("\n--- Employee Record ---");
            System.out.println(e);
        } else {
            System.out.println("Employee not found.\n");
        }
    }

    private int readInt(String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine();
            try {
                value = Integer.parseInt(raw);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, please try again.");
            }
        }
        return value;
    }

    private double readDouble(String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine();
            try {
                value = Double.parseDouble(raw);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount, please try again.");
            }
        }
        return value;
    }

    private void exit() {
        System.out.println("Exiting Employee Payroll System...");
        scanner.close();
    }
}

public class Main {
    public static void main(String[] args) {
        EmployeeDatabase db = new EmployeeDatabase();
        EmployeeSystemUI ui = new EmployeeSystemUI(db);
        ui.start();
    }
}