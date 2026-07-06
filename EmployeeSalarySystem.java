class Employee {
    
    int empId;
    String empName;
    double salary;

    
    Employee(int empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    
    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
    }

    
    public static void main(String[] args) {
        Employee emp1 = new Employee(101, "John", 50000);

        emp1.display();
    }
}