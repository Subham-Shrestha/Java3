import Modules.Employee;

import java.util.ArrayList;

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
