import Modules.Employee;

import java.util.ArrayList;

public class MainRun {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Ram", 55000));
        employees.add(new Employee("Shyam", 48000));
        employees.add(new Employee("Hari", 72000));
        employees.add(new Employee("Gita", 65000));
        employees.add(new Employee("Sita", 80000));

        double averageSalary = calculateAverageSalary(employees);
        System.out.println("Average Salary: " + averageSalary);

        String category = salaryCategory(averageSalary);
        System.out.println("Salary Category: " + category);
    }

}
        public static double calculateAverageSalary(ArrayList<Employee> employees) {
            if (employees == null || employees.isEmpty()) {
                System.out.println("Employee list is empty.");
                return 0.0;
            }

            double totalSalary = 0.0;
            for (Employee employee : employees) {
                totalSalary += employee.getSalary();
            }
            return totalSalary / employees.size();
        }
public class Salary {
    public static double calculateAverageSalary(ArrayList<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("Employee list is empty.");
            return 0.0;
        }

        double totalSalary = 0.0;
        for (Employee employee : employees) {
            totalSalary += employee.getSalary();
        }
        return totalSalary / employees.size();
    }

    public static String determineSalaryCategory(double averageSalary) {
        if (averageSalary < 50000) {
            return "Low Salary";
        } else if (averageSalary >= 50000 && averageSalary <= 70000) {
            return "Medium Salary";
        } else {
            return "High Salary";
        }
    }
}

