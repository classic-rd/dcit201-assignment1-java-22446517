// Name: DJANGMATEY RAPHAEL KOFI | Student ID: 22446517 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "E001", 4000),
            new HourlyEmployee("Yaw Darko", "E002", 25, 170),
            new CommissionEmployee("Efua Asante", "E003", 2000, 30000, 0.05),
            new Intern("Kwame Nti", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Default bonus: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("15% bonus: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}