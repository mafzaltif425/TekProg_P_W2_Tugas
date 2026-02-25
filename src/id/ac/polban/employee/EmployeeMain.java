package id.ac.polban.employee;

import id.ac.polban.employee.model.*;
import id.ac.polban.employee.service.*;

public class EmployeeMain {

    public static void main(String[] args) {

        // Membuat object Department
        Department it = new Department();

        // Membuat object EmploymentType
        EmploymentType fullTime = new EmploymentType("Full Time");

        // Membuat object Employee
        Employee emp1 = new Employee(1, "Afzal", it, fullTime, 5000000);
        Employee emp2 = new Employee(2, "Budi", it, fullTime, 4500000);

        // Membuat object EmployeeService
        EmployeeService service = new EmployeeService();

        // Menambahkan employee ke service
        service.addEmployee(emp1);
        service.addEmployee(emp2);

        // Menampilkan total employee (static method)
        System.out.println("Total Employee: " + Employee.getTotalEmployee());
    }
}
