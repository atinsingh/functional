import java.util.HashSet;
import java.util.Random;
import java.util.Set;


public class TestPractice {
    public static void main(String[] args) {
        Employee employee =  Employee.builder().name("Karan").salary(100000).employeeId(123).build();
        Employee employee2 = Employee.builder().name("Karan").salary(100000).employeeId(123).build();

        employee.setSalary(100000);
        employee2.setSalary(100000);
        System.out.println(employee);
        Set<Employee> employees = new HashSet<>();
        employees.add(employee);
        employees.add(employee2);
        System.out.println(employees);
    }

}
