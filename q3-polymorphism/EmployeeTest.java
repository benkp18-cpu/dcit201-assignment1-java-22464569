
// Name: Ben Kpodo
// Student ID: 22464569
// Question 3: Polymorphism

public class EmployeeTest {

    public static void main(String[] args) {

        Employee[] employees = {
            new Employee("Ama Mensah", "EMP001", 5000),
            new HourlyEmployee("Kofi Asare", "EMP002", 25, 180),
            new CommissionEmployee("Akosua Boateng", "EMP003", 2000, 10000, 0.05),
            new Intern("Yaw Owusu", "EMP004")
        };

        for (Employee employee : employees) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
            System.out.println("--------------------------------");
        }

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(employees));

        System.out.printf("10%% Bonus for %s: GHS %.2f%n",
                employees[0].getName(),
                Payroll.calculateBonus(employees[0]));

        System.out.printf("15%% Bonus for %s: GHS %.2f%n",
                employees[1].getName(),
                Payroll.calculateBonus(employees[1], 15));
    }
}
