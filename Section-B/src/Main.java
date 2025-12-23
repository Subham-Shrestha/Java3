import java.util.ArrayList;
import Modules.Employee;

public class Main {

    public static double averageSalary(ArrayList<Employee> employees) {
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.getSalary();
        }
        return totalSalary / employees.size();
    }

    public static String categorySalary(double salary) {
        if (salary < 30000) {
            return "Low salary";
        }else if (salary >= 30000 && salary <= 60000) {
            return "Medium salary";
        }else {
            return "High salary";
        }
    }

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Ram", 10000));
        employees.add(new Employee("Hari", 38000));
        employees.add(new Employee("Gita", 90000));
        employees.add(new Employee("Shyam", 50000));
        employees.add(new Employee("Raj", 15000));

        double averageSalary = averageSalary(employees);
        System.out.println("Average Salary: " + averageSalary);

        for (Employee employee : employees) {
            System.out.println("Employee: " + employee.getName() + ", Salary: " + employee.getSalary() + ", Category: " + categorySalary(employee.getSalary()));
        }

        System.out.println("Average Salary Category: " + categorySalary(averageSalary));

    }
}
