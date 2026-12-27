
// Name: Ben Kpodo
// Student ID: 22464569
// Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] employees) {
        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100;
    }

    public static String describe(Employee employee) {

        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName() + " worked " + hourly.getHoursWorked() + " hours.";

        } else if (employee instanceof CommissionEmployee commission) {
            return employee.getName() + " made sales worth GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";

        } else if (employee instanceof Intern) {
            return employee.getName() + " receives a fixed monthly stipend.";

        }

        return employee.getName() + " is a salaried employee.";
    }
}
